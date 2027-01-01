# Java Type Conversion

## About This Program

This Java program demonstrates Type Conversion in Java. Type conversion means converting one data type into another data type.

In this program, two types of type conversion are performed:

### 1. Widening Type Conversion (Implicit Conversion)

Widening means converting a smaller data type into a larger data type.

- Java automatically performs this conversion.
- No explicit type casting is required.
- No data loss occurs in this example.

**Example:**
```java
byte b = 90;
int i;
i = b;
2. Narrowing Type Conversion (Explicit Conversion)

Narrowing means converting a larger data type into a smaller data type.

- Java does not automatically perform this conversion.
- Explicit type casting is required.
- Data loss may occur in this example.

**Example:**
```java
int k = 300;
byte j;
j = (byte) k;
```
