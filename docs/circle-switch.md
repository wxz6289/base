# Java 条件语句与循环语句核心要点

本文聚焦 Java 中的**分支（条件）**、**循环**与**跳转**语句，涵盖带标签的循环、`break`、`continue`、`return`、`switch` 等核心语法与常见用法。

---

## 1. 条件语句（分支）

### 1.1 `if / else if / else`

根据布尔表达式选择执行路径，条件必须是 `boolean` 类型（Java 不允许用整数等非布尔值隐式判断）。

```java
if (score >= 90) {
    System.out.println("A");
} else if (score >= 60) {
    System.out.println("B");
} else {
    System.out.println("C");
}
```

要点：

- 条件表达式结果必须是 `boolean`。
- `else if` 可串联多个分支；`else` 可选，作为兜底。
- 单条语句可省略花括号，但**推荐始终使用 `{}`**，避免维护时引入逻辑错误。

### 1.2 三元运算符 `? :`

简洁的二选一表达式，**有返回值**，可用于赋值：

```java
String result = (score >= 60) ? "pass" : "fail";
```

- 本质是表达式，不是语句；两个分支类型需兼容或可自动转换。
- 嵌套过多时可读性下降，复杂逻辑仍用 `if-else`。

---

## 2. 循环语句

### 2.1 `for` 计数循环

```java
for (int i = 0; i < 10; i++) {
    System.out.println(i);
}
```

结构：`初始化` → `条件判断` → `循环体` → `更新`，适合已知次数或索引驱动的遍历。

### 2.2 增强 `for`（for-each）

遍历数组或实现了 `Iterable` 的集合，无需手动维护索引：

```java
float[] f = new float[10];
for (float x : f) {
    System.out.println(x);
}

for (char c : "Hello".toCharArray()) {
    System.out.print(c);
}
```

要点：

- 循环变量是**只读副本**（对基本类型）或**引用副本**（对对象：不能改引用指向，但可改对象内部状态，若对象可变）。
- 不能在 for-each 中直接修改正在遍历的集合结构（如 `List` 增删），否则可能抛出 `ConcurrentModificationException`。
- 需要索引或反向遍历时，用传统 `for` 或 `Iterator`。

### 2.3 `while`

先判断条件，再执行循环体；条件为 `false` 时一次都不执行：

```java
int i = 0;
while (i < 10) {
    System.out.println(i++);
}
```

`while (true)` 常配合 `break` 实现“中途退出”的循环（见下文示例）。

### 2.4 `do-while`

先执行一次循环体，再判断条件，**至少执行一次**：

```java
int n;
do {
    n = readInput();
} while (n < 0);
```

适用场景：必须先执行一次再决定是否继续（如菜单、输入校验）。

### 2.5 循环对比速查

| 类型       | 判断时机     | 最少执行次数 | 典型场景           |
|------------|--------------|--------------|--------------------|
| `for`      | 每次迭代前   | 0            | 固定次数、索引遍历 |
| `for-each` | 每次迭代前   | 0            | 数组/集合元素遍历  |
| `while`    | 每次迭代前   | 0            | 条件驱动、未知次数 |
| `do-while` | 每次迭代后   | 1            | 至少执行一次       |

---

## 3. 跳转语句：`break`、`continue`、`return`

### 3.1 `break`

**立即终止**当前所在的 `switch` 或**最内层**循环，跳出该结构。

```java
// 在 for 中：遇到 74 结束整个循环
for (int i = 0; i < 100; i++) {
    if (i == 74) break;
    System.out.println(i);
}

// 在 while(true) 中：满足条件退出
while (true) {
    i++;
    if (i * 27 == 1269) break;
    // ...
}
```

在 `switch` 中：`break` 防止**贯穿（fall-through）**到下一个 `case`（见第 5 节）。

### 3.2 `continue`

**跳过本次迭代**剩余语句，进入下一次循环条件判断（`for` 则执行更新表达式后再判断）。

