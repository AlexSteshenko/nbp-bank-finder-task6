# NBP Bank Finder (Task 6)

A Java console application that identifies a Polish bank based on the first three digits entered by the user by fetching and parsing the official National Bank of Poland (NBP) directory.

## Data Source
- URL: `https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt`

## How It Works
1. Prompts the user to enter the first three digits of a bank number.
2. Connects to the official NBP text file stream using `Cp1250` encoding.
3. Extracts the **abbreviated bank number** and **bank name**.
4. Displays the matching bank information to the user.

## How to Run
```bash
javac -encoding UTF-8 src/Main.java
java -cp src Main
```
