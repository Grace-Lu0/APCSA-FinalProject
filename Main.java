// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;
public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    Film walle = new Film("WALL-E", "Andrew Stanton", 98, 1000000000);
    ArrayList<Episode> wildKratsEps = new ArrayList<Episode>();

    Episode wildKrat1 = new Episode("Mom of a Croc", 26);
    wildKratsEps.add(wildKrat1);

    Episode wildKrat2 = new Episode("Whale of a Squid", 24);
    wildKratsEps.add(wildKrat2);
    
    String[] episodeListNames = {"Donkey", "Mule", "Fish", "Shark", "Sharktank", "friendsnotfood", "dory", "martin", "chris", "ava", "Jimmy"};
    int[] episodeListTimes = {45, 65, 25, 36, 58, 37, 41, 27, 35, 42, 36};
    TVShow wildKratShow = new TVShow("Wild Kratts", "Brian Frank", 300, 200000, wildKratsEps);
    wildKratShow.addEpisode(episodeListNames, episodeListTimes);
    //Organize by name
    System.out.println("Pre-changed list - >");
    System.out.println("------------");
    wildKratShow.printEpisodes();
    System.out.println("------------");
    for(int i = 0; i < wildKratShow.getEpisodes().size(); i++){
        for(int y = 0; y < wildKratShow.getEpisodes().size(); y++){
          if(wildKratShow.getEpisodes().get(i).getName().toLowerCase().compareTo(wildKratShow.getEpisodes().get(y).getName().toLowerCase()) < 0){
            Episode temp = wildKratShow.getEpisodes().get(i);
            wildKratShow.getEpisodes().set(i, wildKratShow.getEpisodes().get(y));
            wildKratShow.getEpisodes().set(y, temp);
          }
        }

      
    }
    System.out.println();
    System.out.println("Changed List - >");
    //Find longest episode
    System.out.println("--------");
    wildKratShow.printEpisodes();
    int biggest = wildKratShow.getEpisodes().get(0).getDuration();

    for(int i = 0; i < wildKratShow.getEpisodes().size(); i++){
      if(wildKratShow.getEpisodes().get(i).getDuration() > biggest){
        biggest = wildKratShow.getEpisodes().get(i).getDuration();
      }
    }
    System.out.println("--------");
    System.out.println();
    System.out.println("Longest episode in wild krats: " + biggest);
    System.out.println();
    System.out.println("--------");
    //put a bunch of movies and tvshows in a list, if movie then change name
    System.out.println("Pre-changed list - >");
    ArrayList<Film> contentList = new ArrayList<Film>();
    contentList.add(walle);
    contentList.add(wildKratShow);
    contentList.add(new Film("when I can't think of more movie ideas", "someone", 1, 1));
    contentList.add(new TVShow("mmmmm", "yay", 1212, 23983939, new ArrayList<Episode>()));

    for(int i = 0; i < contentList.size(); i++){
      System.out.println(contentList.get(i).getName());
    }
    for(int i = 0; i < contentList.size(); i++){
      if(contentList.get(i).getClass() == Film.class){
        contentList.get(i).changeName("uh oh all the movies are now called the lego movie");
      }
    }
    System.out.println("--------");
    System.out.println();
    System.out.println("Changed List - >");
    System.out.println("-------");
    for(int i = 0; i < contentList.size(); i++){
      System.out.println(contentList.get(i).getName());
    }
    System.out.println("-------");
    System.out.println();
    
    //Adding user inputed film and tvshow objects with some funky changes and stuff

    String[] alphabet = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"};
    boolean userContinue = true;
    while(userContinue){

      System.out.println("Would you like to add a movie or tv show? (movie/tv show)");

      String userInput = input.nextLine();
      System.out.println();
      
      if (userInput.equals("stop")) {
        userContinue = false;
      } else if(userInput.equals("movie")){            
      System.out.println("What is the name of the movie?");
      String name = input.nextLine();
      System.out.println("Name is:" + name);
      System.out.println();
      System.out.println("random director is generating. . .");
      int randomLength = (int)(Math.random() * 12) + 1;
      String director = "";
      for(int i = 0; i < randomLength; i++){
        if(i % 2 == 0){
          director += alphabet[(int)(Math.random() * 26)].toLowerCase();
          } else {
            director += alphabet[(int)(Math.random() * 26)];

          }
        }
      System.out.println("Director name is:" + director);
      System.out.println();
      System.out.println("Type -stop- to stop timer to record time of movie");
      long start2 = System.currentTimeMillis();
      String userInput2 = input.nextLine();
      long end2 = System.currentTimeMillis();    
      System.out.println("Elapsed Time in minutes: "+ (end2-start2)/60000);

      System.out.println();

      System.out.println("How much money did the movie make?");
      int moneyMade = input.nextInt();
      System.out.println("Money made is:" + moneyMade);
      input.nextLine();
      System.out.println();
      
      contentList.add(new Film(name, director, (int)(end2-start2)/60000, moneyMade));
      }
      else if (userInput.equals("tv show")){
        System.out.println("What is the name of the tv show?");
        String name = input.nextLine();
        System.out.println("Name is:" + name);
        System.out.println();
        System.out.println("random director is generating. . .");
        int randomLength = (int)(Math.random() * 12) + 1;
        String director = "";
        for(int i = 0; i < randomLength; i++){
          if(i % 2 == 0){
            director += alphabet[(int)(Math.random() * 26)].toLowerCase();
            } else {
              director += alphabet[(int)(Math.random() * 26)];

            }
          }
        System.out.println("Director name is:" + director);
        System.out.println();
        System.out.println("Type -stop- to stop timer to record time of tv show");
        long start2 = System.currentTimeMillis();
        String userInput2 = input.nextLine();
        long end2 = System.currentTimeMillis();    
        System.out.println("Elapsed Time in minutes: "+ (end2-start2)/60000);

        System.out.println();

        System.out.println("How much money did the tv show make?");
        int moneyMade = input.nextInt();
        System.out.println("Money made is:" + moneyMade);
        System.out.println();
        System.out.println("How many episodes does the show have?");
        int episodes = input.nextInt();

        ArrayList<Episode> temp = new ArrayList<Episode>();
        for(int i = 0; i < episodes; i++){
          System.out.println("What is the name of the episode?");
          String userEpisode = input.nextLine();
          System.out.println("Name is:" + userEpisode);
          input.nextLine();
          System.out.println("enter a duration: ");
          int duration = input.nextInt();
          temp.add(new Episode(userEpisode, duration));
        }
        input.nextLine();
        contentList.add(new TVShow(name, director, (int)(end2-start2)/60000, moneyMade, temp));
        
      
      } else {
        System.out.println("invalid input");
      }
      
       } 
    


    System.out.println("------------");
    System.out.println("What's your favorite movie?");
    String userFav = input.nextLine();
    boolean inList = false;
    for(int i = 0; i < contentList.size(); i++){
      if(userFav.equals(contentList.get(i).getName())){
        System.out.println("Wow its already in the list");
        i = contentList.size();
        inList = true;
      }
    }

    if(!inList){
      System.out.println("you should add smth to the list");
    }

    ArrayList<Film> newList = new ArrayList<Film>();
    for(int i = 0; i < contentList.size(); i++){
      if(contentList.get(i).getName().contains("a")){
        newList.add(contentList.get(i));
        contentList.remove(contentList.get(i));
        i--;
      }
    }
    for(int i = 0; i < newList.size(); i++){
      contentList.add(newList.get(i));
    }
    

    //BEGINNING OF TIC TAC TOE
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

    dog myFish = new dog("Fish", 1, false); //A dog named fish
    boolean isGoing = true;
    int counter = 0;
    while(isGoing){
      int random = (int) (Math.random() * 10);
      
      if(random > 7){
        for(int i = 0; i < random/2; i ++){
          myFish.changeHunger();
        }
        if(myFish.getHunger() < 0){
          myFish.zeroHunger();
        }
      } else {
        for(int i = 0; i < random/2; i ++){
          myFish.feed();
        }
        
      }

      if(myFish.getSize() > 5){
         isGoing = false;
      }
      System.out.println();
      System.out.println("Day " + counter);
      System.out.println("My dog's hunger is " + myFish.getHunger());
      System.out.println("My dog's size is " + myFish.getSize());
      counter++;

    }


    
  }


}

/*Main class called movie and subclass called show 
movie has instance variables of watch time, name, director, how much money it made
show has instance variables of a list that has episode objects
class called episodes - name and duration
organize alphabetically?
organize based on money?
on watch time?
on name?
finding the longest movie/show?
move everthing to right to add in one more episode
*/