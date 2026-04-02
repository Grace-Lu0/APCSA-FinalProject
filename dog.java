public class dog{
  private String name;
  private int size;
  private boolean hasFed;
  private int hunger;

  public dog(String name, int size, boolean hasFed){
    this.name = name;
    this.size = size;
    this.hasFed = hasFed;
    if(hasFed){
      hunger = 0;
    } else {
      hunger = 10;
    }
  }

  public String getName(){
    return name;
  }

  public int getSize(){
    return size;
  }

  public boolean getHasFed(){
    return hasFed;
  }

  public int getHunger(){
    return hunger;
  }

  public void zeroHunger(){
    hunger = 0;
  }
  public void changeHunger(){
    hunger += 1;
  }

  public void feed(){
    hunger = hunger % 10 + 1;
    if(hunger == 10){
      hasFed = true;
      hunger = 0;
      size += 1;
    }
  }

  
}