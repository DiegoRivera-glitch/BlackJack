# BlackJack

A console-based Blackjack game written in Java. The program uses a weighted array to simulate a die and deal card values, starts the player with **$100**, and lets them play against the house.

## How It Works

- Card values are drawn using a weighted array containing 2–11.
- The player starts with two cards.
- The house starts with one visible card and draws until reaching 17 or more.
- The goal is to have a hand closer to 21 than the house without exceeding 21.
- Wagers are deducted or added based on the outcome of each round.

## Project Structure

- `BlackJack.java` — manages player cards, hit/stand actions, scoring, and round outcomes.
- `BlackJackDemo.java` — contains the interactive console entry point and game loop.
- `House.java` — manages the house's cards and automatic drawing behavior.
- `Wager.java` — manages the player's available funds and bets.

## Requirements

- Java Development Kit (JDK) 8 or later

## Compile and Run

From the directory containing the Java source files:

```bash
javac *.java
java lab_CPEN358.BlackJackDemo
```

## Gameplay

1. Enter a wager for the round.
2. Choose **Hit** to draw another card or **Stand** to keep the current hand.
3. The round ends when the player busts, stands, or the house busts.
4. Choose **Si** to continue or **No** to exit.

The game ends when the player runs out of money or chooses to stop playing.

## Contributors

This was a group project for a Java OOP class
