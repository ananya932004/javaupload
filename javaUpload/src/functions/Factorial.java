package functions;
import java.util.*;
public class Factorial {

		public static void factor(int a) {
			if(a<=0) {
				System .out .println("invalid");
			}
			int factor=1;
			
			for(int i=a;i>=1;i--) {
				factor=factor*i;
			}
		System.out.println(factor);
			}
		public static void main(String[]args) {
			Scanner sc = new Scanner(System.in);
			int a=sc.nextInt();
			factor(a);
			sc.close();
			}

	}


