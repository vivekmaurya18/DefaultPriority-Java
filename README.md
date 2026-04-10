# Thread Priority Demo (Default)

## Description
This is a simple Java program that demonstrates the default priority of threads.

The program:
- Displays the default priority of the main thread
- Creates a new thread
- Shows that the new thread also has the default priority

## How to Run
1. Save the file as ThreadPriorityDemo.java
2. Compile:
   javac ThreadPriorityDemo.java
3. Run:
   java ThreadPriorityDemo

## Output
5
5

## Explanation
- By default, every thread in Java has priority 5
- The main thread priority is 5
- A newly created thread inherits the same default priority (5)
