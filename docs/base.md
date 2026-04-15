# Java 语法全面总结（面向现代 Java 21+）

本文按“从基础到进阶”的顺序整理 Java 语法知识点，强调当前仍推荐的现代实践，避免过时技术点（如 `Date`/`Calendar` 旧时间 API、`Vector`/`Hashtable`、原始类型泛型滥用等）。

---

## 1. 程序结构与入口

### 1.1 基本结构

```java
package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Java");
    }
}
```

- 一个 `.java` 文件可包含多个类，但最多一个 `public` 顶级类，且文件名必须与其一致。
- 程序入口是 `public static void main(String[] args)`。
- `package` 声明必须位于文件顶部（注释后、`import` 前）。

### 1.2 注释

- 单行注释：`// ...`
- 多行注释：`/* ... */`
- 文档注释：`/** ... */`（用于 Javadoc）

---

## 2. 标识符、关键字与命名规范

### 2.1 标识符规则

- 由字母、数字、下划线 `_`、美元符 `$` 组成。
- 不能以数字开头，不能是关键字。
- 区分大小写。

### 2.2 常见命名规范（推荐）

- 类/接口/枚举/注解：`UpperCamelCase`，如 `UserService`
- 方法/变量：`lowerCamelCase`，如 `getUserById`
- 常量：`UPPER_SNAKE_CASE`，如 `MAX_RETRY_COUNT`
- 包名：全小写，层级清晰，如 `org.company.project.module`

---

## 3. 变量、类型与字面量

## 3.1 基本数据类型（8 种）

- 整型：`byte` `short` `int` `long`
- 浮点：`float` `double`
- 字符：`char`
- 布尔：`boolean`

```java
int age = 18;
long total = 10_000_000L;
double price = 19.99;
boolean active = true;
char grade = 'A';
```

### 3.2 引用类型

- 类（如 `String`、`List<String>`）
- 接口实现对象
- 数组
- 枚举、记录（`record`）等

### 3.3 局部变量类型推断 `var`

`var` 只能用于**局部变量**（方法内、`for` 循环中等），不能用于字段、方法参数、返回值。

```java
var names = List.of("Tom", "Jerry"); // 推断为 List<String>
```

### 3.4 常量

使用 `final` 修饰不可重新赋值的变量：

```java
final int timeoutSeconds = 30;
```

---

## 4. 运算符

- 算术：`+ - * / %`
- 赋值：`= += -= *= /= %=`
- 比较：`== != > < >= <=`
- 逻辑：`&& || !`
- 位运算：`& | ^ ~ << >> >>>`
- 三元：`condition ? a : b`
- `instanceof`：类型检查（支持模式匹配）

```java
if (obj instanceof String s) {
    System.out.println(s.length());
}
```

---

## 5. 流程控制

### 5.1 分支：`if / else`

```java
if (score >= 90) {
    System.out.println("A");
} else if (score >= 60) {
    System.out.println("B");
} else {
    System.out.println("C");
}
```

### 5.2 `switch`（语句与表达式）

现代 Java 推荐优先使用 `switch` 表达式。

```java
String level = switch (score / 10) {
    case 10, 9 -> "A";
    case 8, 7 -> "B";
    case 6 -> "C";
    default -> "D";
};
```

### 5.3 循环

- `for`
- 增强 `for-each`
- `while`
- `do-while`

```java
for (int i = 0; i < 3; i++) {
    System.out.println(i);
}

for (var n : List.of(1, 2, 3)) {
    System.out.println(n);
}
```

### 5.4 跳转语句

- `break`：结束当前循环/`switch`
- `continue`：跳过本次循环后续语句
- `return`：结束方法并可返回值

---

## 6. 数组与字符串

### 6.1 数组

```java
int[] nums = {1, 2, 3};
int first = nums[0];
int len = nums.length;
```

- 数组长度固定，不可动态扩容。
- 越界会抛 `ArrayIndexOutOfBoundsException`。

### 6.2 字符串 `String`

- `String` 不可变（immutable）。
- 字符串拼接高频场景优先 `StringBuilder`。

