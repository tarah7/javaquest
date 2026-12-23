//factorial
import java.util.Scanner;

class Orial{
	public void orial(int n){
		int k=1;
		while (n>0){
			k *=n;
			n--;
		}	
	System.out.print(k);
	}
}
public class Fact{	
	public static void main(String[] arr){
		Orial b= new Orial();
		Scanner s = new Scanner(System.in);
		System.out.print("input: ");
		int a= s.nextInt();
		s.close();
		System.out.print("output: ");
		b.orial(a);
	}
}