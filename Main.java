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
    contentList.add(new Film("Oppenheimer", "Christoher Nolan", 1, 1));
    contentList.add(new TVShow("Odd Squad", "PBS", 1212, 23983939, new ArrayList<Episode>()));

    for(int i = 0; i < contentList.size(); i++){
      System.out.println(contentList.get(i).getName());
    }
    for(int i = 0; i < contentList.size(); i++){
      if(contentList.get(i).getClass() == Film.class){
        contentList.get(i).changeName("All the movies are now called the Lego Movie");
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
    
    //Adding user inputed film and tvshow objects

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
        System.out.println("It is already in the list");
        i = contentList.size();
        inList = true;
      }
    }

    if(!inList){
      System.out.println("Add a movie to the list:");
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
    

  }

}

