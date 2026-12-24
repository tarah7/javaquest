//vowel or consonant
import java.util.Scanner;
public class Vc{	
	public static void main(String[] arr){
		Scanner s = new Scanner(System.in);
		System.out.print("input: ");
		char a= s.next().charAt(0);
		s.close();
		if ( a=='a' || a=='A' || a=='e' || a=='E' || a=='i' || a=='I' || a=='o' || a=='O' || a=='u' || a=='U' ){
			System.out.println("output: vowel");
		}
		else{
			System.out.println("output: consonant");
		}
	}
}