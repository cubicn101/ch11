public class Elevator{
   private int floor;
   private int floorsTravelled;
   private int topfloor;
   
   public Elevator(int topFloor){
      floor = 1;
      floorsTravelled = 0;
      this.topfloor = topFloor;
  }
  
   public int getCurrentFloor(){
	  return floor;
  }
  
   public int getFloorsTravelled(){
	  return floorsTravelled;
  }
  
   public boolean goTo(int fr){
	  if(fr > topfloor || fr <1 ){
		  return false;
	  }else if (fr == floor){
		  return false;
	  }else{
		  floorsTravelled += Math.abs(fr - floor);
		  floor = fr;
		  // order of the code matters
		  return true;
	  }
  }
  /*
   public void setFR(int f){
	  floor = f;
   }
   
   public void setTOP(int f){
	   topfloor = f;
   }
   */
   
   public String toString(){
	   return "Floor " + floor + " of " + topfloor;
   }
    
}
