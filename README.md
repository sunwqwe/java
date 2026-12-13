# Java 学习笔记

记录 Java 基础语法、面向对象编程的学习过程，以及每个阶段的代码练习。

> 本仓库以个人学习和动手实践为主。笔记会随着学习持续更新。

## 学习环境

- 操作系统：Windows
- IDE：IntelliJ IDEA 2026.2
- JDK：Oracle OpenJDK 17
- 语言：Java

## 学习进度

| 模块 | 学习内容 | 当前进度 |
|---|---|---|
| Java 基础 | 程序入口、输出、变量、数据类型、运算符 | 已练习 |
| 流程控制 | `if-else`、`switch` | 已练习 |
| 循环 | `for`、`while`、`do-while` | 已练习 |
| 数组 | 一维数组、二维数组、遍历、求和、最大值 | 已练习 |
| 方法 | 方法定义、参数、返回值、方法重载 | 已练习 |
| 面向对象基础 | 类、对象、成员变量、成员方法、构造方法、`this` | 已练习 |
| 封装 | `private`、getter、setter、简单数据校验 | 已练习 |
| 类级别成员 | `static` 静态变量、静态方法 | 已练习 |
| 常量与限制 | `final` 修饰变量、方法和类的基本规则 | 已练习基础用法 |
| 继承 | `extends`、父类与子类、继承方法 | 已练习基础用法 |
| `super` | 父类构造方法、父类成员访问 | 学习中，练习待完成 |
| 多态、抽象类、接口 | 尚未开始系统练习 | 待学习 |

---

## 1. Java 程序结构与输出

第一个 Java 程序：

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Java!");
        System.out.println("开始学习 Java");
    }
}
```

- `class`：定义类。
- `main`：Java 程序的入口方法。
- `System.out.println()`：输出内容并换行。

## 2. 变量与数据类型

Java 有 8 种基本数据类型：

| 类型 | 用途 |
|---|---|
| `byte` | 8 位整数 |
| `short` | 16 位整数 |
| `int` | 32 位整数 |
| `long` | 64 位整数 |
| `float` | 单精度浮点数 |
| `double` | 双精度浮点数 |
| `char` | 单个字符 |
| `boolean` | `true` 或 `false` |

`String` 是引用类型，不属于 8 种基本数据类型。

```java
int age = 22;
long money = 100000L;
double price = 99.99;
char level = 'A';
boolean isStudent = true;
String name = "Java";
```

## 3. 运算符

### 算术运算符

| 运算符 | 含义 | 示例 |
|---|---|---|
| `+` | 加法 | `10 + 3` |
| `-` | 减法 | `10 - 3` |
| `*` | 乘法 | `10 * 3` |
| `/` | 除法 | `10 / 3` |
| `%` | 取余 | `10 % 3` |

整数之间相除会得到整数结果，小数部分会被舍弃：

```java
int a = 10;
int b = 3;
System.out.println(a / b); // 3
System.out.println(a % b); // 1
```

### 比较与逻辑运算符

- 比较：`==`、`!=`、`>`、`<`、`>=`、`<=`
- 逻辑：`&&`（并且）、`||`（或者）、`!`（取反）

```java
int age = 22;
boolean result = age >= 18 && age < 60;
System.out.println(result); // true
```

## 4. 条件判断

### if、else、else if

```java
int age = 22;

if (age < 18) {
    System.out.println("未成年");
} else if (age < 60) {
    System.out.println("成年人");
} else {
    System.out.println("60岁及以上");
}
```

`if-else if-else` 按顺序判断，某个条件成立后执行对应分支，不再继续检查后面的分支。

### switch

```java
int day = 3;

switch (day) {
    case 1:
        System.out.println("星期一");
        break;
    case 2:
        System.out.println("星期二");
        break;
    case 3:
        System.out.println("星期三");
        break;
    default:
        System.out.println("其他日期");
}
```

- `case`：匹配指定值。
- `break`：结束当前 `switch` 分支，避免继续贯穿执行。
- `default`：没有匹配的 `case` 时执行。

## 5. 循环结构

### for 循环

```java
for (int i = 1; i <= 10; i++) {
    System.out.println(i);
}
```

计算 1 到 100 的总和：

```java
int sum = 0;
for (int i = 1; i <= 100; i++) {
    sum += i;
}
System.out.println(sum); // 5050
```

计算 1 到 100 的偶数总和：

```java
int sum = 0;
for (int i = 1; i <= 100; i++) {
    if (i % 2 == 0) {
        sum += i;
    }
}
System.out.println(sum); // 2550
```

### while 循环

```java
int i = 1;
int sum = 0;

while (i <= 100) {
    sum += i;
    i++;
}

