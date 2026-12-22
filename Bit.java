//add 2 number using buffer reader and bit manipulation
import java.io.*;
public class Bit{
	public static void main(String[] arr)
		throws IOException{
			
			BufferedReader r = new BufferedReader ( new InputStreamReader ( System.in));
			System.out.print("enter 1st number: ");
			int a= Integer.parseInt(r.readLine());
			System.out.print("enter 2nd number: ");
			int b= Integer.parseInt(r.readLine());
			while (b!=0){
				int c= a&b;
				a=a^b;
				b=c<<1;
			}
			System.out.println("sum: "+a);
	}
}