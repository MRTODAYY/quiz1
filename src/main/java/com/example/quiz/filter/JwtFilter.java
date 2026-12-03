package com.example.quiz.filter;

import com.alibaba.fastjson.JSONObject;
import com.example.quiz.model.Result;
import com.example.quiz.utils.JwtUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.util.StringUtils;

import java.io.IOException;

/**
 * 基于 Filter 的 JWT 登录校验拦截器
 */
@WebFilter(urlPatterns = "/*")
public class JwtFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("JwtFilter init");
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        // 预检请求或登录接口直接放行
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            chain.doFilter(request, response);
            return;
        }

        String uri = request.getRequestURI();
        if ("/login".equals(uri) || uri.endsWith("/login")) {
            chain.doFilter(request, response);
            return;
        }

        String token = request.getHeader("token");
        if (!StringUtils.hasLength(token)) {
            writeUnauthorized(request, response);
            return;
        }

        try {
            JwtUtil.parseTokenReturnClaims(token);
        } catch (Exception e) {
            writeUnauthorized(request, response);
            return;
        }

        chain.doFilter(request, response);
    }

    private void writeUnauthorized(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 拦截器提前返回 401 时补全跨域响应头，确保前端 Axios 能读到 401 并跳转登录页
        String origin = request.getHeader("Origin");
        if ("http://localhost:8081".equals(origin)) {
            response.setHeader("Access-Control-Allow-Origin", origin);
            response.setHeader("Access-Control-Allow-Credentials", "true");
        }
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        String noLogin = JSONObject.toJSONString(Result.error("NOT_LOGIN"));
        response.getWriter().write(noLogin);
    }

    @Override
    public void destroy() {
        System.out.println("JwtFilter destroy");
    }
}
