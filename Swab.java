//swap using bit manpulation
import java.io.*;
public class Swab{
	public static void main(String[] arr)
		throws IOException{
			
			BufferedReader r = new BufferedReader ( new InputStreamReader ( System.in));
			System.out.print("a: ");
			int a= Integer.parseInt(r.readLine());
			System.out.print("b: ");
			int b= Integer.parseInt(r.readLine());
			a= a^b;
			b=a^b;
			a=a^b;
			System.out.printf("a= %d  b= %d",a,b);
	}
}