# Java 开发环境与版本特性速查

## 1. Java 开发环境配置流程

1. 安装 JDK（建议优先 LTS 版本，如 17 或 21）。
2. 配置环境变量：
   - `JAVA_HOME` 指向 JDK 安装目录
   - `PATH` 增加 `$JAVA_HOME/bin`
3. 终端验证：
   - `java -version`
   - `javac -version`
4. 安装 IDE（IntelliJ IDEA / Eclipse / VS Code）并设置 Project SDK。
5. 配置构建工具（Maven/Gradle），保证 JDK 版本与项目一致。
6. 运行 HelloWorld，确认可编译可执行。

---

## 2. JDK、JRE、JVM 关系

- **JVM（Java Virtual Machine）**  
  负责执行 Java 字节码（`.class`），实现“一次编译，到处运行”的关键。

- **JRE（Java Runtime Environment）**  
  运行环境，包含 JVM 和核心类库，主要用于“运行 Java 程序”。

- **JDK（Java Development Kit）**  
  开发工具包，包含 JRE 以及 `javac`、`javadoc`、`jdb` 等开发工具，用于“开发 + 编译 + 运行”。

> 包含关系：`JDK > JRE > JVM`

---

## 3. 编译型语言 vs 解释型语言

### 3.1 核心区别

- **编译型语言**  
  在运行前先把源代码编译成机器码或中间目标文件，再执行。  
  特点：启动与运行效率通常更高，错误更早暴露（编译期）。

- **解释型语言**  
  运行时由解释器逐行或逐段翻译并执行源码。  
  特点：开发反馈快、跨平台便捷，但运行性能通常依赖解释器/JIT实现。

### 3.2 Java 属于哪一类

Java 是“**编译 + 解释（并带 JIT）**”的混合模式：

1. `javac` 先把 `.java` 编译为平台无关的字节码（`.class`）
2. JVM 再解释/编译执行字节码
3. HotSpot JIT 会把热点代码编译成本地机器码，提升性能

所以 Java 既具备较强跨平台能力，也能通过 JIT 获得接近原生的运行效率。

---

## 4. Java 程序运行机制

### 4.1 从源码到执行的完整链路

1. **编写源码**：`Hello.java`
2. **编译**：`javac Hello.java` 生成 `Hello.class`
3. **类加载**：JVM 的类加载器把字节码加载到内存
4. **字节码校验**：验证格式与安全性（防止非法字节码）
5. **运行时数据区分配**：如堆、方法区、线程栈、程序计数器等
6. **执行引擎执行**：解释器先执行，热点代码交由 JIT 编译优化
7. **垃圾回收（GC）**：自动回收无用对象内存

### 4.2 “一次编译，到处运行”的原因

- 编译结果是统一字节码，不直接绑定某个操作系统指令集
- 不同平台提供对应 JVM 实现，将同一字节码转换为本地可执行指令

### 4.3 关键组件速记

- **Class Loader**：按需加载类
- **Bytecode Verifier**：校验字节码安全
- **Execution Engine**：解释器 + JIT 执行
- **GC**：自动内存管理
- **JNI**：必要时调用本地代码（如 C/C++ 库）

---

## 5. Java 各版本新增功能特性（重点版本）

下面按常用与里程碑版本总结，便于面试和日常开发快速回顾。

### Java 5（重要基础）
- 泛型（Generics）
- 注解（Annotations）
- 枚举（Enum）
- 自动装箱/拆箱
- 增强 for 循环
- 可变参数
- 并发包 `java.util.concurrent`

### Java 6
- 脚本引擎（javax.script）
- 编译器 API（JSR 199）
- 性能和稳定性增强

### Java 7
- try-with-resources
- switch 支持 String
- 菱形语法（`<>`）
- 多异常捕获
- NIO.2（`Path`、`Files`）
- Fork/Join 框架

### Java 8（里程碑，长期高频使用）
- Lambda 表达式
- 函数式接口
- Stream API
- 方法引用
- 接口默认方法和静态方法
- 新日期时间 API（`java.time`）
- Optional
- CompletableFuture

### Java 9
- 模块化系统（JPMS，`module-info.java`）
- JShell（REPL）
- 集合工厂方法（`List.of()` 等）
- 接口私有方法

### Java 10
- 局部变量类型推断（`var`）
- 垃圾回收器和性能优化

### Java 11（LTS）
- 标准 HTTP Client（`java.net.http`）
- 单文件源码直接运行（`java Hello.java`）
- 字符串 API 增强（`isBlank`、`lines`、`strip`、`repeat`）
- `var` 可用于 Lambda 参数
- TLS/GC/性能改进

### Java 12 / 13（预览特性积累）
- Switch 表达式（预览，后续转正）
- 文本块 Text Blocks（预览）

### Java 14
- Switch 表达式正式版
- Records（预览）
- NullPointerException 诊断增强

### Java 15
- Text Blocks 正式版
- Sealed Classes（预览）
- Hidden Classes

### Java 16
- Records 正式版
- Pattern Matching for `instanceof` 正式版
- 打包工具 `jpackage` 正式

### Java 17（LTS，当前主流）
- Sealed Classes 正式版
- Pattern Matching for switch（预览起步）
- 新随机数生成器 API
- 强封装与安全性提升

### Java 18
- 简单 Web Server（`jwebserver`）
- UTF-8 作为默认字符集
- 文档注释代码片段（Javadoc Snippets）

### Java 19（预览增强）
- 虚拟线程（Virtual Threads，预览）
- 结构化并发（孵化）
- Record Patterns（预览）

### Java 20（预览增强）
- 虚拟线程继续迭代
- Scoped Values（孵化）
- switch/模式匹配能力持续增强

### Java 21（LTS，长期主流）
- **Virtual Threads 正式版**（轻量并发，适合高并发 I/O 场景）
- **Record Patterns 正式版**
- **Pattern Matching for switch 正式版**
- **Sequenced Collections**
- String Templates（预览）
- Structured Concurrency（预览）
- Scoped Values（预览）

### Java 25（LTS，新一代 LTS）
- 延续 21 的并发与语言能力演进，重点在稳定性、性能和可维护性增强
- 多项在 22~24 中迭代的预览/孵化特性逐步成熟（以最终 GA 发布说明为准）
- 更适合新项目作为长期基线版本（生产环境优先考虑 LTS）

### Java 26（非 LTS，快速演进版本）
- 承接 25 之后的新特性探索与优化，通常包含更多预览/孵化能力
- 适合希望提前验证新语法、新并发模型或平台改进的团队
- 生产长期落地一般建议优先 LTS（如 21/25），26 常用于过渡与评估

---

## 6. 版本选型建议

- **新项目**：优先 Java 25（LTS），其次 Java 21（LTS）
- **兼容性优先的存量系统**：Java 8 / 11 / 17 / 21（按中间件与依赖支持选择）
- **团队统一原则**：编译版本、运行版本、CI/CD 版本保持一致
- **生产环境建议**：优先使用 LTS，减少频繁升级带来的风险

---

## 7. 一句话总览

- Java 8 开启函数式编程时代（Lambda + Stream）
- Java 9 引入模块化
- Java 11/17/21/25 是近年最重要的 LTS 里程碑
- Java 21 将现代并发（Virtual Threads）带入正式生产可用阶段，25 延续并强化工程可用性
