public class DiceLab{
	public static void main(String[] args){
		Die d1 = new Die(6);
		Die d2 = new Die(6);
		double count = 0.0;
		for(int i=0;  i< 1000; i++){
			if(d1.roll() + d2.roll() == 7){
				count++;
			}
		}
		double rate = (count/ 1000.0) * 100; 
		System.out.println(rate +"%");
		
		Die y1 = new Die(6);
		Die y2 = new Die(6);
		Die y3 = new Die(6);
		Die y4 = new Die(6);
		Die y5 = new Die(6);
		
		int ans = 0;
		boolean condition = true;
		while (condition) {

           y1.roll();
           y2.roll();
           y3.roll();
           y4.roll();
           y5.roll();

               ans++;

      if (y1.getValue() == y2.getValue() &&
          y1.getValue() == y3.getValue() &&
          y1.getValue() == y4.getValue() &&
          y1.getValue() == y5.getValue()) {
              condition = false;
           
    }
}
		System.out.println(ans + "times");
		
		Die d20 = new Die(20);
		Die D1 = new Die(6);
		Die D2 = new Die(6);
		
		int c20 = 0, c2d6 = 0;
		for(int i=0; i<10000; i++){
			
			if(d20.roll() >=15){
				c20++;
			}
			
			if(D1.roll() + D2.roll() >=9){
				c2d6++;
			}
		}
		
		System.out.println("For d20, " + c20);
		System.out.println("For 2d6, " + c2d6);
	//"Is rolling 15 or more on a d20 more likely 
	//than getting 9 or more with two six-sided dice?"
	
	// No.
	
	}
}