```java
String s = "Hello";
String t = s + " Java";

StringBuilder sb = new StringBuilder();
sb.append("A").append("B");
String result = sb.toString();
```

---

## 7. 面向对象语法（OOP）

## 7.1 类与对象

```java
public class User {
    private String name;
    private int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
```

### 7.2 封装、继承、多态

- 封装：字段私有，暴露必要方法。
- 继承：`extends`
- 多态：父类型引用指向子类对象，运行期动态绑定。

```java
Animal a = new Dog();
a.sound(); // 调用 Dog 的实现
```

### 7.3 方法重载与重写

- 重载（overload）：同名方法，参数列表不同（编译期多态）。
- 重写（override）：子类重写父类可继承方法（运行期多态）。

### 7.4 访问修饰符

- `private`：仅当前类
- 默认（无修饰）：同包
- `protected`：同包 + 不同包子类
- `public`：所有位置可见

### 7.5 `this` / `super`

- `this`：当前对象引用
- `super`：父类引用，可调用父类构造和方法

---

## 8. 抽象类、接口、默认方法

### 8.1 抽象类

- 使用 `abstract` 修饰，可含抽象方法和具体方法。
- 子类需实现抽象方法（除非子类也是抽象类）。

### 8.2 接口

- 可定义常量、抽象方法、默认方法（`default`）、静态方法。
- 类可实现多个接口。

```java
interface Printable {
    void print();

    default void printHeader() {
        System.out.println("== HEADER ==");
    }
}
```

### 8.3 密封类（Sealed Classes）

适用于“受控继承层次”，明确允许哪些子类继承。

```java
public sealed class Shape permits Circle, Rectangle {}
final class Circle extends Shape {}
final class Rectangle extends Shape {}
```

---

## 9. 枚举、记录、注解

### 9.1 枚举 `enum`

```java
enum Status {
    NEW, PROCESSING, DONE
}
```

- 可有字段、构造方法、普通方法。
- 适合固定离散状态值。

### 9.2 记录 `record`

适合不可变数据载体，自动生成构造、访问器、`equals/hashCode/toString`。

```java
public record UserDTO(String name, int age) {}
```

### 9.3 注解 `annotation`

- 内置：`@Override`、`@Deprecated`、`@SuppressWarnings`
- 元注解：`@Target`、`@Retention` 等
- 常用于框架元数据标注

---

## 10. 泛型（Generics）

### 10.1 基本用法

```java
List<String> names = new ArrayList<>();
names.add("Alice");
```

- 避免使用原始类型（如裸 `List`）。
- 编译期类型安全，减少类型转换。

### 10.2 泛型类与方法

```java
class Box<T> {
    private T value;
    public T getValue() { return value; }
    public void setValue(T value) { this.value = value; }
}

public static <T> T first(List<T> list) {
    return list.get(0);
}
```

### 10.3 通配符

- `? extends T`：上界，适合“读”
- `? super T`：下界，适合“写”

口诀：**PECS**（Producer Extends, Consumer Super）

---

## 11. 集合框架（Collections）

### 11.1 常用集合

- `List`：有序可重复（`ArrayList` 常用）
- `Set`：无重复（`HashSet` 常用）
- `Map`：键值对（`HashMap` 常用）
- `Queue/Deque`：队列/双端队列

### 11.2 不可变集合工厂（Java 9+）

```java
var list = List.of("A", "B");
var map = Map.of("k1", 1, "k2", 2);
```

> 注意：`of()` 返回不可变集合，修改会抛 `UnsupportedOperationException`。

### 11.3 遍历

```java
for (var e : map.entrySet()) {
    System.out.println(e.getKey() + "=" + e.getValue());
}

map.forEach((k, v) -> System.out.println(k + ":" + v));
```

---

## 12. 异常处理

### 12.1 异常体系

- `Throwable`
  - `Error`（一般不处理）
  - `Exception`
    - 受检异常（checked）：必须显式处理或抛出
    - 非受检异常（unchecked，`RuntimeException`）

### 12.2 `try-catch-finally`

```java
try {
    risky();
} catch (IOException e) {
    throw new UncheckedIOException(e);
} finally {
    cleanup();
}
```

