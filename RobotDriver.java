public class RobotDriver{
    
    public static void main(String[] args) {
    
    Robot r = new Robot("Bolt", 2, 3);
    r.forward(4);
    r.turnRight();
    r.forward(3);
    r.turnRight();
    r.turnRight();
    r.turnRight();
    System.out.println(r);
    r.turnLeft();
    r.forward(10);
    Robot s = new Robot("Volt", 0, 0);
    System.out.println(r);
    System.out.println(r.distanceTo(s));
    System.out.println(r.getDistanceTravelled());

/* r at (5,7) facing N
   r at (-5,7) facing W
   12
   17
*/

      Robot b2 = new Robot("2b", 0, 0);
      Robot OldB2 = new Robot("2b", 0, 0);
   
      for(int i = 0; i< 4; i ++){
          b2.forward(5);
          b2.turnRight();
          
      }
      
      System.out.println(b2);
      System.out.println(b2.getDistanceTravelled());
      System.out.println(b2.sameSpot(OldB2));
      
        Robot a = new Robot("A", 1, 1);
        Robot check = new Robot("check", -4, 7);
        RobotDriver.moveTo(a,-4, 7);
        System.out.println(a.sameSpot(check));
        RobotDriver.moveTo(a, 0, 0);
        System.out.println(a.sameSpot(OldB2));
        
        int i=0;
        Robot B2d = new Robot("B", 0, 0);
        Robot home = new Robot("Home", 0, 0);
        while (B2d.distanceTo(home) <= 20) {
            B2d.forward(i);
            B2d.turnRight();
            i++;
        }
        System.out.println(B2d);
    }
     
    public static void moveTo(Robot r, int targetX, int targetY){
        int currentX = r.getX();
        int currentY = r.getY();
        
        int xtraveled = Math.abs(targetX - currentX );
        int ytraveled = Math.abs(targetY - currentY );
        
        while (!r.getHeading().equals("N")) {
           r.turnRight();
           }
        
        if(targetX - currentX < 0){
            
            r.turnLeft();
            r.forward(xtraveled);
        }else{
            r.turnRight();
            r.forward(xtraveled);
        }
        
        while (!r.getHeading().equals("N")) {
           r.turnRight();
           }
        if(targetY - currentY < 0){
            r.turnLeft();
            r.turnLeft();
            r.forward(ytraveled);
            
        }else{
             r.forward(ytraveled);
        }
        
           
        }
        
        
    }
    
    
    
