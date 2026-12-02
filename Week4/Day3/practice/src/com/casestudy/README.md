# Printer Buffer Case Study

## Problem

Two people send large print jobs to the same printer. The printer waits until
it receives a complete file before printing it. The shared buffer can hold two
halves of a file. Each person fills one half, then needs the other half to
finish sending their file. Since each person's remaining space is occupied by
the other person's job, neither file can be completed.


## Initial Prompt
```
In src/com/casestudy/deadlock create a beginner-friendly case study example for deadlock on a shared resource. Use the following problem space to demonstrate deadlock:


Two people send large print jobs at the same time to a printer that waits for a full
file before printing. Each job fills half the buffer, and neither can finish receiving its file because the remaining space is held by the other

Ensure that the program's output clearly demonstrates the deadlock. Don't use any advanced language features that a java beginner wouldn't use.

After creating the deadlocked application, copy the application into `src/com/casestudy/producerconsumer` and correct the deadlock so that it functions properly. The output should resemble the following:

The expected output for the program is as follows:


Producer produced: 1
Consumer consumed: 1
Producer produced: 2
Consumer consumed: 2
.
.
.


The output should be adapted to the problem space and does not have to be exactly as shown, but should clearly show the interaction between the parties. Ensure both programs use multithreading via `implements Runnable`. When finished, create a README.md in `src/com/casestudy` describing the problem space and the differing approaches to the code.
```

## Shared printer buffer

Both examples use `com.casestudy.producerconsumer.PrinterBuffer`, which stores
pages in a bounded `ArrayList<Integer>`. Its synchronized methods wait when the
buffer is full or empty.

## Deadlock example

Run `com.casestudy.deadlock.DeadlockExample`. Alice and Bob are `Runnable`
print jobs sharing a two-page buffer. Each adds one page, filling half the
buffer. Both then try to add another page, but the printer has not removed
either page, so both jobs wait for space. The program prints a deadlock
explanation; the blocked print-job threads then keep it running.

## Producer-consumer solution

Run `com.casestudy.producerconsumer.ProducerConsumerExample`. A producer sends
pages to the same buffer, configured to hold one page, while a consumer prints
them. The producer waits while the buffer is full, and the consumer waits while
it is empty. Adding or removing a page notifies the other side. Both are
created as `Runnable` lambdas in `main`, and the example finishes after printing
ten pages. The separate `Producer.java` and `Consumer.java` implementations are
retained as examples of named `Runnable` classes.
