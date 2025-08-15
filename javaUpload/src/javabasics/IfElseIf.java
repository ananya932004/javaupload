package javabasics;
import java.util.*;
public class IfElseIf {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int button=sc.nextInt();
		if(button == 0) {
			System.out.println("hi");
		}else if(button == 1) {
			System.out.println("namastee");
		}
		else if(button == 2) {
			System.out.println("hola");
		}
		else {
			System.out.println("invalid");
			sc.close();
		}
	}
}


