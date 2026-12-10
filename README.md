# Java Number Guessing Game

A single-player guessing game that runs in the terminal. You pick a difficulty and a range of numbers. The game picks a secret number in that range, and you try to guess it before you run out of guesses.

I wrote this code for a class project. This README was written by Claude (an AI assistant).

## How it works

- **Difficulty:** Easy gives you 20 guesses, Medium 10 and Hard 5.
- **Range:** you choose a minimum and a maximum. The minimum can't be negative, and the maximum has to be bigger than the minimum.
- **Guessing:** after each guess the game tells you "Too Low" or "Too High".
- **Bad input:** typing something that isn't a number gets an error message. A non-number guess still uses up one of your guesses.
- **Play again:** type `Y` at the end to play another round.

## How to run it

From this folder:

```
javac -d bin src/Project1.java
java -cp bin Project1
```

## Files

- `src/Project1.java`: the whole game
