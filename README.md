# quiz

Spring Boot 4 + MyBatis + MySQL 的练手项目。

## 技术栈

| 组件 | 版本 |
|---|---|
| JDK | 17 |
| Spring Boot | 4.0.10 |
| mybatis-spring-boot-starter | 4.0.1 |
| MySQL Connector/J | 由 Spring Boot BOM 管理 |

## 目录

```
src/main/java/com/example/quiz
├── QuizApplication.java
├── controller/
│   ├── HelloController.java    /hello  /simpleParam  /simpleUser
│   └── UserController.java     /register
├── mapper/UserMapper.java      @Mapper：list() / saveUser()
└── model/
    ├── User.java               对应 user 表
    ├── SimpleUser.java         参数绑定示例
    └── Result.java             统一返回体 {code, msg, data}

src/test/java/com/example/quiz
└── QuizApplicationTests.java   testSaveUser 集成测试
```

## 数据库

库 `myusers`，表结构对应 `User` 实体：

```sql
CREATE TABLE `user` (
  `id`           BIGINT       NOT NULL AUTO_INCREMENT,
  `userName`     VARCHAR(64)  DEFAULT NULL,
  `userPassword` VARCHAR(128) DEFAULT NULL,
  `isDelete`     TINYINT      DEFAULT 0,
  `userRole`     TINYINT      DEFAULT 0,
  `createTime`   DATETIME     DEFAULT NULL,
  `updateTime`   DATETIME     DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

## 配置

`src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/myusers
    username: root
    password: 你的密码
```

## 运行与测试

```bash
./mvnw spring-boot:run
./mvnw test
```

Windows 下用 `mvnw.cmd`。注意 `JAVA_HOME` 要指向 JDK 17，否则会报 `invalid target release: 17`。
