# Java 学习笔记

记录 Java 基础语法、面向对象编程、内部类、Lambda 表达式和 Stream API 的学习过程，以及每个阶段的代码练习与运行结果。

> 本仓库以个人学习和动手实践为主。`已练习`表示已经编写并运行过相关示例，不代表已经达到熟练或生产级开发水平。笔记会随着学习持续更新。

## 学习环境

- 操作系统：Windows
- IDE：IntelliJ IDEA 2026.2
- JDK：Oracle OpenJDK 17
- 语言：Java

## 学习进度

| 模块 | 学习内容 | 当前进度 |
|---|---|---|
| Java 基础 | 程序入口、输出、变量、8 种基本数据类型、`String` | 已练习 |
| 运算符 | 算术、比较、逻辑运算符、取余、整数除法 | 已练习 |
| 流程控制 | `if-else`、`else if`、`switch`、`case`、`break`、`default` | 已练习 |
| 循环 | `for`、`while`、`do-while`、循环累加、偶数筛选 | 已练习 |
| 数组 | 一维数组、二维数组、遍历、求和、平均值、最大值 | 已练习 |
| 方法 | 方法定义、参数、返回值、方法调用、方法重载 | 已练习 |
| 类与对象 | 类、对象、成员变量、成员方法、多个类协作 | 已练习 |
| 构造方法 | 构造方法、参数初始化、`this` | 已练习 |
| 封装 | `private`、`public`、getter、setter、数据校验 | 已练习 |
| 类级别成员 | `static` 静态变量、静态方法、对象计数 | 已练习 |
| 常量与限制 | `final` 变量、方法和类的基本规则 | 基础用法已练习，部分规则以概念学习为主 |
| 继承 | `extends`、父类与子类、继承成员 | 已练习 |
| 父类访问 | `super` 调用父类构造方法和父类方法 | 已练习 |
| 方法重写 | `@Override`、子类重写父类实例方法 | 已练习 |
| 多态 | 父类引用指向子类对象、动态方法分派 | 已练习 |
| 抽象类 | 抽象类、抽象方法、具体子类实现 | 已练习 |
| 接口 | `implements`、接口多实现、接口引用 | 已练习 |
| 接口进阶 | `default` 默认方法、接口继承 | 已练习基础示例 |
| 内部类 | 成员、静态、局部、匿名内部类 | 已练习基础示例 |
| Lambda | 函数式接口、Lambda 参数和返回值、四则运算 | 已练习 |
| Stream API | `stream()`、`filter()`、`map()`、`forEach()` | 基础操作已练习 |
| Stream 进阶 | `sorted()`、`count()`、`max()`、`min()` | 学习中，综合练习待完成 |
| 异常、集合、泛型、IO、多线程、反射、JVM | 尚未系统学习 | 待学习 |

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
- `main`：Java 应用程序的入口方法。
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

也练习了把类放在不同文件中，例如 `Main.java`、`Computer.java`、`Phone.java`，并在 `Main` 中创建多个对象。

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

静态方法没有隐含的当前对象，不能直接访问实例成员；需要对象引用才能访问实例成员。静态成员推荐通过类名访问，例如 `Student.count`。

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

本阶段还编写了 `Game` 示例，结合 `final` 游戏名称和 `static` 玩家计数器。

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

Java 普通类只支持单继承；一个类可以实现多个接口。

## 14. super 与构造方法执行顺序

`super(...)` 用于调用父类构造方法；`super.method()` 用于调用父类方法。

```java
public class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
        System.out.println("父类构造方法：" + name);
    }

    public String getName() {
        return name;
    }

    public void eat() {
        System.out.println(name + "正在吃东西");
    }
}

public class Dog extends Animal {
    public Dog(String name) {
        super(name);
        System.out.println("子类 Dog 构造方法");
    }
}
```

显式调用父类构造方法时，`super(...)` 必须是构造方法中的第一条语句。创建子类对象时，父类构造过程先于子类构造方法体执行。

已经运行验证了 `Animal`、`Dog`、`Cat` 的构造顺序，也完成了 `Person` 父类和 `Student` 子类的综合练习。

## 15. 方法重写（Overriding）

子类可以重写父类的实例方法，为子类提供自己的实现。建议使用 `@Override`，由编译器检查是否符合重写规则。

```java
public class Animal {
    public void eat() {
        System.out.println("动物正在吃东西");
    }
}

public class Dog extends Animal {
    @Override
    public void eat() {
        System.out.println("小狗正在吃骨头");
    }
}

public class Cat extends Animal {
    @Override
    public void eat() {
        System.out.println("小猫正在吃鱼");
    }
}
```

重载（Overloading）与重写（Overriding）不同：重载通过不同参数列表提供同名方法；重写是在子类中重新实现继承来的实例方法。

## 16. 多态（Polymorphism）

父类引用可以指向子类对象。调用被重写的实例方法时，运行时根据实际对象类型选择实现。

```java
public class Main {
    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        Animal a3 = new Animal();

        a1.move();
        a2.move();
        a3.move();
    }
}
```

