public class Hero{
	private String name;
	private int maxHp;
	private int power;
	private int hp;
	private static int heroCount;
	//
	public Hero(String name, int maxHp, int power){
		this.name = name;
		this.maxHp = maxHp;
		this.hp = maxHp;
		this.power = power;
		this.heroCount ++;
	}
	
	public String getName(){
		return name;
	}
	
	public int getHp(){
		return hp;
	}
	
	public int getPower(){
		return power;
	}
	
	public static int getHeroCount(){
		return heroCount;
	}
	
	public boolean isDefeated(){
		return this.hp == 0;
	}
	
	public void takeDamage(int amount){
		if(amount >= this.getHp()){
			hp = 0;
		}else{
			hp = this.getHp() - amount;
		}
	}
	
    public void heal(int amount){
        if(this.isDefeated()){
          
        }else if ( hp+amount > maxHp){
           hp = maxHp;
        }else{
			hp = hp + amount;
		}
			
     }
	
	public boolean attack(Hero target){
		if(this == target){
			return false;
		}else if(target.isDefeated() || this.isDefeated()){
			return false;
		}else{
			target.takeDamage(this.power);
			return true;
		}
    // this == target // .equals();	
	//this.getHp()
	//this.hp;
     }
     
     public String toString(){
		 if(this.isDefeated()){
			  return this.name + "[DEFEATED] LLL";
		  }else{
			  
			   return this.name + " [Hp " + this.hp + "/"
	                          + this.maxHp +" ]";
		  }
	  }
     
}