### 12.3 try-with-resources（推荐）

```java
try (var in = Files.newBufferedReader(path)) {
    return in.readLine();
}
```

资源自动关闭，避免泄漏。

---

## 13. Lambda、函数式接口与 Stream

### 13.1 函数式接口

只有一个抽象方法的接口，可用 `@FunctionalInterface` 标注。

```java
@FunctionalInterface
interface Converter<F, T> {
    T convert(F from);
}
```

### 13.2 Lambda 表达式

```java
Converter<String, Integer> c = s -> Integer.parseInt(s);
```

### 13.3 方法引用

```java
Function<String, Integer> f = Integer::parseInt;
```

### 13.4 Stream API

```java
var result = List.of("a", "bb", "ccc").stream()
        .filter(s -> s.length() >= 2)
        .map(String::toUpperCase)
        .toList();
```

- 常见中间操作：`filter` `map` `flatMap` `sorted` `distinct`
- 终止操作：`toList` `collect` `count` `findFirst` `anyMatch` `reduce`

---

## 14. 时间 API（java.time）

推荐使用 `java.time`（Java 8+）：

- `LocalDate`：日期
- `LocalTime`：时间
- `LocalDateTime`：日期时间
- `Instant`：时间戳
- `Duration` / `Period`：时间间隔
- `ZonedDateTime`：含时区时间

```java
var now = LocalDateTime.now();
var tomorrow = LocalDate.now().plusDays(1);
```

---

## 15. I/O 与 NIO.2（现代文件操作）

优先使用 `java.nio.file` 的 `Path`/`Files`：

```java
Path path = Path.of("data.txt");
Files.writeString(path, "hello");
String content = Files.readString(path);
```

常用：

- `Files.exists`
- `Files.createDirectories`
- `Files.copy/move/delete`
- `Files.newBufferedReader/newBufferedWriter`

---

## 16. 并发语法与常用工具

### 16.1 线程基础

实现方式：

- 继承 `Thread`（较少直接使用）
- 实现 `Runnable`
- 实现 `Callable<V>` + `Future`

更推荐使用线程池与并发框架，而非手工创建大量线程。

### 16.2 线程池

```java
ExecutorService pool = Executors.newFixedThreadPool(4);
Future<Integer> f = pool.submit(() -> 1 + 2);
pool.shutdown();
```

### 16.3 CompletableFuture

```java
CompletableFuture.supplyAsync(() -> "data")
        .thenApply(String::toUpperCase)
        .thenAccept(System.out::println);
```

### 16.4 虚拟线程（Java 21 正式）

```java
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    executor.submit(() -> doIOWork());
}
```

适合高并发 I/O 场景，显著降低线程资源成本。

---

## 17. 模块化（JPMS）

`module-info.java` 示例：

```java
module org.example.app {
    requires java.net.http;
    exports org.example.api;
}
```

- `requires`：声明依赖模块
- `exports`：导出包
- `opens`：反射开放（框架常用）

---

## 18. 反射与类型信息（基础语法层面）

### 18.1 Class 对象

```java
Class<?> clazz = String.class;
```

### 18.2 反射调用（谨慎）

- 可获取字段、方法、构造器并操作
- 反射有性能与封装性成本，优先常规调用

---

## 19. 常见关键语法细节

- `==` 比较基本类型值；比较对象引用地址
- 对象内容比较优先 `equals`
- `Objects.equals(a, b)` 可安全处理 `null`
- `hashCode` 与 `equals` 必须一致性实现
- `BigDecimal` 金额计算避免 `double` 精度问题
- `Optional` 适合返回值表达“可能为空”，不建议作字段/参数滥用

---

## 20. 现代 Java 推荐实践（语法相关）

- 优先使用不可变对象与不可变集合
- 用 `record` 表达 DTO/值对象
- 用 `switch` 表达式替代冗长 `if-else`
- 用模式匹配减少显式类型转换
- 使用 `try-with-resources` 管理资源
- 集合与泛型不使用原始类型
- 新代码优先 `java.time` 和 `java.nio.file`

---

## 21. 学习路径建议（语法方向）

