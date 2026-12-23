//recursive factorial
import java.util.Scanner;
public class Factor{
	static int orial(int n){
		return (n==1 || n==0) ?1 :n * orial(n-1);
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