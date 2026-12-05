How Java Executes Our Code

Before understanding how Java executes our code, we need to understand three important components:
1.	JDK (Java Development Kit)
2.	JRE (Java Runtime Environment)
3.	JVM (Java Virtual Machine)


┌─────────────────────────────────────────┐
│  JDK (Java Development Kit)             │
│  ┌───────────────────────────────────┐  │
│  │  JRE (Java Runtime Environment)   │  │
│  │  ┌─────────────────────────────┐  │  │
│  │  │  JVM (Java Virtual Machine) │  │  │
│  │  └─────────────────────────────┘  │  │
│  └───────────────────────────────────┘  │
└─────────────────────────────────────────┘


1. JDK – Java Development Kit
JDK stands for Java Development Kit.
It provides the development tools and runtime components required to develop, compile, debug, and run Java applications.
Some examples of JDK tools include:
•	javac – Java compiler.
•	java – Java application launcher.
•	jdb – Java debugger.
•	jar – Creates and manages JAR files.
Conceptually, the JDK includes the JRE and its associated development tools.

2. JRE – Java Runtime Environment
JRE stands for Java Runtime Environment.
It provides the runtime environment and libraries required to execute Java applications.
Conceptually, the JRE includes:
•	JVM (Java Virtual Machine).
•	Java runtime libraries.
•	Other supporting runtime components.

3. JVM – Java Virtual Machine
JVM stands for Java Virtual Machine.
It is an abstract machine responsible for loading, verifying, and executing Java bytecode.
It also manages runtime memory and provides services such as garbage collection and JIT compilation.

4. How Java Code Executes
When we write Java source code in an IDE such as IntelliJ IDEA and save it, the file is stored with the .java extension.
This file contains human-readable Java source code.

When we compile the source code, the Java compiler converts it into bytecode and generates a .class file.
For example:
Source file:
HelloWorld.java
Compilation:
javac HelloWorld.java
Generated file:
HelloWorld.class
The generated .class file contains Java bytecode, which is not intended to be human-readable.
The JVM loads and executes this bytecode to run our Java application.
