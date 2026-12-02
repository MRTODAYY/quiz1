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
├── mapper/UserMapper.java     @Mapper，findAll()
└── model/User.java            实体（Lombok @Data）

src/test/java/com/example/quiz
├── QuizApplicationTests.java  上下文冒烟测试
└── mapper/UserMapperTest.java findAll() 集成测试
```

## 数据库

库 `myusers`，表：

```sql
CREATE TABLE `user` (
  `id`    BIGINT       NOT NULL AUTO_INCREMENT,
  `name`  VARCHAR(64)  DEFAULT NULL,
  `age`   INT          DEFAULT NULL,
  `email` VARCHAR(128) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `user` (`name`, `age`, `email`) VALUES
('Jone', 18, 'test1@baomidou.com'),
('Jack', 20, 'test2@baomidou.com');
```

## 配置

`application.yml` 只放占位符，凭据不进仓库：

```yaml
spring:
  datasource:
    url: ${DB_URL:jdbc:mysql://localhost:3306/myusers}
    username: ${DB_USERNAME:root}
    password: ${DB_PASSWORD:}
```

本地把密码写进 `src/main/resources/application-local.yml`（已被 `.gitignore` 排除，profile 会自动激活）：

```yaml
spring:
  datasource:
    password: 你的密码
```

或者直接用环境变量 `DB_URL` / `DB_USERNAME` / `DB_PASSWORD` 覆盖。

## 运行与测试

```bash
./mvnw spring-boot:run
./mvnw test
```

Windows 下用 `mvnw.cmd`。注意 `JAVA_HOME` 要指向 JDK 17，否则会报 `invalid target release: 17`。
