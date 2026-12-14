# Java Tic-Tac-Toe

A lightweight, terminal-based two-player Tic-Tac-Toe game written in standard Java with zero external dependencies.

## Features

- **Two-Player Local Gameplay:** Alternating turns between Player `X` and Player `O`.
- **Numbered Grid Mapping:** Displays numbers `1–9` in open cells so players can quickly choose positions without entering row/column coordinates.
- **Input Validation:** Safely handles out-of-range numbers, already-occupied cells, and non-numeric inputs without crashing.
- **Automatic Win & Tie Detection:** Checks all 8 winning lines (rows, columns, and diagonals) after every move and detects draws automatically after 9 turns.

## Prerequisites

- **Java Development Kit (JDK) 8 or higher** installed on your system.

## Getting Started

1. **Save the code** into a file named `TicTacToe.java` (the filename must match the public class name).
2. **Open your terminal** or command prompt and navigate to the project directory.
3. **Compile the source code:**

   ```bash
   javac TicTacToe.java
