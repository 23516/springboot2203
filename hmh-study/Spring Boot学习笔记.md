# Spring Boot 学习笔记



一、Spring Boot 概述



### 1.1 定义与目标&#xA;

Spring Boot 是一个用于简化 Spring 应用初始搭建和开发过程的框架，通过 “约定优于配置” 的理念，减少样板化配置，让开发者更专注业务逻辑。其核心目标是快速构建独立运行、生产级别的 Spring 应用程序。


### 1.2 核心优势&#xA;



*   **快速开发**：起步依赖（Starter）简化依赖管理，自动引入所需库。


*   **自动配置**：根据依赖自动配置 Spring 应用，如 Web 服务器、数据库连接池等。


*   **生产级特性**：内置健康检查、指标监控、外部化配置等功能，便于应用部署与运维。


*   **微服务友好**：作为 Spring Cloud 的基础，为微服务架构提供支持。


二、环境搭建



### 2.1 必备环境&#xA;



*   **JDK**：推荐使用 JDK 8 或更高版本。


*   **构建工具**：Maven 3.3+ 或 Gradle 4.4+ 。


*   **集成开发环境（IDE）**：IntelliJ IDEA、Eclipse 等。


### 2.2 创建项目&#xA;

#### 2.2.1 使用 Spring Initializr&#xA;



