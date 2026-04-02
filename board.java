import java.util.Scanner;

public class board{
  private int[][] boardlayout = {{0, 0, 0}, {0, 0, 0}, {0, 0, 0}};

  public void changeEntry(int entry){
    Scanner input = new Scanner(System.in);
    System.out.println("Player " + entry + " enter a row");
    int currRow = input.nextInt();
    System.out.println("Player " + entry + " enter a column");
    int currCol = input.nextInt();
    if(boardlayout[currRow][currCol] == 1 || boardlayout[currRow][currCol] == 2){
      System.out.println("This spot is already taken");
      changeEntry(entry);
    } else {
      boardlayout[currRow][currCol] = entry;
    }
  }
  public int[][] getBoard(){
    return boardlayout;
  }

  public int checkWin(){
    for(int i = 0; i < boardlayout.length; i++){
      if(boardlayout[i][0] == boardlayout[i][1] && boardlayout[i][1] == boardlayout[i][2] && boardlayout[i][0] == 1){
        return 1;
      } else if(boardlayout[i][0] == boardlayout[i][1] && boardlayout[i][1] == boardlayout[i][2] && boardlayout[i][0] == 2){
        return 2;
      }
    }

    for(int i = 0; i < boardlayout[0].length; i++){
      if(boardlayout[0][i] == boardlayout[1][i] && boardlayout[1][i] == boardlayout[2][i] && boardlayout[0][i] == 1){
        return 1;
      } else if (boardlayout[0][i] == boardlayout[1][i] && boardlayout[1][i] == boardlayout[2][i] && boardlayout[0][i] == 2){
        return 2;
      }
    }

    if(boardlayout[0][0] == boardlayout[1][1] && boardlayout[1][1] == boardlayout[2][2] && boardlayout[0][0] == 1){
      return 1;
    } else if (boardlayout[0][0] == boardlayout[1][1] && boardlayout[1][1] == boardlayout[2][2] && boardlayout[0][0] == 2){
      return 2;
    }

    if(boardlayout[0][2] == boardlayout[1][1] && boardlayout[1][1] == boardlayout[2][0] && boardlayout[0][2] == 1){
      return 1;
    } else if (boardlayout[0][2] == boardlayout[1][1] && boardlayout[1][1] == boardlayout[2][0] && boardlayout[0][2] == 2){
      return 2;
    }


    return 0;
  }
  
  public void printBoard(){
    for(int row = 0; row < boardlayout.length; row++){
      for(int column = 0; column < boardlayout[row].length; column++){
        System.out.print(boardlayout[row][column]);
      }
      System.out.println();
    }
  }
  
}