System.out.println(sum); // 5050
```

### do-while 循环

```java
int i = 1;
int sum = 0;

do {
    sum += i;
    i++;
} while (i <= 100);

System.out.println(sum); // 5050
```

区别：`for` 和 `while` 先判断条件再执行循环体；`do-while` 先执行一次循环体，再判断条件，因此循环体至少执行一次。循环变量没有正确更新可能导致无限循环。

## 6. 数组

### 一维数组

数组用于存储多个相同类型的数据。数组下标从 `0` 开始，`length` 表示数组长度。

```java
int[] scores = {80, 90, 75, 88, 95};

for (int i = 0; i < scores.length; i++) {
    System.out.println(scores[i]);
}
```

计算总和、最大值和平均值：

```java
int[] scores = {80, 90, 75, 88, 95};
int sum = 0;
int max = scores[0];

for (int i = 0; i < scores.length; i++) {
    sum += scores[i];
    if (scores[i] > max) {
        max = scores[i];
    }
}

System.out.println("总和：" + sum); // 428
System.out.println("最大值：" + max); // 95
System.out.println("平均成绩：" + (double) sum / scores.length); // 85.6
```

### 二维数组

二维数组可以按行和列组织数据，使用双重循环遍历：

```java
int[][] numbers = {
    {10, 20, 30},
    {40, 50, 60},
    {70, 80, 90}
};

int sum = 0;
int max = numbers[0][0];

for (int i = 0; i < numbers.length; i++) {
    for (int j = 0; j < numbers[i].length; j++) {
        int num = numbers[i][j];
        System.out.print(num + " ");
        sum += num;
        if (num > max) {
            max = num;
        }
    }
    System.out.println();
}

System.out.println("总和：" + sum); // 450
System.out.println("最大值：" + max); // 90
```

- `numbers.length`：二维数组的行数。
- `numbers[i].length`：第 `i` 行的元素数量。
- `numbers[i][j]`：第 `i` 行、第 `j` 列的元素。

## 7. 方法（Method）

方法用于封装一段可重复调用的功能。

### 无参数、无返回值的方法

```java
public static void sayHello() {
    System.out.println("Hello Java!");
}
```

调用：

```java
sayHello();
```

### 参数与返回值

```java
public static int add(int a, int b) {
    return a + b;
}

public static void main(String[] args) {
    int result = add(100, 200);
    System.out.println(result); // 300
}
```

- 参数：调用方法时传入的数据。
- 返回值：方法计算后交还给调用者的结果。
- `void`：表示不返回值。
- `return`：返回结果，并结束当前方法执行。

### 方法重载（Overloading）

同一个类中可以有多个同名方法，但参数列表必须不同。仅改变返回值类型不能构成方法重载。

```java
public static int add(int a, int b) {
    return a + b;
}

public static int add(int a, int b, int c) {
    return a + b + c;
}

public static double add(double a, double b) {
    return a + b;
}
```

也练习了 `multiply` 的三个重载版本：两个整数、三个整数、两个小数相乘。

## 8. 面向对象基础：类与对象

- 类（`class`）：描述一类事物的模板。
- 对象（object）：根据类创建的实例。
- 成员变量：描述对象的数据。
- 成员方法：描述对象能执行的行为。
- `new`：创建对象。

示例：

```java
class Student {
    String name;
    int age;

    void introduce() {
        System.out.println("我的姓名：" + name);
        System.out.println("我的年龄：" + age);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "张三";
        s1.age = 20;
        s1.introduce();
    }
}
```

也练习了把类放在不同文件中，例如 `Main.java` 和 `Computer.java`，并在 `Main` 中创建多个 `Computer` 对象。

## 9. 构造方法与 this

构造方法在创建对象时调用，用于初始化对象。

特点：

1. 构造方法名称与类名相同。
2. 构造方法没有返回值类型，不能写 `void`。
3. 创建对象时通过 `new` 调用构造方法。

```java
public class Phone {
    String brand;
    double price;
    int storage;

    public Phone(String brand, double price, int storage) {
        this.brand = brand;
        this.price = price;
        this.storage = storage;
    }

    public void showInfo() {
        System.out.println("品牌：" + brand);
        System.out.println("价格：" + price);
        System.out.println("存储：" + storage + "GB");
    }
}
```

创建对象：

```java
Phone phone1 = new Phone("Apple", 5999.0, 256);
phone1.showInfo();
```

`this.brand` 表示当前对象的成员变量，右侧 `brand` 是构造方法参数。

## 10. 封装（Encapsulation）

封装通过访问修饰符控制成员访问，并可在 setter 中增加数据校验。

```java
public class User {
    private String username;
    private int age;
    private String password;

