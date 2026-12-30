# Multithreaded Word-Frequency Analyzer

**Author:** T. Ruchitha

## Project Description

This Java project analyzes the frequency of words in five text files using single-threaded and multithreaded approaches.

## Features

- Counts words without considering uppercase or lowercase.
- Ignores punctuation.
- Uses multiple threads with `ExecutorService`.
- Compares execution times.
- Displays the top 20 most frequent words.
- Saves results in a CSV file.
- Includes JUnit 5 unit tests.

## Technologies Used

- Java
- ExecutorService
- Collections Framework
- JUnit 5
- CSV

## Project Structure

```text
WordFrequencyAnalyzer/
├── books/
├── lib/
├── test/
│   └── WordCounterTest.java
├── Main.java
├── WordCounter.java
├── SingleThreadAnalyzer.java
├── MultiThreadAnalyzer.java
└── README.md
```

## How to Run

Compile the Java files:

```bash
javac *.java
```

Run the project:

```bash
java Main
```

## JUnit Testing

Compile the test:

```bash
javac -cp ".;lib/junit-platform-console-standalone-1.11.4.jar" -d . test/WordCounterTest.java
```

Run the tests:

```bash
java -jar lib/junit-platform-console-standalone-1.11.4.jar execute --class-path . --scan-class-path
```

**Test Results:** 3 tests successful, 0 failed.

## Performance Results

| Run | Single-thread (ms) | Multithread (ms) |
|---|---:|---:|
| 1 | 381.3661 | 175.5918 |
| 2 | 162.9150 | 101.5589 |
| 3 | 229.5826 | 73.8176 |
| Average | 257.9546 | 116.9894 |

**Speed-up:** Approximately 2.20 times.

Multithreading is not exactly five times faster because of thread creation overhead, file reading, merging results, and hardware limitations.

## Output

The program displays the top 20 most frequent words and saves the results in `word_frequency_results.csv`.

## Author

T. Ruchitha
