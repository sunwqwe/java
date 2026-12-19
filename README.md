# Java 学习记录与实践

## 项目介绍

本仓库用于系统记录 Java 编程语言的学习过程，涵盖 Java 基础语法、面向对象编程、集合框架、IO、多线程、网络编程、JSON 处理、Maven 项目管理及自动化测试等内容。

通过理论学习、代码练习、单元测试和项目实践，逐步建立完整的 Java 编程能力，为后续 Java 后端开发和网络安全研究打下基础。

**项目名称：** JavaStudy

## 开发环境

| 项目 | 配置 |
|---|---|
| 操作系统 | Windows |
| IDE | IntelliJ IDEA 2026.2.0.1 |
| JDK | OpenJDK 17 |
| 编程语言 | Java |
| 项目管理 | Maven |
| 版本控制 | Git |
| 代码托管 | GitHub |

---

## 一、Java 基础语法

- 变量与数据类型
- 基本数据类型与引用数据类型
- 运算符与类型转换
- 条件判断：if、else、switch
- 循环结构：for、while、do-while
- 一维数组与二维数组
- 方法定义、参数与返回值
- 方法重载

## 二、面向对象编程（OOP）

- 类与对象
- 成员变量与成员方法
- 构造方法
- this 关键字
- 封装与访问控制
- static 静态成员
- final 关键字
- 继承与 super
- 方法重写
- 多态
- 抽象类与抽象方法
- 接口与接口实现
- 内部类
- 匿名内部类

## 三、Java 集合框架

### List
- ArrayList
- LinkedList
- 元素添加、删除与查询

### Set
- HashSet
- TreeSet
- 集合去重
- equals() 与 hashCode()
- 集合排序

### Map
- HashMap
- put()、get()、remove()
- keySet()、values()、entrySet()
- containsKey()、containsValue()
- getOrDefault()
- putIfAbsent()

## 四、Java 泛型

- 泛型类
- 泛型方法
- 泛型接口
- 类型参数
- 无界通配符 <?>
- 上界通配符 <? extends T>
- 下界通配符 <? super T>
- PECS 原则

## 五、Java IO 与文件操作

### 文件基础
- File 类
- 文件创建与删除
- 文件名称与绝对路径
- 文件与目录判断

### 字符流与字节流
- FileReader、FileWriter
- BufferedReader、BufferedWriter
- FileInputStream、FileOutputStream
- 文件读取与写入
- 文件追加与复制
- try-with-resources

### 文件遍历与搜索
- listFiles()
- isDirectory()、isFile()
- getName()、getAbsolutePath()
- 递归遍历目录
- 按文件名与文件后缀搜索

## 六、Lambda 与 Stream API

- Lambda 表达式
- 函数式编程基础
- Stream 数据流
- filter() 数据过滤
- map() 数据映射
- forEach() 遍历
- sorted() 排序
- count() 统计
- max() / min() 最大值与最小值

## 七、异常处理

- try-catch-finally
- 常见运行时异常
- throw 与 throws
- 自定义异常
- 检查型异常与非检查型异常

## 八、多线程与并发编程

- Thread 线程创建与启动
- Runnable 与 Callable
- sleep()、join()
- synchronized 同步机制
- volatile 关键字
- Atomic 原子类
- ReentrantLock
- TryLock
- 线程池与 ThreadPoolExecutor
- ConcurrentHashMap
- 并发集合
- CompletableFuture 异步编程
- 并发安全问题

## 九、Java 网络编程

- TCP Socket 通信
- TCP 服务端与客户端
- 多线程 TCP 服务端
- UDP 通信
- HttpURLConnection
- HTTP GET 与 POST
- JSON 数据传输

## 十、JSON 数据处理

- Jackson 基础
- Java 对象与 JSON 互相转换
- 集合与 JSON 转换
- JsonNode 树模型
- JSON 文件读取与写入

## 十一、Maven 与自动化测试

### Maven
- Maven 项目结构
- pom.xml 配置
- 依赖管理
- 生命周期
- clean、package、verify
- Maven 插件管理
- Shade Plugin 打包

### JUnit
- 单元测试
- 测试方法与断言
- 异常测试
- 测试用例组织

### Mockito
- Mock 对象
- when() 与 thenReturn()
- verify() 验证调用
- 模拟依赖对象
- 业务逻辑单元测试

### JaCoCo
- 代码覆盖率
- 行覆盖率
- 分支覆盖率
- 测试报告生成
- 覆盖率分析

---

## 十二、后续学习计划

按照 Java 后端开发主线继续推进。

| 阶段 | 学习方向 | 主要内容 |
|---|---|---|
| 1 | Java 工程化 | SLF4J、Logback、项目规范 |
| 2 | 数据库基础 | MySQL、SQL、索引、事务 |
| 3 | JDBC | 数据库连接与 CRUD |
| 4 | Java Web | HTTP、Servlet、Cookie、Session |
| 5 | Spring Framework | IoC、DI、AOP |
| 6 | Spring Boot | REST API、配置管理、项目开发 |
| 7 | MyBatis | ORM、动态 SQL |
| 8 | Redis | 缓存、数据结构 |
| 9 | 消息队列 | RabbitMQ、Kafka 基础 |
| 10 | 综合项目 | 用户管理、权限认证、业务 API |
| 11 | 项目部署 | Linux、Docker、Nginx |

## 十三、Java 进阶与底层原理

在完成主要后端开发基础后，进一步学习：

- Java 反射机制
- Java 注解
- 动态代理
- JVM 内存结构
- 类加载机制
- 垃圾回收机制
- 字节码基础
- Java 性能分析与调优

## 十四、Java 与网络安全研究方向

在具备 Java 开发能力后，逐步结合网络安全开展研究：

- Java Web 安全基础
- Java Web 请求处理机制
- Spring Security
- Java 代码安全审计
- 反序列化安全研究
- SQL 注入与防御
- SSRF 漏洞原理与防御
- Java 安全组件与框架审计
- 漏洞复现与安全测试

所有安全测试均以授权环境和本地实验环境为基础。

---

## 十五、学习目标

1. 熟练掌握 Java 核心语法与面向对象编程。
2. 理解集合、泛型、异常处理和 IO 机制。
3. 掌握多线程、网络编程及 JVM 基础。
4. 熟悉 Maven、JUnit、Mockito 等工程化工具。
5. 掌握 MySQL、Spring Boot、MyBatis、Redis 等后端技术。
6. 能够独立设计、开发、测试和部署 Java 后端项目。
7. 将 Java 编程能力与网络安全、软件安全研究相结合。

---

## 十六、项目说明

本仓库是个人 Java 学习与实践项目，持续更新课程代码、实验记录和项目实践。

**学习方式：**
- 理论知识学习
- IntelliJ IDEA 编码实践
- 程序运行与调试
- 单元测试与代码覆盖率分析
- Git 版本管理
- 独立项目开发

欢迎交流与学习。

**持续学习，持续实践。**
