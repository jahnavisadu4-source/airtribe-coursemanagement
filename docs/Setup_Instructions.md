# Setup Instructions

## JDK

The IntelliJ project is configured to use JDK 25 (`.idea/misc.xml`). Confirm the JDK available in your environment with:

```text
java -version
javac -version
```

Install a JDK if either command is unavailable, then configure the IDE project SDK to point to that JDK.

## Compile and run

From the project root:

```text
javac -d out -sourcepath src src\com\airtribe\learntrack\Main.java
java -cp out com.airtribe.learntrack.Main
```

For a simple Java setup check, create `HelloWorld.java` containing a class with `public static void main(String[] args)` and print `Hello, world!` with `System.out.println`. Compile it with `javac HelloWorld.java`, then run it with `java HelloWorld`; the terminal should display `Hello, world!`. The same compile-and-run process works from an IDE using its Run action. No screenshot is included; these steps describe the expected run.
