public class Duration{
	private int hours;
	private int minutes;
	private int seconds;
	
	public Duration(int hours, int minutes, int seconds){
		int total = hours*3600 + minutes*60+ seconds;
		this.hours = total/3600;
		this.minutes = (total%3600) / 60;
		this.seconds = (total%3600) % 60;
	}
	
	public Duration(int totalSeconds){
		hours = totalSeconds/3600;
		minutes = (totalSeconds%3600) / 60;
		seconds = (totalSeconds%3600) % 60;
	}
	
	public int getHours(){
		return hours;
	}
	
	public int getMinutes(){
		return minutes;
	}
	
	public int getSeconds(){
		return seconds;
	}
	
	public int getTotalSeconds(){
	    int s = hours*3600 + minutes*60+ seconds;
		return s;
	}
	
	public Duration add(Duration other){
		int total = this.getTotalSeconds() + other.getTotalSeconds();
		Duration d = new Duration(total);
		return d;
	}
	
	public void increment(int secs){
		int s = secs + this.getTotalSeconds();
		this.hours = s / 3600;
        this.minutes = (s % 3600) / 60;
        this.seconds = s % 60;
	}
	//d.increment(2);
	
	// (access) (static) return-type name (param)
	
	public boolean equals(Duration other){
		return this.getTotalSeconds() == other.getTotalSeconds();
	}
	
	private static String twoDigi(int n) {
		if(n >= 10){
			return "" + n ;
		}else{
			return "0" + n ;
		}
	}
	
	public String toString(){
		return getHours() +":" +
		       twoDigi(getMinutes()) + ":" +
		       twoDigi(getSeconds());
    }
    
}
		   
