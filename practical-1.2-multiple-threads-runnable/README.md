# Practical 1.2: Multiple threads using the Runnable interface

**Status:** Done (Dec 19, 2026)

## Aim
Write a Java program to create multiple threads using the Runnable interface.

## What the program covers
- A class `MyTask` that implements `Runnable` and counts from 1 to 5 in `run()`, printing the thread's name with each number
- `sleep(500)` pauses each thread for half a second between numbers
- `main()` creates two `Thread` objects from two `MyTask` objects, named `Worker-1` and `Worker-2`, and starts both with `start()`
- `join()` makes the main thread wait for both workers before it prints that it finished

## How to run
1. Save the code as `Main.java` (the file in this folder).
2. Compile: `javac Main.java`
3. Run: `java Main`

## Expected output
```
Worker-1:1
Worker-2:1
Worker-2:2
Worker-1:2
Worker-2:3
Worker-1:3
Worker-2:4
Worker-1:4
Worker-2:5
Worker-1:5
Main thread completed
```

The order of the Worker-1 and Worker-2 lines can change between runs, because both threads run at the same time. "Main thread completed" always comes last because of `join()`.
