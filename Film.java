// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.util.ArrayList;
public class Film {
  private String name;
  private String director;
  private int watchTime;
  private int moneyMade;

  public Film(String name, String director, int watchTime, int moneyMade){
    this.name = name;
    this.director = director;
    this.watchTime = watchTime;
    this.moneyMade = moneyMade;
  }

  public String getName(){
    return name;
  }
  public void changeName(String name){
    this.name = name;
  }

  public String getDirector(){
    return director;
  }
  public int getWatchTime(){
    return watchTime;
  }

  public int getMoneyMade(){
    return moneyMade;
  }
}

/*main class called movie and subclass called show 



organize alphabetically?
organize based on money?
on watch time?
on name?
finding the longest movie/show?
move everthing to right to add in one more episode


*/