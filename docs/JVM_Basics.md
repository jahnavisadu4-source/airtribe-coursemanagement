# JVM Basics

The **JDK** (Java Development Kit) includes tools for writing and compiling Java programs, such as `javac`. The **JRE** (Java Runtime Environment) provides the libraries and runtime needed to run Java programs. The **JVM** (Java Virtual Machine) is the runtime engine that loads and executes Java bytecode. A JDK includes a runtime environment and the JVM.

The Java compiler turns source code into **bytecode**, an intermediate instruction format stored in `.class` files. A JVM for a particular operating system runs that bytecode, which is the idea behind “write once, run anywhere”: the same compiled program can run on different systems that have a compatible JVM, without recompiling its source for each one.
