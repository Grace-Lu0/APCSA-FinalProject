// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;
public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    //Beginning of Tic Tac Toe
    board mainBoard = new board();
    System.out.println("Welcome to Tic Tac Toe remake! and we're gonna call it Zero One Two");
    System.out.println("Player 1 - 1");
    System.out.println("Player 2 - 2");
    System.out.println("------------");
    mainBoard.printBoard();
    System.out.println("------------");
    boolean endGame = false;
    int turn = 1;
    
    while(!endGame){
      System.out.println("Here is the current board");
      mainBoard.printBoard();
      
      System.out.println();
      mainBoard.changeEntry(turn);
      turn = turn % 2 + 1;
      mainBoard.printBoard();
      if(mainBoard.checkWin() == 1){
        System.out.println("Player 1 WON!");
        endGame = true;

      } else if (mainBoard.checkWin() == 2){
        System.out.println("Player 2 WON!");
        endGame = true;
      }
      int counter = 0;
      for(int[] row : mainBoard.getBoard()){
        for(int column : row){
          if(column == 0){
            counter++;
          }
        }
        
      }

      if(counter == 0){
        endGame = true;
      }
    }
   
  }

}