1.  访问[Spring Initializr](https://start.spring.io/)网站。


2.  配置项目元数据：


*   `Group`：项目组织名，如`com.example`。


*   `Artifact`：项目名称，如`spring-boot-demo`。


*   `Type`：选择`Maven Project`或`Gradle Project`。


*   `Language`：常用 Java。


*   `Spring Boot`：选择合适版本。


1.  添加依赖，如`Spring Web`用于 Web 开发，`Spring Data JPA`用于数据库操作。


2.  点击`Generate`下载项目压缩包，解压后导入 IDE。


#### 2.2.2 手动创建&#xA;



1.  创建 Maven 项目，在`pom.xml`中添加 Spring Boot 父依赖：




```
\<parent>


   \<groupId>org.springframework.boot\</groupId>


   \<artifactId>spring-boot-starter-parent\</artifactId>


   \<version>3.1.5\</version>


\</parent>
```



1.  添加具体依赖，例如 Web 开发依赖：




```
\<dependencies>


   \<dependency>


       \<groupId>org.springframework.boot\</groupId>


       \<artifactId>spring-boot-starter-web\</artifactId>


   \</dependency>


\</dependencies>
```



1.  编写启动类：




```
import org.springframework.boot.SpringApplication;


import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication


public class SpringBootDemoApplication {


   public static void main(String\[] args) {


       SpringApplication.run(SpringBootDemoApplication.class, args);


   }


}
```

`@SpringBootApplication`注解整合了`@EnableAutoConfiguration`（开启自动配置）、`@ComponentScan`（扫描组件）和`@Configuration`（配置类）功能。


三、核心特性



### 3.1 自动配置（Auto Configuration）&#xA;

Spring Boot 通过`@EnableAutoConfiguration`注解开启自动配置，根据类路径下的依赖自动配置相关组件。例如，引入`spring-boot-starter-web`依赖后，会自动配置嵌入式 Tomcat 服务器和 Spring MVC 框架。


**条件注解**：




*   `@ConditionalOnClass`：当类路径下存在指定类时生效。


*   `@ConditionalOnMissingBean`：当容器中不存在指定类型的 Bean 时生效。


*   `@ConditionalOnProperty`：当配置文件中存在指定属性且满足条件时生效。


### 3.2 起步依赖（Starter Dependencies）&#xA;

起步依赖是一组预定义的依赖集合，通过命名规范快速引入项目所需功能。常用起步依赖：




*   `spring-boot-starter-web`：Web 应用开发，包含 Spring MVC、Tomcat 等。


*   `spring-boot-starter-data-jpa`：基于 JPA 的数据库访问，集成 Hibernate。


*   `spring-boot-starter-test`：测试模块，包含 JUnit 5、Mockito 等。


*   `spring-boot-starter-security`：安全认证与授权。


### 3.3 配置文件&#xA;

Spring Boot 支持多种配置方式：




1.  **application.properties**：传统键值对格式




```
server.port=8080


spring.datasource.url=jdbc:mysql://localhost:3306/mydb


spring.datasource.username=root


spring.datasource.password=123456
```



1.  **application.yml**：YAML 格式，简洁直观




```
server:


 port: 8080


spring:


 datasource:


   url: jdbc:mysql://localhost:3306/mydb


   username: root


   password: 123456
```



1.  **命令行参数**：启动时通过`--`指定，如`java -jar myapp.jar --server.port=8081`。


2.  **环境变量**：系统环境变量可覆盖配置文件中的值。


### 3.4 监控与管理（Actuator）&#xA;

引入`spring-boot-starter-actuator`依赖后，可监控和管理应用：




```
\<dependency>


   \<groupId>org.springframework.boot\</groupId>


   \<artifactId>spring-boot-starter-actuator\</artifactId>


\</dependency>
```

常用端点：




*   `/actuator/health`：检查应用健康状态。


*   `/actuator/info`：显示应用自定义信息。


*   `/actuator/metrics`：展示应用指标数据，如内存、CPU 使用情况。


*   `/actuator/httptrace`：记录 HTTP 请求与响应信息。


四、Web 开发


```java
import org.springframework.web.bind.annotation.GetMapping;


import org.springframework.web.bind.annotation.RestController;


@RestController


public class HelloController {


   @GetMapping("/hello")


   public String hello() {


      return "Hello, Spring Boot!";

   }


}
```

`@RestController`是`@Controller`和`@ResponseBody`的组合，直接返回对象会自动序列化为 JSON 或文本响应。


### 4.2 请求映射&#xA;



*   `@GetMapping`：处理 GET 请求。


*   `@PostMapping`：处理 POST 请求。


*   `@PutMapping`：处理 PUT 请求。


*   `@DeleteMapping`：处理 DELETE 请求。


*   `@RequestMapping`：通用请求映射，可指定多种 HTTP 方法。


### 4.3 参数绑定&#xA;



1.  **路径参数**：




```
@GetMapping("/user/{id}")


public String getUserById(@PathVariable Long id) {


   return "User with id " + id;


}
```



1.  **请求参数**：




```
@GetMapping("/users")


public String getUsers(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {


   return "Page " + page + ", Size " + size;


}
```



1.  **请求体参数**：




```
import org.springframework.web.bind.annotation.PostMapping;


import org.springframework.web.bind.annotation.RequestBody;


public class User {


   private String name;


   private int age;


   // getters and setters


}


@PostMapping("/users")


public User createUser(@RequestBody User user) {


   return user;


}
```

五、数据访问



### 5.1 Spring Data JPA&#xA;



1.  引入`spring-boot-starter-data-jpa`依赖。


2.  定义实体类：




```
import javax.persistence.Entity;


import javax.persistence.GeneratedValue;


import javax.persistence.GenerationType;


import javax.persistence.Id;


@Entity


public class User {


   @Id


   @GeneratedValue(strategy = GenerationType.IDENTITY)


   private Long id;


   private String name;


   private int age;


   // getters and setters


}
```



1.  定义 Repository 接口：




```
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository\<User, Long> {


}
```



1.  使用 Repository：




```
import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.web.bind.annotation.GetMapping;


import org.springframework.web.bind.annotation.RestController;


import java.util.List;


@RestController


public class UserController {


   @Autowired


   private UserRepository userRepository;


   @GetMapping("/users")


   public List\<User> getUsers() {


       return userRepository.findAll();


   }


}
```

### 5.2 原生 JDBC&#xA;



1.  引入`spring-boot-starter-jdbc`依赖。


2.  配置数据源。


3.  使用`JdbcTemplate`操作数据库：




```
import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.jdbc.core.JdbcTemplate;


import org.springframework.web.bind.annotation.GetMapping;


import org.springframework.web.bind.annotation.RestController;


import java.util.List;


import java.util.Map;


@RestController


public class JdbcController {


   @Autowired


   private JdbcTemplate jdbcTemplate;


   @GetMapping("/jdbc/users")


   public List\<Map\<String, Object>> getUsers() {


       return jdbcTemplate.queryForList("SELECT \* FROM users");


   }


}
```

六、测试



### 6.1 单元测试&#xA;

使用`@SpringBootTest`和`@Test`注解编写单元测试：




```
import org.junit.jupiter.api.Test;


import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.boot.test.context.SpringBootTest;


import static org.junit.jupiter.api.Assertions.assertEquals;


@SpringBootTest


public class HelloControllerTest {


   @Autowired


   private HelloController helloController;


   @Test


   public void testHello() {


       String result = helloController.hello();


       assertEquals("Hello, Spring Boot!", result);


   }


}
```

### 6.2 集成测试&#xA;

使用`@WebMvcTest`进行 Web 层集成测试：




```
import org.junit.jupiter.api.Test;


import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;


import org.springframework.test.web.servlet.MockMvc;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;


import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;


import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(HelloController.class)


public class HelloControllerIntegrationTest {


   @Autowired


   private MockMvc mockMvc;


   @Test


   public void testHello() throws Exception {


       mockMvc.perform(get("/hello"))


           .andExpect(status().isOk())


           .andExpect(content().string("Hello, Spring Boot!"));


   }


}
```

七、部署



### 7.1 打包成可执行 JAR&#xA;

在`pom.xml`中添加插件：




```
\<build>


   \<plugins>


       \<plugin>


           \<groupId>org.springframework.boot\</groupId>


           \<artifactId>spring-boot-maven-plugin\</artifactId>


       \</plugin>


   \</plugins>


\</build>
```

执行`mvn clean package`命令，在`target`目录生成可执行 JAR 包，通过`java -jar myapp.jar`运行。


### 7.2 部署到容器&#xA;

将项目打成`war`包部署到 Tomcat 等容器：




1.  修改启动类继承`SpringBootServletInitializer`并重写`configure`方法：




```
import org.springframework.boot.builder.SpringApplicationBuilder;


import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;


@SpringBootApplication


public class SpringBootDemoApplication extends SpringBootServletInitializer {


   @Override


   protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {


       return application.sources(SpringBootDemoApplication.class);


   }


   public static void main(String\[] args) {


       SpringApplication.run(SpringBootDemoApplication.class, args);


   }


}
```



1.  在`pom.xml`中修改`packaging`为`war`，并排除嵌入式 Tomcat 依赖：




```
\<packaging>war\</packaging>


\<dependencies>


   \<dependency>


       \<groupId>org.springframework.boot\</groupId>


       \<artifactId>spring-boot-starter-tomcat\</artifactId>


       \<scope>provided\</scope>


   \</dependency>


\</dependencies>
```



1.  执行`mvn clean package`生成`war`包，部署到容器。


以上笔记涵盖 Spring Boot 基础到进阶知识。若你想对某部分内容深入学习，如安全配置、消息队列集成，随时和我说。