练习中，`Dog` 重写 `move()` 输出“狗正在跑步”，`Cat` 重写 `move()` 输出“猫正在跳跃”，`Animal` 自己输出“动物正在移动”。

向上转型可以自动完成；向下转型需要显式转换，转换前可以用 `instanceof` 判断实际对象类型，避免不匹配时出现 `ClassCastException`。

## 17. 抽象类（Abstract Class）

抽象类使用 `abstract` 声明，不能直接实例化；可以包含抽象方法和普通方法。普通子类需要实现继承来的抽象方法，否则子类也必须声明为抽象类。

```java
public abstract class Shape {
    public abstract double getArea();
}

public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return 3.14159 * radius * radius;
    }
}

public class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        return length * width;
    }
}
```

测试：

```java
Shape s1 = new Circle(5);
Shape s2 = new Rectangle(10, 20);

System.out.println(s1.getArea()); // 78.53975
System.out.println(s2.getArea()); // 200.0
```

## 18. 接口（Interface）

接口用于定义行为规范。类使用 `implements` 实现接口，并提供接口抽象方法的实现。

```java
public interface Chargeable {
    void charge();
}

public class Phone implements Chargeable {
    @Override
    public void charge() {
        System.out.println("手机正在充电");
    }
}
```

一个类可以实现多个接口：

```java
public class Phone implements Chargeable, Connectable {
    @Override
    public void charge() {
        System.out.println("手机正在充电");
    }

    @Override
    public void connectWifi() {
        System.out.println("手机正在连接 WiFi");
    }
}
```

接口也可以包含 `default` 默认方法和 `static` 方法。Java 8 起支持接口默认方法；Java 9 起支持接口中的 `private` 方法。接口可以继承多个接口。

已经练习过 `Chargeable`、`Connectable`、`Playable`、`Powerable`、`Networkable` 等接口，以及 `default disconnect()` 默认方法。

```java
public interface Networkable {
    void connect();

    default void disconnect() {
        System.out.println("网络已断开");
    }
}
```

接口引用也可以体现多态：

```java
Playable p1 = new MusicPlayer();
Playable p2 = new VideoPlayer();

p1.play();
p2.play();
```

## 19. 内部类（Inner Class）

练习了四种内部类：

| 类型 | 定义位置 / 特点 |
|---|---|
| 成员内部类 | 定义在外部类成员位置，依赖外部类对象创建 |
| 静态内部类 | 使用 `static` 声明，不依赖外部类对象创建 |
| 局部内部类 | 定义在方法或代码块内部，作用范围局部 |
| 匿名内部类 | 没有显式类名，通常用于直接实现接口或继承类 |

成员内部类示例：

```java
public class Car {
    private String brand = "BMW";

    class Engine {
        public void start() {
            System.out.println("汽车品牌：" + brand);
            System.out.println("发动机启动成功");
        }
    }
}
```

创建成员内部类对象：

```java
Car car = new Car();
Car.Engine engine = car.new Engine();
engine.start();
```

静态内部类示例：

```java
public class Outer {
    private static String company = "Java Technology";
    private String name = "张三";

    public static class StaticInner {
        public void showInfo(Outer outer) {
            System.out.println("公司：" + company);
            System.out.println("姓名：" + outer.name);
        }
    }
}
```

创建静态内部类对象：

```java
Outer outer = new Outer();
Outer.StaticInner inner = new Outer.StaticInner();
inner.showInfo(outer);
```

局部内部类和匿名内部类也已分别通过 `LocalInner`、`Message`、`RunnableTask` 示例运行验证。

局部内部类访问所在方法的局部变量时，该变量必须是 `final` 或 effectively final（有效 final）。

## 20. Lambda 表达式

Lambda 表达式用于简洁地提供函数式接口的实现。函数式接口只有一个抽象方法；可以使用 `@FunctionalInterface` 让编译器检查这一约束。

基本形式：

```java
(参数列表) -> {
    // 方法体
}
```

无参数 Lambda 示例：

```java
@FunctionalInterface
interface RunnableTask {
    void run();
}

RunnableTask task = () -> {
    System.out.println("任务开始执行");
    System.out.println("正在处理 Java 数据");
    System.out.println("任务执行完毕");
};

task.run();
```

带参数和返回值的 Lambda 示例：

```java
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

Calculator add = (a, b) -> a + b;
Calculator subtract = (a, b) -> a - b;
Calculator multiply = (a, b) -> a * b;
Calculator divide = (a, b) -> a / b;

System.out.println(add.calculate(100, 50));      // 150
System.out.println(subtract.calculate(100, 50)); // 50
System.out.println(multiply.calculate(100, 50)); // 5000
System.out.println(divide.calculate(100, 50));   // 2
```

Lambda 通常用于函数式接口。只有一个表达式且可直接返回时，可以省略方法体大括号和 `return`。

## 21. Stream API 基础

Stream API 用于以流水线方式处理数据。已经练习了 `stream()`、`filter()`、`map()` 和 `forEach()`。