```java
for (int i = 0; i < 100; i++) {
    if (i % 9 != 0) continue;  // 非 9 的倍数则跳过打印
    System.out.println(i);
}
```

- 只影响**当前层**循环，不会结束整个循环（除非配合标签，见 3.4）。
- 在 `while`/`do-while` 中若 `continue` 跳过了对循环变量的更新，可能导致**死循环**，需格外注意。

### 3.3 `return`

**结束当前方法**的执行；若方法有返回值，则 `return` 后跟表达式。

```java
public int max(int a, int b) {
    if (a >= b) {
        return a;
    }
    return b;
}

public void log(String msg) {
    if (msg == null) return;  // 提前退出 void 方法
    System.out.println(msg);
}
```

要点：

- `return` 会**直接离开方法**，内层循环、`try-finally` 等都会随之结束（`finally` 仍会执行）。
- 与 `break` 不同：`break` 只跳出循环/`switch`，不结束方法。
- 构造方法中 `return` 只能写空形式 `return;`，不能返回值。

### 3.4 带标签的 `break` 与 `continue`

Java 允许给循环（或 `switch`）加**标签**，配合 `break label` / `continue label` 控制**外层**结构。

```java
outer:
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (i == 1 && j == 1) {
            break outer;    // 跳出外层 outer 循环
        }
        System.out.println(i + "," + j);
    }
}

search:
for (int i = 0; i < matrix.length; i++) {
    for (int j = 0; j < matrix[i].length; j++) {
        if (matrix[i][j] == target) {
            System.out.println(i + "," + j);
            break search;   // 找到后结束整个搜索
        }
    }
}
```

```java
// continue 带标签：跳过外层循环的本次剩余部分，进入外层下一次迭代
outer:
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (j == 1) continue outer;
        System.out.println(i + "," + j);
    }
}
```

要点：

- 标签名是标识符，写在语句前，以冒号结尾，如 `outer:`。
- `break label`：终止**标签所标识**的那层循环或 `switch`。
- `continue label`：终止**标签所标识**循环的**当前一次**迭代，进入该循环的下一次迭代（内层循环也会被一并结束当前轮次）。
- 标签不能跳到 arbitrary 位置（不是 `goto`）；只能用于已声明的、包含当前语句的循环/`switch`。
- 多层嵌套时优先考虑**提取方法**或**布尔标志**，标签循环可读性较差，仅在搜索、状态机等场景偶尔使用。

---

## 4. `switch` 分支

### 4.1 经典 `switch` 语句

根据表达式的值匹配 `case` 常量（Java 12 前主要是整型、枚举、`String` 等；现代 Java 支持更多模式，见 4.3）。

```java
switch (c) {
    case 'a':
    case 'e':
    case 'i':
    case 'o':
    case 'u':
        System.out.println("vowel: " + c);
        break;
    case 'y':
    case 'w':
        System.out.println("Sometimes a vowel: " + c);
        break;
    default:
        System.out.println("consonant: " + c);
}
```

### 4.2 贯穿（fall-through）与 `break`

- 某个 `case` 匹配后，若**没有** `break`（或 `return`、`throw` 等），会继续执行**下一个** `case` 的语句，称为**贯穿**。
- 多个 `case` 共用一段逻辑时，可故意不写 `break` 让多个 `case` 标签“落”到同一代码块（如上元音示例）。
- 每个独立分支末尾通常应 `break`，否则容易误执行后续 `case`。
- `default` 可省略；无匹配且无 `default` 时，整个 `switch` 不执行任何分支。

### 4.3 现代 `switch` 表达式（Java 14+ 正式）

箭头语法 `->` **不会贯穿**，且可作为**表达式**产生值：

```java
String level = switch (score / 10) {
    case 10, 9 -> "A";      // 多 case 标签
    case 8, 7 -> "B";
    case 6 -> "C";
    default -> "D";
};
```

块形式 `yield` 返回值：

```java
int days = switch (month) {
    case 1, 3, 5, 7, 8, 10, 12 -> 31;
    case 4, 6, 9, 11 -> 30;
    case 2 -> {
        int y = year;
        yield (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0) ? 29 : 28;
    }
    default -> throw new IllegalArgumentException("invalid month");
};
```

