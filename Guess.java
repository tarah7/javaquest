//number guessing game
import java.util.Scanner;

public class Guess{
	public static void main(String[] arr){
		Scanner s = new Scanner(System.in);
		System.out.println("A number is choosen between 1 and 100");
		System.out.println("you have 5 atttempt to guess the answer");
		int a=1 + (int)(100 * Math.random());
		boolean guessed = false;
		int attempt=0;
		for (int i=0; i<5; i++){
			int b= s.nextInt();
			attempt++;
			if(0<b && b<101){
				if (b==a){
					guessed = true;
					break;
				}
				else if (a>b){
					System.out.println("low");
				}
				else if (a<b){
					System.out.println("high");
				}
				
			}
			else{
				System.out.println("out of range");
				continue;
			}
			System.out.println("Attempts remaining: " + (5 - attempt));
		}
		if (guessed){
			System.out.println("got it");
		}
		else{
			System.out.println("Failed! The number was " + a);

		}
	}
}