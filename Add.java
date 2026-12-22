//add 2 number using buffer reader
import java.io.*;
public class Add{
	public static void main(String[] arr)
		throws IOException{
			
			BufferedReader r = new BufferedReader ( new InputStreamReader ( System.in));
			System.out.print("enter 1st number: ");
			int a= Integer.parseInt(r.readLine());
			System.out.print("enter 2nd number: ");
			int b= Integer.parseInt(r.readLine());
			System.out.println("sum= "+(a+b));
	}
}