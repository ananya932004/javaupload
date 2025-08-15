package javabasics;
import java.util.*;
public class MixOfLoop {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int menu;
		do
		{
			System.out.println("enter value(0 or 1)");
		 menu =sc.nextInt();
	
	if(menu==1)
		{
			System.out.println("enter marks(0-100)");
		int marks=sc.nextInt();
		
			if(marks>=90)
		{
				System.out.println("good");
			}
			else if(marks>=60)
			{
				System.out.println("also good");
			}
		else if(marks>=0)
			{
			System.out.println("better luck next time its also good ");

			}
		else
			{
				System.out.println("invalid marks");
			}
		}
		else if(menu!=0){
				System.out.println("invalid press 0 or 1");
		}
	}
	while(menu!=0);
	
		System.out.println("exit code");
	sc.close();
		}
}

