//decimal to binary
import java.util.Scanner;

public class Bin{
	public static void decToBin(int n){
		int[] Num = new int[1000];
		int i=0;
		while (n>0){
			Num[i]= n%2;
			n=n/2;
			i++;
		}
		for (int j=i-1;j>=0;j--){
			System.out.print(Num[j]);
		}
	}	
	public static void main(String[] arr){
		Scanner s = new Scanner(System.in);
		System.out.print("input: ");
		int a= s.nextInt();
		s.close();
		System.out.print("output: ");
		decToBin(a);
	}
}