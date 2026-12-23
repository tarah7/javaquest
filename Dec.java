//decimal to binary
import java.util.Scanner;

class Tobin{
	public void decToBin(int n){
		for ( int i=31; i>=0; i--){
			int k=n>>i;
			if ( (k&1) >0){
				System.out.print("1");
			}
			else{
				System.out.print("0");
			}
		}
	}
}
public class Dec{	
	public static void main(String[] arr){
		Tobin b= new Tobin();
		Scanner s = new Scanner(System.in);
		System.out.print("input: ");
		int a= s.nextInt();
		s.close();
		System.out.print("output: ");
		b.decToBin(a);
	}
}