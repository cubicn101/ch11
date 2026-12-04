public class WordleGame{
	private String theWord;
	private int guesses;
	private String lastGuess;
	
	public WordleGame(String secret){
		 theWord = secret;
		 guesses = 6;
		 lastGuess = "";
	 }
	 
	 public String guess(String w){
		 if(this.isOver()){
			 return "GAME OVER!";
		 }
		 
		 String ans = "";
		 for(int i = 0; i<5; i++){
		     if(theWord.indexOf(w.substring(i,i+1)) == i){
				 ans += "G";
		     }else if (theWord.indexOf(w.substring(i,i+1))<5
		              && theWord.indexOf(w.substring(i,i+1))> -1){
				 ans += "Y";
		     }else{
				 ans +=  "-";
			 }
		 }
		   
		  this.guesses --;
		  this.lastGuess = ans;
		  return ans;	 
	 }
	 
	 public int getGuessesLeft(){
		 return this.guesses;
	 }
	 
	 public boolean isSolved(){
		 return this.lastGuess.equals("GGGGG");
	 }
	 
	 public boolean isOver(){
		 return this.getGuessesLeft() == 0 || this.isSolved();
	 }
	 
	 /*public String guess(String word){
		 if(this.isOver()){
			 return "GAME OVER";
		 }
	 } */
 }
			 
			 
		 
	 
