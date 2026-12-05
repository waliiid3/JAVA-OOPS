# JAVA OOPS

A beginner-friendly Java Object-Oriented Programming (OOP) learning repository.

> Learn Java OOP concepts through simple explanations, runnable examples, and small console projects.

## What you will learn

- Classes and objects
- Fields, methods, and object state
- Constructors: default, no-argument, parameterized, and copy-style
- Constructor overloading and constructor chaining (`this()`)
- `this`, `super`, `static`, and `final`
- Encapsulation and access modifiers
- Inheritance and its common forms
- Method overloading and method overriding
- Compile-time and runtime polymorphism
- Abstraction, abstract classes, and interfaces
- Upcasting and downcasting
- Association, aggregation, and composition
- Packages, enums, and basic exception handling in OOP designs

## Requirements

- JDK 17 or newer
- A terminal, IntelliJ IDEA, Eclipse, or VS Code

Check Java installation:

```bash
java -version
javac -version
```

## Repository structure

```text
JAVA-OOPS/
├── README.md
├── .gitignore
└── src/
    └── main/
        └── java/
            └── com/
                └── javaoops/
                    ├── basics/
                    ├── constructors/
                    ├── keywords/
                    ├── encapsulation/
                    ├── inheritance/
                    ├── polymorphism/
                    ├── abstraction/
                    ├── relationships/
                    └── projects/
```

## How to run

This repository uses plain Java so beginners can focus on OOP without learning a build tool first.

From the repository root, compile all source files:

```bash
javac -d out $(find src/main/java -name "*.java")
```

On Windows PowerShell:

```powershell
$files = Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
```

Run an example using its fully qualified class name:

```bash
java -cp out com.javaoops.basics.ClassAndObjectDemo
```

For example, run the projects:

```bash
java -cp out com.javaoops.projects.bank.BankApp
java -cp out com.javaoops.projects.library.LibraryApp
java -cp out com.javaoops.projects.school.SchoolApp
```

## Suggested learning order

1. `basics` — understand classes, objects, fields, and methods.
2. `constructors` — learn how objects are initialized.
3. `keywords` — understand `this`, `super`, `static`, and `final`.
4. `encapsulation` — protect object data.
5. `inheritance` — reuse and extend classes.
6. `polymorphism` — use one parent type for different child objects.
7. `abstraction` — define essential behavior without exposing every detail.
8. `relationships` — understand how objects work together.
9. `projects` — apply several concepts in practical programs.

## Important beginner notes

- Java is case-sensitive: `Student` and `student` are different names.
- A class is a blueprint; an object is an instance created from that blueprint.
- A constructor has the same name as its class and has no return type.
- `this` refers to the current object. `super` refers to the parent-class part of an object.
- Java supports single class inheritance. A class can implement multiple interfaces.
- Method overloading is compile-time polymorphism; method overriding enables runtime polymorphism.
- Java passes arguments by value. For object arguments, the copied value is an object reference.

## Practice checklist

- [ ] Create a `Book` class with fields and methods.
- [ ] Add overloaded constructors to a `Laptop` class.
- [ ] Make fields private and add validation in setters.
- [ ] Create a parent `Person` class and child `Student` class.
- [ ] Override a method and call it through a parent reference.
- [ ] Create an interface and implement it in two classes.
- [ ] Extend one of the console projects with a new feature.

## Projects

- **Bank Account Mini System:** encapsulation, constructors, methods, validation.
- **Library Mini System:** classes, objects, composition, and collections.
- **School Management Mini System:** inheritance, overriding, and polymorphism.

## Contributing

You can improve the examples, add exercises, or create another small project. Keep examples simple, add comments explaining the idea, and make sure the code compiles before opening a pull request.

## License

This repository is available under the MIT License.