    public User(String username, int age, String password) {
        this.username = username;
        this.age = age;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0 && age <= 150) {
            this.age = age;
        } else {
            System.out.println("年龄不合法");
        }
    }

    public void showInfo() {
        System.out.println("用户名：" + username);
        System.out.println("年龄：" + age);
    }
}
```

- `private`：限制类外部直接访问成员。
- `public`：允许外部访问公开成员。
- getter：提供读取数据的方法。
- setter：提供修改数据的方法，可以在修改前做校验。

安全提醒：示例中的密码字段只用于说明封装。真实应用不应明文保存密码，也不应提供返回明文密码的 getter。

## 11. static

`static` 成员属于类，所有该类对象共享同一份静态变量。

```java
public class Student {
    String name;
    static int count = 0;

    public Student(String name) {
        this.name = name;
        count++;
    }

    public static void showCount() {
        System.out.println("学生总人数：" + count);
    }
}
```

调用静态方法通常使用类名：

```java
Student s1 = new Student("张三");
Student s2 = new Student("李四");
Student.showCount(); // 学生总人数：2
```

静态方法没有隐含的当前对象，不能直接访问实例成员；需要对象引用才能访问实例成员。

## 12. final

`final` 的常见用途：

- 修饰变量：只能赋值一次。
- 修饰方法：子类不能重写该方法。
- 修饰类：该类不能被继承。

```java
final double PI = 3.14159;
double radius = 5;
double area = PI * radius * radius;
System.out.println(area); // 78.53975
```

`final` 修饰引用变量时，限制的是引用不能重新指向其他对象；不代表引用指向的对象内部状态一定不可改变。

## 13. 继承（Inheritance）

使用 `extends` 让子类继承父类可访问的成员，从而复用共同功能。

父类 `Animal.java`：

```java
public class Animal {
    public void eat() {
        System.out.println("动物正在吃东西");
    }

    public void sleep() {
        System.out.println("动物正在睡觉");
    }
}
```

子类 `Dog.java`：

```java
public class Dog extends Animal {
    public void bark() {
        System.out.println("小狗正在叫：汪汪汪");
    }
}
```

子类 `Cat.java`：

```java
public class Cat extends Animal {
    public void meow() {
        System.out.println("小猫正在叫：喵喵喵");
    }
}
```

调用：

```java
Dog dog = new Dog();
dog.eat();
dog.sleep();
dog.bark();

Cat cat = new Cat();
cat.eat();
cat.sleep();
cat.meow();
```

Java 普通类只支持单继承；一个类可以实现多个接口（接口部分尚待学习）。

## 14. 当前学习中的内容：super

已经开始学习 `super`，但父类带参数构造方法和 `Person` / `Student` 综合练习尚未完成。

正在学习的示例：

```java
public class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

public class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
}
```

`super(name)` 用于调用父类构造方法。显式调用父类构造方法时，`super(...)` 必须是构造方法中的第一条语句。子类对象初始化时，父类构造过程先执行，再执行子类构造方法体。

---

## 已完成的主要练习

- 输出 Hello Java，成功配置 IDEA 与 JDK 并运行程序。
- 基本数据类型、变量定义与输出。
- 四则运算、取余、比较和逻辑判断。
- 年龄范围判断、`switch` 星期判断。
- `for`、`while`、`do-while` 分别计算 1 到 100 的总和，结果均为 `5050`。
- 计算 1 到 100 的偶数总和，结果为 `2550`。
- 一维数组遍历、求和、最大值和平均值。
- 二维数组双重循环遍历、求和与最大值。
- 方法定义、参数、返回值和方法重载。
- `Student`、`Computer`、`Phone`、`User`、`Game` 等类的创建和对象练习。
- 构造方法和 `this` 初始化对象。
- 使用 `private`、getter、setter 和条件判断完成简单封装。
- 使用 `static` 统计创建的对象数量。
- 使用 `final` 定义常量，并学习其对变量、方法和类的限制。
- 使用 `extends` 创建 `Animal` 父类及 `Dog`、`Cat` 子类。

## 后续学习计划

以下内容尚未完成系统学习，后续将继续补充：

1. `super`、`this()` 与构造方法调用顺序。
2. 方法重写（`@Override`）。
3. 多态、向上转型、向下转型。
4. 抽象类与接口。
5. `Object` 类、常用 API、`String`。
6. 集合框架、泛型、异常处理、IO。
7. 反射、注解、Lambda。
8. JVM、类加载、内存管理与多线程。
9. Java 后端基础与安全代码审计。

## 说明

本仓库记录的是学习过程和练习代码。已完成表示已经编写并运行过相关示例，不代表已经达到熟练或生产级开发水平。后续会通过更多独立练习和项目继续巩固。
