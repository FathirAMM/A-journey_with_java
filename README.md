# A journey with Java

My notes and practice code from learning Java, from Hello World to file handling and Swing GUIs.
Each file is a small program with comments that explain one idea.

![Java journey](asd.png)

## Java basics

| # | Topic | File |
| --- | --- | --- |
| 0 | Eclipse and IntelliJ shortcuts, topic list | [_0_Topics.java](JAVA%20BASICS/_0_Topics.java) |
| 1 | Hello World, comments, print vs println | [_1_HelloWorld.java](JAVA%20BASICS/_1_HelloWorld.java) |
| 2 | Classes, objects, fields and methods | [_2_RealWorldScenario.java](JAVA%20BASICS/_2_RealWorldScenario.java) |
| 3 | Constructors, overloading and `this` | [_3_Constructors.java](JAVA%20BASICS/_3_Constructors.java) |
| 4 | Constructor chaining (inheritance, `this()`, `super()`) | [4.1](JAVA%20BASICS/_4_1_ConstructorChaining.java), [4.2](JAVA%20BASICS/_4_2_ConstructorChaining.java), [4.3](JAVA%20BASICS/_4_3_ConstructorChaining.java) |
| 5 | Getters, setters and encapsulation | [_5_GettersSetters.java](JAVA%20BASICS/_5_GettersSetters.java) |
| 6 | The `static` keyword | [_6_Static.java](JAVA%20BASICS/_6_Static.java) |
| 7 | Method overloading | [_7_Overloading.java](JAVA%20BASICS/_7_Overloading.java) |
| 8 | Method overriding | [_8_Overriding.java](JAVA%20BASICS/_8_Overriding.java) |
| 9 | Inheritance and the multiple-inheritance problem | [9.1](JAVA%20BASICS/_9_1_Inheritance_OOPS.java), [9.2](JAVA%20BASICS/_9_2_MultipleInheritance_Problem.java) |
| 10 | Abstraction and abstract classes | [_10_Abstraction_OOPS.java](JAVA%20BASICS/_10_Abstraction_OOPS.java) |
| 11 | Interfaces, and multiple inheritance with them | [11.1](JAVA%20BASICS/_11_1_Interface.java), [11.2](JAVA%20BASICS/_11_2_multipleInheritanceUsingInterface.java) |
| 12 | Files: create, inspect, read console input, write, read | [12.1](JAVA%20BASICS/_12_1_CreateFile.java), [12.2](JAVA%20BASICS/_12_2_FileInformation.java), [12.3](JAVA%20BASICS/_12_3_ReadingConsoleInput.java), [12.4](JAVA%20BASICS/_12_4_WriteFile.java), [12.5](JAVA%20BASICS/_12_5_ReadFile.java), [12.5.2](JAVA%20BASICS/_12_5_2_ReadFile.java) |
| 14 | Data types, literals, casting and arrays | [_14_DataTypes.java](JAVA%20BASICS/_14_DataTypes.java) |
| 15 | Exception handling | [_15_1_ExceptionHandling.java](JAVA%20BASICS/_15_1_ExceptionHandling.java) |
| 16 | Command-line arguments | [_16_CommandLineArguments.java](JAVA%20BASICS/_16_CommandLineArguments.java) |
| 17 | Operators | [_17_Operators.java](JAVA%20BASICS/_17_Operators.java) |
| 18 | Static and dynamic binding | [18.1](JAVA%20BASICS/_18_1_StaticBinding.java), [18.2](JAVA%20BASICS/_18_2_DynamicBinding.java) |

The full topic notes are in [JAVA BASICS/readme.md](JAVA%20BASICS/readme.md).

## GUI with Swing

[FrameDemo](GUI/FrameDemo.java), [JFrameDemo](GUI/JFrameDemo.java) and [JButtonDemo](GUI/JButtonDemo.java) show windows and buttons.

## Mini projects

1. [BMI calculator in the console](JavaMiniProjects/BMI.java): asks again if you type something that isn't a number, and shows your BMI category.
2. [Read a file and copy it](JavaMiniProjects/ReadCopyWrite.java), using only byte streams: `java ReadCopyWrite input.txt output.txt`
3. [BMI calculator with a GUI](JavaMiniProjects/BMI_Calculator): colour-coded result and a BMI table window. The same app is also in [GUI/BMI_Calculator](GUI/BMI_Calculator).

## Run a program

You need Java 8 or newer.

```bash
cd "JAVA BASICS"
javac -d out _1_HelloWorld.java
java -cp out _1_HelloWorld
```

The GUI BMI calculator is in a package, so build it from its parent folder:

```bash
cd JavaMiniProjects
javac -d out BMI_Calculator/*.java
java -cp out BMI_Calculator.BMI
java -ea -cp out BMI_Calculator.BmiRulesTest   # 11 checks
```
