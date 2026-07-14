# Java Setup, Variables & Operators

This directory contains my notes and practice programs covering the fundamentals of Java, including Java architecture, program execution, variables, primitive data types, and operators.

---

# Contents

- Java Architecture (JDK, JRE, JVM)
- Java Program Execution
- Writing and Running Java Programs
- Variables
- Primitive Data Types
- Arithmetic Operators
- Assignment Operators
- Comparison Operators
- Logical Operators
- Increment & Decrement Operators

---

# Java Architecture

## JDK (Java Development Kit)

The JDK is used to develop Java applications.

It includes:

- Java Compiler (`javac`)
- Java Runtime Environment (JRE)
- Debugging tools
- Documentation tools

Use the JDK when writing and compiling Java programs.

---

## JRE (Java Runtime Environment)

The JRE provides everything required to run Java applications.

It includes:

- JVM
- Core Java libraries

The JRE cannot compile Java source code.

---

## JVM (Java Virtual Machine)

The JVM executes Java bytecode (`.class` files).

It converts bytecode into machine code that the operating system understands.

Because different operating systems have their own JVM implementation, the same Java program can run on multiple platforms.

---

# Java Execution Flow

```
Hello.java
     │
     ▼
javac (Compiler)
     │
     ▼
Hello.class
     │
     ▼
JVM
     │
     ▼
Machine Code
     │
     ▼
Output
```

---

# Compiling & Running

Compile

```bash
javac Hello.java
```

Run

```bash
java Hello
```

---

# Variables

A variable is a named memory location used to store data.

Example

```java
int age = 22;
```

Every variable has:

- Name
- Data Type
- Value

---

# Primitive Data Types

| Type | Size | Example |
|------|------|---------|
| byte | 1 byte | 100 |
| short | 2 bytes | 32000 |
| int | 4 bytes | 1000 |
| long | 8 bytes | 1000000000L |
| float | 4 bytes | 3.14f |
| double | 8 bytes | 3.141592 |
| char | 2 bytes | 'A' |
| boolean | true/false | true |

---

# Operators

## Arithmetic Operators

| Operator | Description |
|----------|-------------|
| + | Addition |
| - | Subtraction |
| * | Multiplication |
| / | Division |
| % | Modulus |

Example

```java
int a = 10;
int b = 5;

System.out.println(a + b);
System.out.println(a - b);
System.out.println(a * b);
System.out.println(a / b);
System.out.println(a % b);
```

---

## Assignment Operators

| Operator | Example |
|----------|---------|
| = | x = 10 |
| += | x += 5 |
| -= | x -= 2 |
| *= | x *= 3 |
| /= | x /= 2 |
| %= | x %= 2 |

---

## Comparison Operators

| Operator | Description |
|----------|-------------|
| == | Equal to |
| != | Not equal to |
| > | Greater than |
| < | Less than |
| >= | Greater than or equal to |
| <= | Less than or equal to |

Comparison operators always return a `boolean`.

---

## Logical Operators

| Operator | Description |
|----------|-------------|
| && | Logical AND |
| \|\| | Logical OR |
| ! | Logical NOT |

---

## Increment & Decrement

| Operator | Description |
|----------|-------------|
| ++x | Pre-increment |
| x++ | Post-increment |
| --x | Pre-decrement |
| x-- | Post-decrement |

Example

```java
int x = 5;

System.out.println(++x); // 6
System.out.println(x++); // 6
System.out.println(x);   // 7
```

---

# Practice Files

| File | Purpose |
|------|---------|
| `Hello.java` | First Java program and program structure |
| `Variables.java` | Variables and primitive data types |
| `ArithmeticOperators.java` | Arithmetic operations |
| `AssignmentOperator.java` | Assignment operators |
| `ComparisonOperators.java` | Comparison operators |
| `LogicalOperator.java` | Logical operators |
| `Increment.java` | Increment and decrement operators |
| `Calculate.java` | Practice calculations using variables and operators |

---

# Key Takeaways

- Java source code (`.java`) is compiled into bytecode (`.class`).
- The JVM executes bytecode, making Java platform independent.
- Every Java program starts execution from the `main()` method.
- Variables store values with a specific data type.
- Primitive data types are the basic building blocks of Java.
- Operators are used to perform calculations, comparisons, and logical operations.

---

# Folder Structure

```
01-Java-Setup-Variables-Operators/
├── Hello.java
├── Variables.java
├── Arithmetic_Operators.java
├── Assignment_Operator.java
├── Comparison_Operators.java
├── Logical_Operator.java
├── Increment.java
├── Calculate.java
└── README.md
```