```java
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, 10, 15, 20, 25, 30, 35, 40);

        numbers.stream()
                .filter(n -> n > 20)
                .map(n -> n * 3)
                .forEach(n -> System.out.println(n));
    }
}
```

输出：

```text
75
90
105
120
```

常用操作：

| 操作 | 类型 | 作用 |
|---|---|---|
| `stream()` | 获取流 | 从集合等数据源创建 Stream |
| `filter()` | 中间操作 | 按条件筛选元素 |
| `map()` | 中间操作 | 将元素转换为其他结果 |
| `forEach()` | 终端操作 | 对每个元素执行操作 |

Stream 的中间操作通常是惰性的，遇到 `forEach()` 等终端操作后才会执行流水线。

已完成的 Stream 练习：过滤大于 20 的数字，再将结果乘以 3，输出 `75、90、105、120`。

`sorted()`、`count()`、`max()`、`min()` 已开始学习，综合练习尚待完成。

---

## 已完成的主要练习

- 输出 Hello Java，使用 IntelliJ IDEA 和 JDK 17 运行程序。
- 基本数据类型、变量定义与输出。
- 四则运算、取余、比较和逻辑判断。
- 年龄范围判断、`switch` 星期判断。
- `for`、`while`、`do-while` 分别计算 1 到 100 的总和，结果均为 `5050`。
- 计算 1 到 100 的偶数总和，结果为 `2550`。
- 一维数组遍历、求和、最大值和平均值，成绩示例结果为 `428`、`95`、`85.6`。
- 二维数组双重循环遍历、求和与最大值，练习结果为 `450` 和 `90`。
- 方法定义、参数、返回值和方法重载；完成加法与乘法重载练习。
- `Student`、`Computer`、`Phone`、`User`、`Game` 等类的创建和对象练习。
- 构造方法和 `this` 初始化对象。
- 使用 `private`、getter、setter 和条件判断完成简单封装。
- 使用 `static` 统计创建的对象数量，并验证静态变量由类共享。
- 使用 `final` 定义常量，并学习其对变量、方法和类的限制。
- 使用 `extends` 创建 `Animal` 父类及 `Dog`、`Cat` 子类。
- 使用 `super(...)` 调用父类构造方法，并完成 `Person` / `Student` 综合练习。
- 使用 `@Override` 重写父类方法。
- 使用父类引用指向子类对象，验证多态行为。
- 使用抽象类 `Shape`、`Circle`、`Rectangle` 计算图形面积。
- 使用接口实现充电、联网、播放等行为，并练习接口多实现和 `default` 方法。
- 练习成员、静态、局部、匿名四种内部类。
- 使用 Lambda 实现无参数任务和四则运算。
- 使用 Stream 完成数据过滤与映射，输出 `75、90、105、120`。

## 后续学习计划

以下内容尚未完成系统学习，后续将继续补充：

1. Stream 进阶：`sorted()`、`count()`、`max()`、`min()`、`collect()`。
2. Java 常用 API：`Object`、`String`、包装类、日期时间 API。
3. 异常处理：`try`、`catch`、`finally`、`throw`、`throws`、自定义异常。
4. 集合框架：`List`、`Set`、`Map`、迭代器及常见实现类。
5. 泛型：泛型类、泛型方法、通配符。
6. IO / NIO：文件读写、字节流、字符流、缓冲流、路径操作。
7. 多线程与并发：`Thread`、`Runnable`、线程池、同步与锁。
8. 反射与注解：`Class`、`Field`、`Method`、运行时注解。
9. JVM：类加载、运行时数据区、垃圾回收与内存分析。
10. Java 后端基础：Maven、MySQL、JDBC、Spring Boot、Spring MVC。
11. Java 安全方向：Java 代码审计、反序列化及常见 Web 漏洞原理与授权环境复现。

## 建议的仓库目录

随着练习增多，可以逐步按章节整理源代码：

```text
JavaStudy/
├── README.md
├── .gitignore
└── src/
    ├── basics/          # 基础语法、运算符、流程控制
    ├── loops/           # 循环练习
    ├── arrays/          # 一维数组、二维数组
    ├── methods/         # 方法与方法重载
    ├── oop/             # 类、对象、封装、继承、多态
    ├── innerclass/      # 四种内部类
    ├── lambda/          # Lambda 表达式
    └── stream/          # Stream API
```

以上是建议目录。实际整理源代码时，可以逐步移动文件，并同步调整 Java 的 `package` 声明。

## .gitignore 建议

IntelliJ IDEA 项目通常不需要把编译输出目录和本机 IDE 缓存提交到仓库。可以在仓库根目录创建 `.gitignore`：

```gitignore
# Java 编译输出
out/
target/
*.class

# IntelliJ IDEA 本机配置
.idea/
*.iml

# 操作系统文件
.DS_Store
Thumbs.db
```

## 说明

本仓库记录的是个人学习过程和练习代码。已完成表示已经编写并运行过相关示例，不代表已经达到熟练或生产级开发水平。部分章节目前以基础示例为主，后续会通过独立练习、源码阅读和小项目继续巩固。
