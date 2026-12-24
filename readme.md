# QueueDesk

A lightweight support ticket management application built using core Java.

## Objective

Understand Java collections, FIFO queue operations, Git and incremental application development without external dependencies.

## Features

- Add support tickets to a queue.
- Resolve tickets in FIFO order.
- Display pending tickets.

## Technical choices

- Queue: Defines FIFO operations when used with ArrayDeque.
- ArrayDeque: Provides efficient insertion and removal.
- String: Keeps the initial ticket representation simple.
- Core Java: Avoids unnecessary external dependencies.

## Run the application

```bash
javac Main.java
java Main
```

## Sample tickets

- TKT-001: Login issue
- TKT-002: Payment failed
- TKT-003: Account blocked
