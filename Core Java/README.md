# MyStringBuilder with Undo Feature (Java)

## Overview

This project is a custom implementation of a simplified version of Java’s `StringBuilder` class. It allows dynamic string manipulation and includes an **undo feature**, which lets you revert to the previous state after modifications.

This implementation demonstrates core concepts of:

* Dynamic array resizing
* Stack data structure
* Object-oriented programming
* Custom string handling in Java

---

## Features

* Append strings dynamically
* Automatic capacity expansion
* Undo last append operation
* Efficient internal character storage using `char[]`
* Method chaining support

---

## How It Works

### Internal Components

**1. char[] value**

* Stores the characters of the string

**2. int count**

* Tracks the current number of characters

**3. Stack<String> history**

* Stores previous states of the string
* Used to implement undo functionality

---

### Core Methods

#### append(String str)

* Adds text to the current string
* Saves the previous state before modifying

Example:

```java
sb.append("Hello");
```

---

#### undo()

* Restores the previous string state from the stack

Example:

```java
sb.undo();
```

---

#### ensureCapacity(int minCapacity)

* Automatically increases storage size when needed

---

#### toString()

* Converts internal char array to String

---

## Example Usage

```java
MyStringBuilder sb = new MyStringBuilder();

sb.append("Hello ");
System.out.println(sb);

sb.append("Prakash ");
System.out.println(sb);

sb.append("Pradhan");
System.out.println(sb);

sb.undo();
System.out.println(sb);

sb.undo();
System.out.println(sb);
```

---

## Example Output

```
Hello 
Hello Prakash 
Hello Prakash Pradhan
Hello Prakash 
Hello 
```

---

## Project Structure

```
Task1.java
│
├── MyStringBuilder class
│   ├── append()
│   ├── undo()
│   ├── ensureCapacity()
│   └── toString()
│
└── Task1 class (Main class)
```

---

## Concepts Covered

* Custom Data Structure Design
* Stack Implementation
* Dynamic Memory Management
* String Manipulation
* Undo Operation Logic

---

## Requirements

* Java JDK 8 or higher

---

## How to Run

Compile:

```
javac Task1.java
```

Run:

```
java Task1
```

---

## Learning Purpose

This project helps understand how:

* StringBuilder works internally
* Undo functionality can be implemented
* Dynamic arrays expand

---

## Future Improvements

* Add redo feature
* Add delete method
* Add insert method
* Improve performance using char[] history instead of String

---
