# Digital Business Card (JavaBasics_Task_23_V0.1)

## 📖 Description
This project simulates a digital business card generator. It focuses on handling mixed data types (String and int) and demonstrates professional string manipulation.

## 📋 Requirements Compliance
Task 23:
**Creating a digital business card. Write a program that reads name (string) and age (integer) and prints a formatted result.**

**Requirements:**
- The program should use the `Scanner` class to read data from the keyboard.
- The program should read a string containing the user's name.
- The program should read an integer representing the user's age.
- The program should output the string in the format: `"My name is [name], I am [age] years old."`.

## 🚀 Architectural Stack
- **String Concatenation**: Efficiently joining string literals with variable data.
- **Resource Integrity**: Proper closure of the `Scanner` object after use.

## 🏗️ Implementation Details
This solution strictly complies with **Task 23 requirements** while applying professional formatting techniques:
- **String Decoupling**: Used `String.format` to generate the card content, separating data preparation from the output stream.
- **Advanced Templates**: Implementation of type-specific placeholders (`%s`, `%d`) for robust data representation.
- **Cross-Platform Compatibility**: Utilized `%n` to ensure consistent formatting across Windows, Linux, and macOS.

## 🛠 Features
* **Dynamic Content**: Personalized output based on user input.
* **Type Safety**: Proper handling of string and numeric primitives.

## 📋 Standard Output Format
```text
Yurii
57
My name is Yurii, I am 57 years old.
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Task_23_App.java # Main Entry Point & Output Logic

Code
```java
package com.yurii.pavlenko;

import java.util.Scanner;

public class Task_23_App {
    public static void main(String[] args) {
        // Initialize Scanner for reading user input
        Scanner console = new Scanner(System.in);

        // Capture user data: name (String) and age (int)
        String name = console.nextLine();
        int age = console.nextInt();

        // Business Logic: Format the data into a reusable String template
        // %s = String, %d = Integer, %n = newline
        String card = String.format("My name is %s, I am %d years old.%n", name, age);

        // UI Layer: Present the formatted output to the console
        System.out.print(card);

        // Close resource stream
        console.close();
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
