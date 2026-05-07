package smurfs;

public class LeetCode {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LeetCode lc = new LeetCode();
		//for method overloading
		lc.createVideo(23);
		lc.createVideo("Madhu");
		
		
		
		}
		
	public void createVideo(int a){
		System.out.println("Hello World!! "+ a);}
	
	public void createVideo(String mn){
		System.out.println("Hello World!! "+ mn);}   //method overloading
	
	private boolean delete_video(){
		System.out.println("deleted");
		return true;

	}

}
