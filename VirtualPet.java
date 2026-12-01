public class VirtualPet{
   private int hunger;
   private int happiness;
   private String name;
   
   public VirtualPet(String name){
	  this.name = name;
      hunger = 5;
      happiness = 5;
   }
   
   public VirtualPet(String name, int hunger, int happiness){
	    this.hunger = hunger;
	    this.happiness = happiness;
	    this.name = name;
   }
   
   public String getName(){
	   return name;
   }
   
   public int getHunger(){
	   return hunger;
   }
   
   public int getHappiness(){
	   return happiness;
   }
   
   public void feed(){
	   if(hunger<=3){
		   hunger = 0;
	   }else{
		   hunger = hunger - 3;
	   }
   }
    
    public void play(){
		if(happiness>8){
			happiness = 10;
		}else{
			happiness = happiness + 2;
		}
		
		if(hunger >9){
			hunger = 10;
		}else{
			hunger++;
		}
    }
    
    public boolean isHappy(){
		return happiness>=7 && hunger<=4;
	}
	
	public String toString(){
		return name + "(hunger " +hunger 
		+ " happiness"+ happiness +")";
	}
}
