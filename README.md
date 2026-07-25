# BullsAndCows
Bulls and Cows is a classic code‑breaking logic game where a player tries to guess a secret code using deduction and feedback. This project recreates the original game and then extends it into a fully customizable, more challenging version.

✔ Classic Gameplay
The computer generates a secret code with unique symbols.

The player makes guesses.

After each guess, the game reports:

Bulls — correct symbol in the correct position

Cows — correct symbol in the wrong position

The game continues until the code is fully guessed.

✔ Advanced Secret Code Generation
Supports up to 36 symbols:

Digits: 0–9

Letters: a–z

Player chooses:

The length of the secret code

The number of possible symbols

Secret code uses unique symbols only.

✔ Input Validation & Error Handling
The program gracefully handles invalid input, including:

Non‑numeric values for length or symbol count

Impossible configurations (e.g., length > symbols)

Symbol count greater than 36

Invalid guess characters

Incorrect guess length

When an error occurs, the program prints a clear message and exits.

✔ Masked Secret Code Preview
Before the game starts, the program prints:

A masked version of the secret code (e.g., ****)

The exact symbol range used (e.g., 0-9, a-f)

✔ Fully Playable Game Loop
Turn counter

Continuous guessing

Bulls & cows grading

Victory message when solved

I also learned how to expand a simple game into a more flexible and configurable system while keeping the logic clear and maintainable.
