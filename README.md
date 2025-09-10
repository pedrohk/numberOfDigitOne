````markdown
# Number of Digit One – Scala 3.3.6

## 📄 Problem

Given an integer `n`, count the total number of digit `1` appearing in all non-negative integers less than or equal to `n`.

## 📦 Requirements

- Scala 3.3.6
- sbt (Scala Build Tool)

## ▶️ How to Run

1. Clone the repository or copy the files into a project directory.

2. Run the tests:
sbt test
````

3. Or run the solution manually by adding a `main` method, for example:

```scala
@main def run(): Unit =
  println(Solution.countDigitOne(13)) // Output: 6
```

## 🧪 Tests

Tests are written using **ScalaTest** and located in:

```
src/test/scala/SolutionTest.scala
```

## 📁 Project Structure

```
.
├── build.sbt
├── README.md
├── src
│   ├── main
│   │   └── scala
│   │       └── Solution.scala
│   └── test
│       └── scala
│           └── SolutionTest.scala
```
