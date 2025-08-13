import kareltherobot.*;

public class Main implements Directions{
  public static void main(String[] args) {
    World.setVisible(true);// allows us to see the run
    World.setDelay(2);
    int size = 7;
    World.setSize(15,15);
    // The line below creates a Robot that we will refer to as r.  
    // Find out what the numbers and direction do!
    
    Robot r = new Robot(8,8-size,East,100);
		Robot t = new Robot(8,8-size,East,100);
    Robot a = new Robot(8,size+8,West,100);
    Robot x = new Robot (8,size+8,West,100);
    // examples of commands you can invoke on a Robot
    

    r.putBeeper();
    for (int i=0; i < size; i++){
    r.move();
    r.turnLeft();
    r.move();
    r.putBeeper();
    r.turnLeft();
    r.turnLeft();
    r.turnLeft();
    }
    r.move();



    t.putBeeper();
    for (int i=0; i < size; i++){
    t.move(); 
    t.turnLeft();
    t.turnLeft();
    t.turnLeft();
    t.move();
    t.putBeeper();
    t.turnLeft();
    }
    t.move();



    a.putBeeper();
    for (int i=0; i < size; i++){
    a.move();
    a.turnLeft();
    a.turnLeft();
    a.turnLeft();
    a.move();
    a.putBeeper();
    a.turnLeft();
    }
    a.move();



    x.putBeeper();
    for (int i=0; i < size; i++){
    x.move();
    x.turnLeft();
    x.move();
    x.putBeeper();
    x.turnLeft();
    x.turnLeft();
    x.turnLeft();
    }
    x.move();





  }
}