//using buffer reader
import java.io.*;
public class Bfr{
	public static void main(String[] a)
		throws IOException{
			BufferedReader r= new BufferedReader(new InputStreamReader(System.in));
			System.out.print("enter a number: ");
			int b =Integer.parseInt(r.readLine());
			System.out.println("entered number = "+b);
	}
}