1. 基础语法：类型、流程控制、方法、数组、字符串
2. OOP：类、继承、多态、抽象类、接口
3. 进阶：泛型、集合、异常、I/O
4. 现代能力：Lambda、Stream、record、sealed、switch 表达式、模式匹配
5. 并发：线程池、CompletableFuture、虚拟线程

---

## 22. Project、Module、Package、Class 体系

这一组概念是 Java 工程组织的主干。可以记成：

`Project > Module > Package > Class`

### 22.1 四者定义与职责

- **Project（项目）**  
  一个完整可构建、可发布、可部署的工程单元。通常由 Maven/Gradle 管理，可能包含一个或多个模块。

- **Module（模块）**  
  在工程层面可独立构建的子单元。  
  在 Java 9+ 语言层面，模块由 `module-info.java` 声明依赖与导出边界（JPMS）。

- **Package（包）**  
  类的逻辑命名空间，用于组织代码与访问控制。包名建议全小写、按域名反写组织。

- **Class（类）**  
  最小可复用代码单元，承载状态和行为。接口、枚举、记录本质上也属于类型定义层。

### 22.2 常见目录结构（Maven/Gradle）

```text
my-app/                           # Project
  pom.xml / build.gradle
  src/main/java/
    org/example/app/              # Package
      Main.java                   # Class
  src/test/java/
    org/example/app/
      MainTest.java
```

多模块项目示例：

```text
my-system/                        # Project
  pom.xml / settings.gradle
  app-api/                        # Module
    src/main/java/org/example/api/
  app-core/                       # Module
    src/main/java/org/example/core/
  app-web/                        # Module
    src/main/java/org/example/web/
```

### 22.3 Package 与文件路径关系

`package` 声明必须与目录层级一致：

```java
package org.example.core.service;
```

对应推荐路径：

`src/main/java/org/example/core/service/`

> 包路径不一致会导致编译、导入和 IDE 索引问题。

### 22.4 import 规则与冲突处理

- 优先导入具体类型：`import java.util.List;`
- 避免通配符导入：`import java.util.*;`（可读性差，易冲突）
- 同名类型冲突时，使用全限定名：

```java
java.util.Date utilDate = new java.util.Date();
```

### 22.5 Module（JPMS）与 Package 的边界关系

`module-info.java` 是模块级“对外契约”：

```java
module org.example.app {
    requires java.net.http;
    exports org.example.api;
    opens org.example.internal to com.fasterxml.jackson.databind;
}
```

- `exports`：允许其他模块编译期访问该包的 `public` 类型
- 未导出的包，即使类是 `public`，外部模块也无法直接使用
- `opens`：为反射开放（常见于序列化/依赖注入框架）

### 22.6 Class 设计与组织建议

- 一个文件一个 `public` 顶级类，文件名与类名一致
- 优先“小而清晰”的类，单一职责
- 领域模型可用 `record` 表达不可变数据
- 对外 API 放在 `api` 包，内部实现放 `internal`/`impl` 包（必要时不导出）
- 测试类命名建议：`XxxTest`，与被测类包结构尽量对齐

### 22.7 package-private（默认访问）实践

不写修饰符即为包级可见，适合“模块内部协作、对外隐藏”：

```java
class OrderValidator {
    boolean isValid(Order order) {
        return order != null;
    }
}
```

这能减少不必要的 `public` 暴露，降低耦合。

### 22.8 典型分层包结构（参考）

```text
org.example.order
  ├─ api          # 对外接口/DTO
  ├─ application  # 用例编排
  ├─ domain       # 领域模型与规则
  ├─ infrastructure # 持久化、消息、第三方集成
  └─ config       # 配置
```

重点不是固定命名，而是“职责边界稳定、依赖方向清晰”。

---

## 23. 速记总览

- Java 是“静态类型 + 面向对象 + 多范式（函数式支持）”语言
- 语法核心主线：**类型系统 + 控制流 + OOP + 泛型 + 异常 + 集合 + 并发**
- 现代 Java 的关键升级点：**Lambda/Stream、record、模式匹配、虚拟线程**
- 生产开发优先关注：**可读性、类型安全、资源安全、并发正确性**