要点：

- `switch` 表达式必须**覆盖所有可能**或提供 `default`，且每条分支都要么有值（`->` / `yield`），要么抛出异常，保证赋值完整。
- 推荐在新代码中用 `switch` 表达式替代冗长 `if-else` 链，语义更清晰且无 fall-through 隐患。

### 4.4 `switch` 与 `break` / `return`

- 经典 `switch` 内：`break` 只退出 `switch`，不退出外层循环。
- 若要在 `switch` 内同时退出循环，需用**带标签的 `break`**：

```java
loop:
for (int i = 0; i < n; i++) {
    switch (value) {
        case DONE -> break loop;
        default -> { /* ... */ }
    }
}
```

- 在 `case` 分支中 `return` 会直接结束**整个方法**，效果强于 `break`。

### 4.5 `switch` 支持的类型（简要）

- 基本类型：`byte`、`short`、`char`、`int` 及其包装类（以及可常量折叠的表达式）。
- `enum`、`String`。
- Java 17+：`switch` 模式匹配（如 `case Integer i`、`case String s` 等，需配合 `instanceof` 模式或 sealed 类型等，属进阶用法）。

---

## 5. 综合示例（与本仓库代码对应）

### 5.1 `switch` + `for`（`control/Switch.java`）

随机生成字符，用 `switch` 判断元音/辅音；元音多个 `case` 共用逻辑，分支末尾 `break` 防止贯穿到 `default`。

### 5.2 `for-each` + `break` / `continue`（`control/ForIn.java`）

```java
// while(true) + break：条件满足时退出无限循环
while (true) {
    i++;
    if (i * 27 == 1269) break;
    if (i % 10 != 0) continue;
    System.out.println(i);
}

// for-each + break/continue：74 终止循环；非 9 的倍数跳过
for (int i : range(100)) {
    if (i == 74) break;
    if (i % 9 != 0) continue;
    System.out.println(i);
}
```

---

## 6. 常见陷阱与最佳实践

1. **`switch` 忘记 `break`**：经典写法中最常见的逻辑错误；优先用箭头 `switch` 表达式。
2. **`continue` 导致死循环**：在 `while` 中若 `continue` 位于更新逻辑之前，可能永远不满足退出条件。
3. **for-each 修改集合**：遍历中增删元素用 `Iterator.remove()` 或收集后再改，不要直接改原集合。
4. **标签滥用**：多层 `break label` 降低可读性；可重构为方法返回或提取循环体方法。
5. **`return` 与 `finally`**：`try` 中 `return` 仍会执行 `finally`，且 `finally` 中的 `return` 会覆盖 `try` 的返回值（应避免在 `finally` 中 `return`）。
6. **条件风格**：复杂条件提取为布尔变量或方法，如 `if (isValid(user))` 优于多层嵌套 `if`。
7. **现代 Java**：分支优先 `switch` 表达式；循环集合优先 for-each；需要索引再用传统 `for`。

---

## 7. 速记对照

| 关键字 / 语法 | 作用范围           | 效果                         |
|---------------|--------------------|------------------------------|
| `if / else`   | 分支               | 按条件执行不同代码块         |
| `for`         | 循环               | 计数或索引遍历               |
| `for-each`    | 循环               | 遍历数组/Iterable            |
| `while`       | 循环               | 先判条件再执行               |
| `do-while`    | 循环               | 先执行再判条件，至少一次     |
| `break`       | 最内层循环/switch  | 结束该结构                   |
| `break label` | 标签标识的循环等   | 结束外层指定结构             |
| `continue`    | 最内层循环         | 跳过本次剩余，进入下次迭代   |
| `continue label` | 标签标识的循环  | 结束外层当前迭代，外层继续   |
| `return`      | 方法               | 结束方法并可选返回值         |
| `switch`      | 多分支             | 按值匹配 case；表达式可返回值 |
