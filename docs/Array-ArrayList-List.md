# Java 数组、List 与 ArrayList 全面总结（面向现代 Java 21+）

本文系统整理 Java **数组**、**`List` 接口**与 **`ArrayList` 实现**的核心语法、常用 API 与现代实践，并在文末对比三者的差异与选型建议。

---

## 1. 数组是什么

数组（Array）是 Java 中一种**引用类型**，用于在内存中连续存放**固定数量**、**同类型**的元素。

- 长度在创建后不可改变（不能“扩容”或“缩容”）。
- 元素通过**下标**（从 `0` 开始）访问。
- 可以是基本类型数组（如 `int[]`），也可以是引用类型数组（如 `String[]`）。
- 数组本身也是对象，可赋给父类型 `Object`，也可调用 `clone()`、`getClass()` 等方法。

```java
int[] nums = {1, 2, 3};
System.out.println(nums.length); // 3，注意是 length 字段，不是方法
System.out.println(nums[0]);     // 1
```

---

## 2. 声明与初始化

### 2.1 推荐写法：类型后置

现代 Java 统一使用 **`类型[] 变量名`**，避免 C 风格 `类型 变量名[]`（虽合法但不推荐）。

```java
int[] a;
String[] names;
```

### 2.2 常见初始化方式

**（1）声明并直接赋值（数组字面量）**

```java
int[] nums = {1, 2, 3, 4, 5};
String[] tags = {"java", "array", "docs"};
```

**（2）指定长度，再逐个赋值**

```java
int[] arr = new int[5];   // 默认值：数值型为 0，boolean 为 false，引用型为 null
arr[0] = 10;
arr[1] = 20;
```

**（3）`new` + 字面量（适合需要先声明、后赋值的场景）**

```java
int[] b;
b = new int[]{1, 2, 3}; // 注意：不能写成 b = {1, 2, 3}
```

**（4）匿名数组（仅作参数传递时使用）**

```java
print(new int[]{1, 2, 3});

void print(int[] data) {
    System.out.println(Arrays.toString(data));
}
```

### 2.3 默认值规则

| 元素类型 | 默认值 |
|---------|--------|
| `byte` / `short` / `int` / `long` | `0` |
| `float` / `double` | `0.0` |
| `char` | `'\u0000'` |
| `boolean` | `false` |
| 引用类型 | `null` |

### 2.4 局部变量类型推断 `var`（Java 10+）

```java
var scores = new int[]{90, 85, 88};
var words = new String[]{"hello", "world"};
```

> `var` 只能用于局部变量；右侧必须能推断出具体数组类型。

---

## 3. 访问、遍历与常见异常

### 3.1 下标访问

```java
String[] c = {"1", "2", "3", "4", "5"};
System.out.println(c[3]); // "4"
c[3] = "updated";
```

下标合法范围：`0` ～ `length - 1`。越界会抛出 **`ArrayIndexOutOfBoundsException`**（非受检异常）。

### 3.2 遍历方式

**增强 for（for-each，Java 5+，只读遍历首选）**

```java
int[] a = {1, 2, 3, 4, 5};
for (int value : a) {
    System.out.println(value);
}

double[] b = {1.1, 2.2, 3.3};
for (double value : b) {
    System.out.println(value);
}
```

**经典 for（需要下标或修改元素时用）**

```java
for (int i = 0; i < a.length; i++) {
    a[i] = a[i] * 2;
}
```

**Stream（Java 8+，函数式处理）**

```java
Arrays.stream(a)
        .filter(n -> n % 2 == 0)
        .forEach(System.out::println);
```

**`Arrays.setAll` / `Arrays.parallelSetAll`（Java 8+，按索引批量赋值）**

```java
int[] squares = new int[5];
Arrays.setAll(squares, i -> (i + 1) * (i + 1));
// [1, 4, 9, 16, 25]
```

---

## 4. 多维数组

Java 中“多维数组”本质是**数组的数组**（锯齿数组也合法）。

```java
int[][] matrix = {
        {1, 2, 3},
        {4, 5, 6}
};

int[][] grid = new int[3][4]; // 3 行 4 列

for (int i = 0; i < matrix.length; i++) {
    for (int j = 0; j < matrix[i].length; j++) {
        System.out.printf("%d ", matrix[i][j]);
    }
    System.out.println();
}
```

