import java.util.Scanner;
public class Io{
	public static void main(String[] ar){
		Scanner s = new Scanner(System.in);
		System.out.println("enter 1st number");
		int a= s.nextInt();
		System.out.println("enter 2nd number");
		int b= s.nextInt();
		System.out.println("sum:" +(a+b));
	}
}