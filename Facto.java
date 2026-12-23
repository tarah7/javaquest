//recursive factorial
import java.util.Scanner;
public class Facto{
	static int orial(int n){
		if(n==0){
			return 1;
		}	
	return n * orial(n-1);
	}	
	public static void main(String[] arr){
		Scanner s = new Scanner(System.in);
		System.out.print("input: ");
		int a= s.nextInt();
		s.close();
		System.out.print("output: "+
		orial(a));
	}
}