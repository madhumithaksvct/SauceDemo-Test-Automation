package smurfs;

public class Youtuber {
	
	public Youtuber(int c){
		this.c = c;
	}  //this is created constructor value given inside static 
	
	int c;  //instance/global variable

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Youtuber yt = new Youtuber(70);
		yt.addnum(10, 20);
		Youtuber yt1 = new Youtuber(56);
		yt1.addnum(10, 20);
		

	}
	
	void addnum(int a, int b) {
		           //local variable
		System.out.println(a+b+c);
	}

}
