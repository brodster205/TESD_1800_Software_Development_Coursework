# Project Title

## Synopsis
This is a single or 2 player game. You can either play with a friend or against a bot.

## Motivation
I wanted this to push my knowledge of what I've learned duing my class. This program uses JavaFX.

## How to Run
You just need the Connect4.java file to run this. It will give you the option to pick who you play against which is either player or bot.

<img width="349" height="349" alt="Board screenshot" src="https://github.com/user-attachments/assets/e44f75fe-6019-4188-a223-b90a8d208632" />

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

## Contributors
I am the only one to work on this project.