> 每一行长度可以不同：`new int[3][]` 后再分别 `new int[2]`、`new int[5]` 等。

---

## 5. 数组与内存模型

```java
int[] x = {1, 2, 3};
int[] y = x;       // y 与 x 指向同一数组对象
y[0] = 100;
System.out.println(x[0]); // 100
```

- 数组变量存的是**堆上数组对象的引用**。
- 赋值、传参都是**引用传递**（传递的是引用的副本）。
- `==` 比较的是**引用地址**，不是元素内容；内容比较用 `Arrays.equals`（一维）或 `Arrays.deepEquals`（多维/嵌套）。

```java
int[] a = {1, 2, 3};
int[] b = {1, 2, 3};
System.out.println(a == b);              // false
System.out.println(Arrays.equals(a, b)); // true
```

---

## 6. `java.util.Arrays` 工具类（重点）

`Arrays` 提供了排序、查找、复制、填充、比较等常用操作，生产代码中应优先使用，而不是手写重复逻辑。

### 6.1 打印与字符串化

```java
int[] data = {3, 1, 4, 1, 5};
System.out.println(Arrays.toString(data)); // [3, 1, 4, 1, 5]
```

### 6.2 排序与二分查找

```java
int[] nums = {5, 2, 8, 1};
Arrays.sort(nums);                    // [1, 2, 5, 8]
int idx = Arrays.binarySearch(nums, 5); // 2（数组必须先有序）
```

- 对象数组排序可传入 `Comparator`：`Arrays.sort(people, Comparator.comparing(Person::name))`。
- Java 8+ 大数据量可考虑 `Arrays.parallelSort`。

### 6.3 复制

```java
int[] original = {1, 2, 3};
int[] copy = Arrays.copyOf(original, original.length);       // 浅拷贝
int[] extended = Arrays.copyOf(original, 10);              // 不足部分填默认值
int[] slice = Arrays.copyOfRange(original, 1, 3);            // [2, 3]
```

- `clone()` 也可浅拷贝一维数组：`original.clone()`。
- 引用类型数组拷贝后，**元素对象本身仍是同一份**（浅拷贝）。

### 6.4 填充与比较

```java
int[] arr = new int[5];
Arrays.fill(arr, -1); // [-1, -1, -1, -1, -1]

int[] a = {1, 2, 3};
int[] b = {1, 2, 3};
System.out.println(Arrays.equals(a, b)); // true
```

### 6.5 转为 List 或 Stream

```java
String[] names = {"Tom", "Jerry"};

// 固定长度 List 视图（不能 add/remove，但可以 set）
List<String> view = Arrays.asList(names);

// 不可变 List（Java 9+，推荐用于只读场景）
List<String> immutable = List.of("Tom", "Jerry");

// Stream 管道
var evens = Arrays.stream(new int[]{1, 2, 3, 4})
        .filter(n -> n % 2 == 0)
        .toArray(); // int[]
```

> **注意**：`Arrays.asList(int[])` 会把整个 `int[]` 当成**一个元素**；基本类型数组需先装箱或使用 `IntStream`。

```java
// 错误示范
List list = Arrays.asList(new int[]{1, 2, 3}); // List 里只有 1 个元素（整个数组）

// 正确做法
int[] nums = {1, 2, 3};
List<Integer> boxed = Arrays.stream(nums).boxed().toList(); // Java 16+
```

---

## 7. 可变参数（Varargs）

方法可声明可变参数，调用方传入 0 个或多个同类型实参；在方法体内当作数组使用。

```java
public static int sum(int... values) {
    return Arrays.stream(values).sum();
}

sum();           // 0
sum(1, 2, 3);    // 6
sum(new int[]{1, 2}); // 也可显式传数组
```

规则：

- 一个方法**最多一个**可变参数，且应放在参数列表**最后**。
- 重载时，更具体的固定参数重载优先于 varargs。
- `main(String[] args)` 与 `main(String... args)` 等价。

---

## 8. 数组 vs 集合：如何选型

