public class VirtualPet{
   private int hunger;
   private int happiness;
   private String name;
   
   public VirtualPet(String name){
      hunger = 5;
      happiness = 5;
   }
   
   public VirtualPet(String name, int hunger, int happiness){
	   this hunger = hunger;
	   this happiness = happiness;
	   this name = name;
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
	   if(getHunger()<=3){
		   hunger=0;
		   

}
