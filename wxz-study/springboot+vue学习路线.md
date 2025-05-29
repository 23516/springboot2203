<<<<<<< HEAD
# Spring Boot + Vue 前后端全栈学习路线

一.目录
1. [学习目标](#学习目标)
2. [前置知识](#前置知识)
3. [后端（Spring Boot）学习路线](#后端spring-boot学习路线)
4. [前端（Vue）学习路线](#前端vue学习路线)
5. [前后端整合](#前后端整合)
6. [项目实战](#项目实战)
7. [进阶学习](#进阶学习)
8. [学习建议](#学习建议)
9. [参考资料](#参考资料)

---

二.学习目标
- 掌握 Spring Boot 后端开发技术
- 掌握 Vue 前端开发技术
- 实现前后端分离架构的项目开发与部署
- 熟悉 RESTful API 设计与通信

---

三.前置知识
- **基础要求**：
  - Java 基础（面向对象、集合、IO 等）
  - JavaScript/ES6+ 语法
  - HTML/CSS 基础
  - 数据库基础（SQL、MySQL/PostgreSQL）
- **工具准备**：
  - JDK 11+、Maven/Gradle、Node.js、IDEA、VSCode
  - Postman（API 测试）、Git（版本控制）

---

四.后端（Spring Boot）学习路线

### 第一阶段：Spring Boot 基础
1. **Spring Boot 入门**
   - Spring Boot 特性与优势
   - 使用 Spring Initializr 创建项目
   - 配置文件（`application.properties`/`yml`）
2. **Web 开发基础**
   - 编写 RESTful API
   - 注解：`@RestController`, `@RequestMapping`, `@GetMapping` 等
   - 参数传递：`@RequestParam`, `@PathVariable`, `@RequestBody`
3. **数据持久化**
   - Spring Data JPA 或 MyBatis
   - 集成 MySQL/PostgreSQL
   - 事务管理（`@Transactional`）
4. **接口文档化**
   - 使用 Swagger/OpenAPI 生成 API 文档

### 第二阶段：进阶技术
1. **安全与鉴权**
   - Spring Security 或 JWT 实现身份验证
2. **缓存与性能优化**
   - Redis 集成（缓存、Session 共享）
3. **消息队列**
   - RabbitMQ/Kafka 基础使用
4. **测试**
   - 单元测试（JUnit 5）
   - 集成测试（`@SpringBootTest`）

---

五.前端（Vue）学习路线

### 第一阶段：Vue 基础
1. **Vue 核心语法**
   - 模板语法、指令（`v-if`, `v-for`, `v-model`）
   - 组件化开发（Props、自定义事件）
   - Vue 生命周期
2. **状态管理**
   - Vuex（State/Mutations/Actions）或 Pinia
3. **路由管理**
   - Vue Router 实现 SPA（动态路由、导航守卫）
4. **工程化**
   - Vue CLI 或 Vite 脚手架
   - Webpack 基础配置

### 第二阶段：进阶技术
1. **UI 框架**
   - Element Plus/Ant Design Vue/Quasar
2. **TypeScript 支持**
   - Vue 3 + TypeScript 开发
3. **性能优化**
   - 代码分割、懒加载
   - 服务端渲染（Nuxt.js）

---

六.前后端整合
1. **通信方式**
   - 通过 Axios 发送 HTTP 请求
   - 跨域问题解决（CORS 配置、Nginx 代理）
2. **项目联调**
   - 接口对接（JSON 数据格式处理）
   - 全局错误处理与拦截器
3. **部署实践**
   - 后端打包为 JAR 并部署（Docker 可选）
   - 前端打包静态资源并部署（Nginx）

---

七.项目实战
### 项目示例
1. **博客系统**
   - 功能：用户注册登录、文章发布、评论管理
   - 技术栈：Spring Boot + JPA + Vue 3 + Element Plus
2. **电商平台（简化版）**
   - 功能：商品展示、购物车、订单管理
   - 技术栈：Spring Boot + MyBatis + Redis + Vue 3 + Pinia

### 开发流程
1. 需求分析与接口设计
2. 后端 API 实现与测试（Postman）
3. 前端页面开发与联调
4. 自动化测试与部署

---

八.进阶学习
1. **微服务架构**
   - Spring Cloud Alibaba（Nacos/Sentinel/Gateway）
2. **前端工程化**
   - 自动化部署（CI/CD）、代码规范（ESLint）
3. **全栈监控**
   - Prometheus + Grafana 监控系统

---

## 学习建议
- **分阶段学习**：先掌握后端或前端基础，再逐步整合
- **动手实践**：每个阶段完成小项目（如 TodoList）
- **参与开源**：阅读 GitHub 上的全栈项目源码
- **持续更新**：关注 Spring 和 Vue 官方文档更新

---

## 参考资料
- **Spring Boot**
  - [Spring Boot 官方文档](https://spring.io/projects/spring-boot)
  - 《Spring Boot 实战》
- **Vue**
  - [Vue 3 官方文档](https://vuejs.org/)
  - 《Vue.js 设计与实现》
- **全栈项目**
  - GitHub 搜索关键词：`spring boot vue fullstack`
=======
# Spring Boot + Vue 前后端全栈学习路线

一.目录
1. [学习目标](#学习目标)
2. [前置知识](#前置知识)
3. [后端（Spring Boot）学习路线](#后端spring-boot学习路线)
4. [前端（Vue）学习路线](#前端vue学习路线)
5. [前后端整合](#前后端整合)
6. [项目实战](#项目实战)
7. [进阶学习](#进阶学习)
8. [学习建议](#学习建议)
9. [参考资料](#参考资料)

---

二.学习目标
- 掌握 Spring Boot 后端开发技术
- 掌握 Vue 前端开发技术
- 实现前后端分离架构的项目开发与部署
- 熟悉 RESTful API 设计与通信

---

三.前置知识
- **基础要求**：
  - Java 基础（面向对象、集合、IO 等）
  - JavaScript/ES6+ 语法
  - HTML/CSS 基础
  - 数据库基础（SQL、MySQL/PostgreSQL）
- **工具准备**：
  - JDK 11+、Maven/Gradle、Node.js、IDEA、VSCode
  - Postman（API 测试）、Git（版本控制）

---

四.后端（Spring Boot）学习路线

### 第一阶段：Spring Boot 基础
1. **Spring Boot 入门**
   - Spring Boot 特性与优势
   - 使用 Spring Initializr 创建项目
   - 配置文件（`application.properties`/`yml`）
2. **Web 开发基础**
   - 编写 RESTful API
   - 注解：`@RestController`, `@RequestMapping`, `@GetMapping` 等
   - 参数传递：`@RequestParam`, `@PathVariable`, `@RequestBody`
3. **数据持久化**
   - Spring Data JPA 或 MyBatis
   - 集成 MySQL/PostgreSQL
   - 事务管理（`@Transactional`）
4. **接口文档化**
   - 使用 Swagger/OpenAPI 生成 API 文档

### 第二阶段：进阶技术
1. **安全与鉴权**
   - Spring Security 或 JWT 实现身份验证
2. **缓存与性能优化**
   - Redis 集成（缓存、Session 共享）
3. **消息队列**
   - RabbitMQ/Kafka 基础使用
4. **测试**
   - 单元测试（JUnit 5）
   - 集成测试（`@SpringBootTest`）

---

五.前端（Vue）学习路线

### 第一阶段：Vue 基础
1. **Vue 核心语法**
   - 模板语法、指令（`v-if`, `v-for`, `v-model`）
   - 组件化开发（Props、自定义事件）
   - Vue 生命周期
2. **状态管理**
   - Vuex（State/Mutations/Actions）或 Pinia
3. **路由管理**
   - Vue Router 实现 SPA（动态路由、导航守卫）
4. **工程化**
   - Vue CLI 或 Vite 脚手架
   - Webpack 基础配置

### 第二阶段：进阶技术
1. **UI 框架**
   - Element Plus/Ant Design Vue/Quasar
2. **TypeScript 支持**
   - Vue 3 + TypeScript 开发
3. **性能优化**
   - 代码分割、懒加载
   - 服务端渲染（Nuxt.js）

---

六.前后端整合
1. **通信方式**
   - 通过 Axios 发送 HTTP 请求
   - 跨域问题解决（CORS 配置、Nginx 代理）
2. **项目联调**
   - 接口对接（JSON 数据格式处理）
   - 全局错误处理与拦截器
3. **部署实践**
   - 后端打包为 JAR 并部署（Docker 可选）
   - 前端打包静态资源并部署（Nginx）

---

七.项目实战
### 项目示例
1. **博客系统**
   - 功能：用户注册登录、文章发布、评论管理
   - 技术栈：Spring Boot + JPA + Vue 3 + Element Plus
2. **电商平台（简化版）**
   - 功能：商品展示、购物车、订单管理
   - 技术栈：Spring Boot + MyBatis + Redis + Vue 3 + Pinia

### 开发流程
1. 需求分析与接口设计
2. 后端 API 实现与测试（Postman）
3. 前端页面开发与联调
4. 自动化测试与部署

---

八.进阶学习
1. **微服务架构**
   - Spring Cloud Alibaba（Nacos/Sentinel/Gateway）
2. **前端工程化**
   - 自动化部署（CI/CD）、代码规范（ESLint）
3. **全栈监控**
   - Prometheus + Grafana 监控系统

---

## 学习建议
- **分阶段学习**：先掌握后端或前端基础，再逐步整合
- **动手实践**：每个阶段完成小项目（如 TodoList）
- **参与开源**：阅读 GitHub 上的全栈项目源码
- **持续更新**：关注 Spring 和 Vue 官方文档更新

---

## 参考资料
- **Spring Boot**
  - [Spring Boot 官方文档](https://spring.io/projects/spring-boot)
  - 《Spring Boot 实战》
- **Vue**
  - [Vue 3 官方文档](https://vuejs.org/)
  - 《Vue.js 设计与实现》
- **全栈项目**
  - GitHub 搜索关键词：`spring boot vue fullstack`
>>>>>>> feat_zz_6391
  - 在线课程平台（Udemy/Coursera/慕课网）