# Practical 1.1: Methods of the Thread class

**Status:** Done (Dec 17, 2026)

## Aim
Write a Java program to implement the following methods of the Thread class: `getName()`, `getPriority()`, `isAlive()`, `join()`, `run()`, `sleep()` and `start()`.

## What the program covers
- A class `MyThread` that extends `Thread` and gets its name through the constructor
- `run()` prints a message, pauses for 1 second with `sleep()`, then prints that it finished
- `main()` shows `getName()`, `setPriority()` and `getPriority()`, `isAlive()` before start, after start and after `join()`

## How to run
1. Save the code as `ThreadMethodsDemo.java` (the file in this folder).
2. Compile: `javac ThreadMethodsDemo.java`
3. Run: `java ThreadMethodsDemo`

## Expected output
```
Thread Name: Student-Thread
Thread Priority: 7
Before start: false
After start: true
Student-Thread is running
Student-Thread has completed
After completion: false
```

"After start: true" and "Student-Thread is running" can swap places between runs, because the main thread and the new thread run at the same time. "Student-Thread has completed" shows about 1 second later because of `sleep(1000)`.
