# Project Title

## Synopsis
This is a single or 2 player game. You can either play with a friend or against a bot.

## Motivation
I wanted this to push my knowledge of what I've learned duing my class. This program uses JavaFX.

## How to Run
Explain what files are needed to run and which file to run. It is also helpful to include a screenshot of the program running. Make sure image is in your repository.
You just need the Connect4.java file to run this. It will give you the option to pick who you play against which is either player or bot.
[Image Caption](image.png)

## Code Example
This part of my code will show how the bot will decide it's move.
```
private void makeBotMove(){
    int winCol = findWinningCollumn(Color.YELLOW);
    if (winCol != -1){
        dropPiece(winCol);
        return;
    }
    int blockCol = findWinningCollumn(Color.RED);
    if (blockCol != -1){
        dropPiece(blockCol);
        return;
    }
    if (board[0][Cols / 2].getFill() == Color.WHITE && Math.random() < 0.6){
        dropPiece(Cols / 2);
        return;
    }
    int botCol = (int) (Math.random() * Cols);
    while (board[0][botCol].getFill() != Color.WHITE){
        botCol = (int) (Math.random() * Cols);
    }
    dropPiece(botCol);
}
```

## Tests
Describe and show how to run the tests with code examples. State that you are using JUnit4 to test.

## Contributors
Let people know how they can dive into the project, include important links to things like issue trackers, irc, twitter accounts if applicable.
Also list any one who has already contributed to the project.
