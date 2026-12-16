import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
public class Connect4 extends Application{
   private static final int Rows = 6;
   private static final int Cols = 7;
   private Circle[][] board = new Circle[Rows][Cols];
   private boolean isRedTurn = true;
   private boolean gameOver = false;
   private boolean bot = false;
   private boolean botThinking = false;
   private BorderPane pane = new BorderPane();
@Override
public void start(Stage primaryStage){
    HBox hBox = new HBox();
    hBox.setSpacing(50);
    hBox.setAlignment(Pos.CENTER);
    Button btPlayer = new Button("Player");
    btPlayer.setPrefSize(110, 45);
    Button btBot = new Button("Bot");
    btBot.setPrefSize(110, 45);
    hBox.getChildren().addAll(btPlayer, btBot);
    pane.setCenter(hBox);
    btPlayer.setOnMouseClicked(e-> {
        if (e.getButton() == MouseButton.PRIMARY){
            bot = false;
            pane.setCenter(createBoard());
        }
    });
    btBot.setOnMouseClicked(e-> {
        if (e.getButton() == MouseButton.PRIMARY){
            bot = true;
            pane.setCenter(createBoard());
        }
    });
    Scene scene = new Scene(pane, 400, 400);
    primaryStage.setTitle("Connect 4");
    primaryStage.setScene(scene);
    primaryStage.show();
}
public static void main(String[] args) {
    launch(args);
}
private StackPane createBoard(){
   Rectangle rectangle = new Rectangle(300, 300);
   rectangle.setStroke(Color.BLACK);
   rectangle.setStrokeWidth(3);
   rectangle.setFill(Color.WHITE);
   GridPane grid = new GridPane();
   grid.setAlignment(Pos.CENTER);
   grid.setHgap(8);
   grid.setVgap(8);
   for (int row = 0; row < Rows; row++){
       for (int col = 0; col < Cols; col++){
           Circle circle = new Circle(16);
           circle.setFill(Color.WHITE);
           circle.setStroke(Color.BLACK);
           final int currentCOl = col;
           circle.setOnMouseClicked(e -> {
               if (e.getButton() == MouseButton.PRIMARY){
                   dropPiece(currentCOl);
               }
           });
           board[row][col] = circle;
           grid.add(circle, col, row);
       }
   }
   StackPane layers = new StackPane();
   layers.getChildren().addAll(rectangle, grid);
   return layers;
}
private void dropPiece(int col){
    if (gameOver || botThinking) return;
   for (int row = Rows - 1; row >= 0; row--){
       if (board[row][col].getFill() == Color.WHITE){
           Color curentColor = isRedTurn ? Color.RED : Color.BLUE;
           board[row][col].setFill(curentColor);
           if (checkWin(row, col)){
            gameOver = true;
            String winnerText = isRedTurn ? "Red Wins!" : "Blue Wins!";
            Color winnerColor = isRedTurn ? Color.RED : Color.BLUE;
            showWinner(winnerText, winnerColor);
           }
           else if (boardfull()){
            gameOver = true;
            showWinner("It's a draw!", Color.BLACK);
           }
           else{
            isRedTurn = !isRedTurn;
            if (bot && !isRedTurn && !gameOver){
                botThinking = true;
                PauseTransition think = new PauseTransition(Duration.seconds(0.5));
                think.setOnFinished(e -> {
                    botThinking = false;
                    makeBotMove();
                });
                think.play();
            }
           }
           break;
       }
   }
}
private boolean checkWin(int row, int col){
    Color target = (Color) board[row][col].getFill();
    return countMatches(row, col, 0, 1, target) + countMatches(row, col, 0, -1, target) + 1 >= 4 ||
    countMatches(row, col, 1, 0, target) + countMatches(row, col, -1, 0, target) + 1 >= 4 ||
    countMatches(row, col, 1, 1, target) + countMatches(row, col, -1, -1, target) + 1 >= 4 ||
    countMatches(row, col, 1, -1, target) + countMatches(row, col, -1, 1, target) + 1 >= 4;
}
private int countMatches(int row, int col, int dRow, int dCol, Color target){
    int count = 0;
    int r = row + dRow;
    int c = col + dCol;
    while (r >= 0 && r < Rows && c >= 0 && c < Cols && board[r][c].getFill() == target){
        count++;
        r += dRow;
        c += dCol;
    }
    return count;
}
private boolean boardfull(){
    for (int col = 0; col < Cols; col++){
        if (board[0][col].getFill() == Color.WHITE){
            return false;
        }
    }
    return true;
}
private void showWinner(String message, Color color){
    Label result = new Label(message);
    result.setFont(Font.font("System", FontWeight.BOLD, 32));
    result.setTextFill(color);
    Button btPlayAgain = new Button("Play Again");
    btPlayAgain.setPrefSize(120, 45);
    btPlayAgain.setOnMouseClicked(e -> {
        if (e.getButton() == MouseButton.PRIMARY){
            gameOver = false;
            isRedTurn = true;
            pane.setCenter(createBoard());
        }
    });
    VBox endBox = new VBox(20);
    endBox.setAlignment(Pos.CENTER);
    endBox.getChildren().addAll(result, btPlayAgain);
    pane.setCenter(endBox);
}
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
private int findWinningCollumn(Color testColor){
    for (int col = 0; col < Cols; col++){
        for (int row = Rows - 1; row >= 0; row--){
            if (board[row][col].getFill() == Color.WHITE){
                board[row][col].setFill(testColor);
                boolean wins = checkWin(row, col);
                board[row][col].setFill(Color.WHITE);
                if (wins){
                    return col;
                }
                break;
            }
        }
    }
    return -1;
}
}