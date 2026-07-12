# simple_number_guessing_game
Following my internship with Codveda Technologies, I am tasked to create a simple number guessing game using Java. I will develop a number guessing game where the program generates a random number, and the user has to guess it. I will need to use Java's random class to generate a random number as well as give feedback to the user.

---

A console-based Java game where you guess a random number between 1 and 100 with 10 lives.

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8+

### Compile & Run
```bash
javac -d bin src/simple_number_guessing_game/numberGuessingGame.java
java -cp bin simple_number_guessing_game.numberGuessingGame
```

### Or open in Eclipse
File > Import > General > Existing Projects into Workspace, then select the project folder.

## How to Play

- The program picks a random number between **1 and 100**.
- You have **10 lives** to guess it.
- After each guess you'll be told **"Too high!"**, **"Too low!"**, or **"Congratulations! You win!"**.
- Invalid input (non-numbers or out-of-range guesses) won't cost a life.
- If you run out of lives, the correct number is revealed.

## Built With

- Java (standard library only — no external dependencies)