> 完整的 **数组 / `List` / `ArrayList`** 对比见下文 [第 17–20 节](#17-三者关系一览)。

| 场景 | 更推荐 |
|------|--------|
| 长度固定、性能敏感、基本类型大量存储 | 数组（如 `int[]`） |
| 需要动态增删、丰富 API | `List`（如 `ArrayList`） |
| 只读、不可变数据 | `List.of(...)` / `Set.of(...)`（Java 9+） |
| 作为方法间传递的只读序列 | 优先 `List<T>` 或 `SequencedCollection`（Java 21+） |

现代实践：

- **对外 API** 尽量返回 `List<T>` 而非数组，避免调用方误改内部状态。
- **内部实现** 若长度固定，用数组往往更省内存（尤其 `int[]` 相比 `List<Integer>` 无装箱开销）。
- 需要不可变时，不要依赖“不暴露数组引用”的默契，应显式返回 `List.copyOf(arr)` 或 `Arrays.copyOf`。

---

## 9. 泛型与数组的限制

Java 不能创建泛型数组：`new List<String>[10]` 编译不通过（类型擦除与协变冲突）。

常见替代：

```java
// 推荐：用 List
List<String> list = new ArrayList<>();

// 需要数组形态时，用 Object[] 并配合 @SuppressWarnings，或工厂方法
@SuppressWarnings("unchecked")
T[] array = (T[]) new Object[capacity];
```

---

## 10. 与本项目示例对应

`LearnArray.java` 演示了三种基本类型/引用类型数组的声明、for-each 遍历与下标访问：

```java
int[] a = {1, 2, 3, 4, 5};
for (int j : a) {
    System.out.println(j);
}

double[] b = {1.1, 2.2, 3.3, 4.4, 5.5};
for (double j : b) {
    System.out.println(j);
}

String[] c = {"1", "2", "3", "4", "5"};
for (String j : c) {
    System.out.println(j);
}
System.out.println(c[3]); // "4"
```

`HelloWorld.java` 中 `main` 的 `String[] args` 即命令行参数数组；打印时可使用 `Arrays.toString(args)`。

---

## 11. 版本演进中的数组相关能力

| 版本 | 与数组相关的能力 |
|------|-----------------|
| Java 5 | 增强 for-each |
| Java 6 | `Arrays.copyOf`、`Arrays.copyOfRange` |
| Java 8 | `Arrays.stream`、`Arrays.parallelSort`、`Arrays.setAll` |
| Java 9 | `List.of` / `Set.of` 作为只读集合替代方案 |
| Java 10 | 局部变量 `var` |
| Java 16 | `Stream.toList()` 返回不可变 List |
| Java 21 | `SequencedCollection`（有序集合统一抽象；与数组转 List 的互操作更规范） |

---

## 12. 最佳实践清单

1. **声明格式**：使用 `int[] arr`，不用 `int arr[]`。
2. **遍历**：只读用 for-each；需下标用经典 for；聚合/过滤用 Stream。
3. **比较内容**：用 `Arrays.equals` / `Arrays.deepEquals`，不要用 `==`。
4. **复制**：用 `Arrays.copyOf` 或 `clone()`，避免手动循环（除非有特殊逻辑）。
5. **输出调试**：用 `Arrays.toString`，不要直接打印数组引用（会得到类似 `[I@hashcode`）。
6. **基本类型数组 → List**：用 `IntStream`、`Arrays.stream` + `boxed()`，不要对基本类型数组直接用 `Arrays.asList`。
7. **公共接口**：优先返回 `List<T>`；若返回数组，文档中说明是否允许修改，必要时返回副本。
8. **长度固定且仅内部使用**：数组仍然合适；需要动态结构时改用 `ArrayList` 等。
9. **不可变数据**：优先 `List.of(...)`，而非创建数组后再 `Arrays.asList` 试图“冻结”。
10. **边界检查**：对外部输入的下标做校验，避免 `ArrayIndexOutOfBoundsException` 直接暴露给用户。

---

## 13. 常见陷阱

### 13.1 越界与空引用

```java
int[] arr = new int[3];
// arr[3] = 1;        // ArrayIndexOutOfBoundsException
// int x = arr[0].length; // 编译错误：int 不是对象
```

### 13.2 `Arrays.asList` 与原始类型

见第 6.5 节：基本类型数组会被当作**单个对象元素**。

### 13.3 浅拷贝导致“共享元素”

```java
String[] a = {"x", "y"};
String[] b = Arrays.copyOf(a, a.length);
b[0] = "z";
System.out.println(a[0]); // "x"（String 不可变，看起来互不影响）

// 引用类型可变对象则不同
class Mutable { int v; }
Mutable[] m1 = {new Mutable()};
Mutable[] m2 = m1.clone();
m2[0].v = 99;
System.out.println(m1[0].v); // 99
```

### 13.4 数组长度不可变

```java
int[] arr = {1, 2, 3};
// 无法 arr.add(4); —— 需要新数组或改用 List
int[] bigger = Arrays.copyOf(arr, arr.length + 1);
bigger[arr.length] = 4;
```

---

# 第二部分：`List` 接口

## 15. `List` 是什么

`List` 是 `java.util` 包中的**泛型接口**，表示**有序、可重复**的元素序列。它是 Java 集合框架（Collections Framework）中最常用的接口之一。

```java
public interface List<E> extends SequencedCollection<E> { ... }  // Java 21+
// Java 20 及以前：extends Collection<E>
```

核心特征：

| 特性 | 说明 |
|------|------|
| 有序 | 元素有明确的先后顺序（按下标 `0` 起） |
| 可重复 | 允许相同元素出现多次 |
| 有下标 | 通过 `get(int index)` / `set(int index, E e)` 随机访问 |
| 长度可变 | 实现类通常支持动态增删（与数组的固定长度相对） |
| 泛型 | 编译期类型安全，如 `List<String>` |

### 15.1 类型层次

```
Iterable<E>
    └── Collection<E>
            └── List<E>          ← 接口，不能 new
                    ├── ArrayList<E>   ← 最常用，基于动态数组
                    ├── LinkedList<E>  ← 双向链表，首尾插入快
                    ├── Vector<E>      ← 线程安全，已较少使用
                    └── Stack<E>       ← 继承 Vector，不推荐
```

**编程习惯**：变量声明用接口类型 `List<T>`，右侧 `new` 具体实现（通常是 `ArrayList`）。

```java
List<String> names = new ArrayList<>();  // 推荐
// ArrayList<String> names = new ArrayList<>();  // 仅当需要 ArrayList 特有方法时
```

### 15.2 常用方法概览

| 分类 | 方法 | 说明 |
|------|------|------|
| 增 | `add(E e)` / `add(int index, E e)` | 末尾或指定位置插入 |
| 删 | `remove(int index)` / `remove(Object o)` | 按下标或按对象删除 |
| 查 | `get(int index)` / `contains(Object o)` / `indexOf(Object o)` | 随机访问与查找 |
| 改 | `set(int index, E e)` | 替换指定位置元素 |
| 规模 | `size()` / `isEmpty()` / `clear()` | 元素个数与清空 |
| 批量 | `addAll(Collection<? extends E> c)` | 追加另一集合 |
| 视图 | `subList(int from, int to)` | 原列表的**视图**，非独立副本 |
| 迭代 | `iterator()` / `listIterator()` | 遍历；`ListIterator` 支持双向 |
| 数组互转 | `toArray()` / `toArray(T[] a)` | 转为数组 |

越界访问抛出 **`IndexOutOfBoundsException`**（与数组的 `ArrayIndexOutOfBoundsException` 同属非受检异常）。

### 15.3 声明与初始化

```java
// 空列表，后续 add（最常用）
List<String> list = new ArrayList<>();

// 带初始容量（已知大概大小时，减少扩容次数）
List<String> list2 = new ArrayList<>(100);

// 从已有集合构造
List<String> list3 = new ArrayList<>(List.of("a", "b"));

// 不可变 List（Java 9+，不能 add/remove/set）
List<String> frozen = List.of("Tom", "Jerry");
// frozen.add("Spike");  // UnsupportedOperationException

// 局部变量推断（Java 10+）
var nums = new ArrayList<Integer>();
```

### 15.4 遍历方式

```java
List<Integer> data = List.of(1, 2, 3, 4, 5);

// for-each（首选）
for (int n : data) {
    System.out.println(n);
}

// 经典 for（需要下标或边遍历边修改结构时慎用）
for (int i = 0; i < data.size(); i++) {
    System.out.println(data.get(i));
}

// Iterator（遍历中安全删除）
Iterator<Integer> it = data.iterator();
while (it.hasNext()) {
    int n = it.next();
    if (n % 2 == 0) {
        it.remove();
    }
}

// Stream（Java 8+）
data.stream()
        .filter(n -> n > 2)
        .forEach(System.out::println);
```

> **注意**：`List.of` 返回的是**不可变**列表；需要可变的遍历示例应使用 `new ArrayList<>(List.of(...))`。

### 15.5 `List` 作为对外 API 类型

方法参数与返回值优先使用 `List<T>` 而非 `ArrayList<T>` 或 `T[]`：

```java
// 好：调用方可以传入 ArrayList、LinkedList 或不可变 List 的副本
public void process(List<String> items) { ... }

// 好：返回接口，隐藏内部实现
public List<String> loadNames() {
    return List.copyOf(internalList);  // 不可变副本，防止外部修改
}
```

这样降低耦合，也便于日后把 `ArrayList` 换成其他 `List` 实现而不破坏调用方。

---

# 第三部分：`ArrayList` 实现

## 16. `ArrayList` 是什么

`ArrayList<E>` 是 `List` 接口的**默认实现**，内部用**可扩容的对象数组**（`Object[] elementData`）存储元素，在需要动态增删时替代原始数组。

```java
public class ArrayList<E> implements List<E>, RandomAccess, Cloneable, Serializable { ... }
```

### 16.1 内部结构（概念模型）

```
ArrayList
├── size          当前元素个数
├── elementData   Object[]  实际存储（容量 capacity ≥ size）
└── 扩容策略      容量不足时，通常扩容为原来的 1.5 倍（JDK 实现细节，以源码为准）
```

- **容量（capacity）**：底层数组长度，对外不可直接查询（无公开 API）。
- **大小（size）**：`size()` 返回的逻辑元素个数。
- 添加元素时若 `size == capacity`，触发扩容并复制到新数组。

### 16.2 创建方式

```java
ArrayList<String> a = new ArrayList<>();              // 默认初始容量 10
ArrayList<String> b = new ArrayList<>(50);          // 指定初始容量
ArrayList<String> c = new ArrayList<>(List.of("x")); // 从集合拷贝元素

// 钻石操作符（Java 7+）：右侧可省略泛型
List<Integer> d = new ArrayList<>();
```

### 16.3 常用操作示例

```java
List<String> fruits = new ArrayList<>();
fruits.add("apple");
fruits.add("banana");
fruits.add(1, "orange");           // [apple, orange, banana]

System.out.println(fruits.get(0)); // apple
fruits.set(2, "grape");            // 替换 banana

fruits.remove("orange");           // 按值删除
fruits.remove(0);                  // 按下标删除

System.out.println(fruits.size()); // 1
System.out.println(fruits.contains("grape")); // true
```

### 16.4 `ArrayList` 特有或常用的扩展能力

| 方法 | 作用 |
|------|------|
| `ensureCapacity(int minCapacity)` | 手动预扩容，减少多次扩容带来的复制开销 |
| `trimToSize()` | 将底层数组收缩到与 `size` 一致，释放多余空间 |
| `clone()` | 浅拷贝列表结构（元素引用仍共享） |

```java
ArrayList<Integer> list = new ArrayList<>();
list.ensureCapacity(1000);
// ... 大量 add 后只剩少量元素
list.trimToSize();
```

### 16.5 性能特征（与算法复杂度）

| 操作 | `ArrayList` | 说明 |
|------|-------------|------|
| `get(i)` / `set(i, e)` | O(1) | 随机访问，与数组相当 |
| `add(e)` 末尾 | 均摊 O(1) | 偶尔触发扩容复制 |
| `add(i, e)` 中间插入 | O(n) | 需后移元素 |
| `remove(i)` 中间删除 | O(n) | 需前移元素 |
| `contains(o)` | O(n) | 线性扫描 |
| 内存 | 引用类型无装箱；`ArrayList<Integer>` 有装箱开销 | 基本类型大量存储仍倾向 `int[]` |

`RandomAccess` 标记接口表示支持高效随机访问；`LinkedList` 未实现该接口，按下标 `get(i)` 需从头/尾遍历，为 O(n)。

### 16.6 线程安全

`ArrayList` **非线程安全**。多线程并发修改需：

- 外部同步（`synchronized`）；
- 或使用 `Collections.synchronizedList(new ArrayList<>())`；
- 或使用 `CopyOnWriteArrayList`（读多写少场景）。

日常单线程业务代码直接用 `ArrayList` 即可。

### 16.7 与数组的互转

**数组 → `ArrayList`**

```java
String[] arr = {"a", "b", "c"};
List<String> list = new ArrayList<>(Arrays.asList(arr)); // 可变副本

// 基本类型需装箱
int[] nums = {1, 2, 3};
List<Integer> boxed = Arrays.stream(nums).boxed().toList();           // 不可变
List<Integer> mutable = new ArrayList<>(Arrays.stream(nums).boxed().toList());
```

**`ArrayList` → 数组**

```java
List<String> list = new ArrayList<>(List.of("x", "y"));
String[] arr1 = list.toArray(String[]::new);  // Java 11+，推荐
String[] arr2 = list.toArray(new String[0]); // 经典写法
```

---

# 第四部分：数组、`List`、`ArrayList` 对比

## 17. 三者关系一览

```
                    ┌─────────────────────────────────────┐
                    │  语法层面：三种不同的“列表”形态        │
                    └─────────────────────────────────────┘
         数组 int[]          接口 List<T>           类 ArrayList<T>
              │                    │                        │
              │                    │ implements             │
              │                    └───────────┬────────────┘
              │                                │
         固定长度、可基本类型          契约/抽象 API              List 的动态数组实现
```

- **数组**：语言内置类型，不是 `List` 的实现。
- **`List`**：接口，定义“有序可变序列”的行为，不能实例化。
- **`ArrayList`**：类，是 `List` 最常用的实现，行为上最接近“可扩容数组”。

## 18. 核心差异对比表

| 维度 | 数组 `T[]` | `List<T>`（接口） | `ArrayList<T>`（实现） |
|------|------------|-------------------|------------------------|
| 本质 | 语言内置引用类型 | 接口/抽象类型 | 具体类 |
| 实例化 | `new int[5]` / `{1,2,3}` | 不能 `new List<>()` | `new ArrayList<>()` |
| 长度 | **固定**，`length` 字段 | 由实现决定，通常可变 | **可变**，`size()` 方法 |
| 基本类型 | 支持 `int[]`、`double[]` 等 | 仅支持对象，如 `List<Integer>` | 同左，有**装箱**开销 |
| 随机访问 | `arr[i]`，O(1) | `list.get(i)`，O(1)（`ArrayList`） | O(1) |
| 末尾添加 | 不支持，需新建数组 | `add(e)` | 均摊 O(1) |
| 中间插入/删除 | 需手动搬移元素 | `add(i,e)` / `remove(i)` | O(n) |
| 类型安全 | 编译期（含泛型数组限制） | 泛型 `List<String>` | 泛型 |
| 越界异常 | `ArrayIndexOutOfBoundsException` | `IndexOutOfBoundsException` | 同左 |
| 工具支持 | `java.util.Arrays` | `Collections`、Stream | 继承 `List` 全部 API |
| 作为 API 类型 | 较少（易暴露可变数组） | **推荐** | 不推荐（绑定实现） |
| 空元素 | 引用数组默认 `null` | 允许 `null`（除非不可变工厂禁止） | 允许 `null` |
| 线程安全 | 否 | 取决于实现 | 否 |
| 内存 | 基本类型数组最省 | — | 对象引用数组 + 可能装箱 |

## 19. 典型代码对比

### 19.1 创建与添加

```java
// 数组：长度固定
int[] arr = new int[3];
arr[0] = 1;
arr[1] = 2;
arr[2] = 3;
// arr[3] = 4;  // 编译可通过，运行越界

// List / ArrayList：动态增长
List<Integer> list = new ArrayList<>();
list.add(1);
list.add(2);
list.add(3);
list.add(4);  // 合法
```

### 19.2 长度与遍历

```java
int[] a = {1, 2, 3};
System.out.println(a.length);     // 字段

List<Integer> b = new ArrayList<>(List.of(1, 2, 3));
System.out.println(b.size());     // 方法

for (int x : a) { /* ... */ }     // 数组 for-each
for (int x : b) { /* ... */ }     // List for-each（同样语法）
```

### 19.3 变量类型声明

```java
// 对外：面向接口
void handle(List<String> items) { ... }

// 对内：需要 ArrayList 特有方法时
void optimize(ArrayList<String> items) {
    items.ensureCapacity(10000);
    items.trimToSize();
}
```

## 20. 选型决策

| 场景 | 推荐选择 | 理由 |
|------|----------|------|
| 长度编译期已知、大量 `int`/`double` | `int[]` 等 | 无装箱，内存紧凑，访问最快 |
| 业务层动态增删、常规 CRUD | `List<T>` 声明 + `ArrayList` 实现 | API 丰富，代码简洁 |
| 方法参数/返回值 | `List<T>` | 解耦实现，便于测试与替换 |
| 频繁在**中间**插入删除 | `LinkedList`（而非 `ArrayList`） | 链表首尾 O(1)，中间仍 O(n)；中间大量插入需实测 |
| 只读配置、常量序列 | `List.of(...)` | 不可变、线程安全、简洁 |
| 需要 `null` 元素 | 可变 `ArrayList` | `List.of` 不允许 `null` |
| 多维数值矩阵、图像像素 | `int[][]` 等 | 集合嵌套开销大 |
| 与旧 API 要求 `T[]` | 数组或 `list.toArray(T[]::new)` | 互转时注意浅拷贝与长度 |

**简单口诀**：

- **里面**要极致性能、基本类型、定长 → **数组**；
- **外面**要抽象、可替换、好测试 → **`List`**；
- **默认实现**要动态数组 → **`ArrayList`**。

## 21. `List` / `ArrayList` 常见陷阱

### 21.1 `Arrays.asList` 固定长度

```java
List<String> view = Arrays.asList("a", "b");
// view.add("c");     // UnsupportedOperationException
view.set(0, "A");     // 可以 set
```

需要可变列表时：`new ArrayList<>(Arrays.asList(...))`。

### 21.2 `subList` 是视图

```java
List<Integer> all = new ArrayList<>(List.of(1, 2, 3, 4, 5));
List<Integer> part = all.subList(1, 4); // [2, 3, 4]
part.clear();  // 原列表 all 也被修改！
```

需要独立副本：`new ArrayList<>(all.subList(1, 4))`。

### 21.3 遍历时直接 `remove`

```java
List<String> list = new ArrayList<>(List.of("a", "b", "c"));
// for (String s : list) {
//     if (s.equals("b")) list.remove(s);  // ConcurrentModificationException
// }
```

应使用 `Iterator.remove()` 或 `removeIf`。

### 21.4 `List.of` 不可变且禁止 `null`

```java
// List.of(null);           // NullPointerException
// List.of("a").add("b");   // UnsupportedOperationException
```

### 21.5 泛型与基本类型

```java
// List<int> nums;  // 编译错误
List<Integer> nums = new ArrayList<>();
nums.add(1);  // 自动装箱；大量数值时考虑 int[] 或第三方原始类型集合
```

---

## 22. 速记

**数组**

- 数组 = **固定长度 + 同类型 + 堆上对象 + 下标从 0 开始**。
- `length` 是字段；越界抛 `ArrayIndexOutOfBoundsException`。
- 日常工具首选 **`Arrays`**；内容比较用 **`equals`**，不要用 **`==`**。

**`List`**

- `List` = **有序、可重复、可变长（由实现保证）的泛型接口**。
- 不能 `new List<>()`；对外 API 用 **`List<T>`** 声明。
- 越界抛 **`IndexOutOfBoundsException`**；空列表用 `Collections.emptyList()` 或 `List.of()`。

**`ArrayList`**

- `ArrayList` = **`List` 的默认动态数组实现**，`get`/`set` 为 O(1)，中间插删为 O(n)。
- 写法：**`List<T> x = new ArrayList<>()`**；已知规模时用带容量构造器。
- 非线程安全；与数组互转注意 **`Arrays.asList` 陷阱** 与基本类型**装箱**。

**三者关系**

- 需要**定长 + 基本类型 + 性能** → **数组**；
- 需要**动态集合 + 标准 API** → **`List` + `ArrayList`**；
- 需要**只读** → **`List.of` / `List.copyOf`**。
- 现代 Java：**for-each / Stream / `List.of` / `var`** 贯穿三者，而不是只会 `new int[n]` 或只会 `new ArrayList<>()`。
