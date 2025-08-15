package javabasics;
import java.util.*;
public class Calc {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int calculator=sc.nextInt();
		int a =sc.nextInt();
		int b =sc.nextInt();
		
		switch(calculator) {
	case 1: System.out.print("sum is");
		System.out.println(a+b);
		break;
		case 2: System.out.print("diff is");
		System.out.println(a-b);
	break;
		case 3:System.out.print("mul is");
		System.out.println(a*b);
		break;
		case 4: System.out.print("div is");
		System.out.println(a/b);
	break;
		
	default: System.out.println("no");
	sc.close();

		}
	}

}
