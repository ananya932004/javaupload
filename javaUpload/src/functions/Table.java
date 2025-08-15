package functions;
import java.util.*;
public class Table {

	public static void even(int n) {
			for(int i=1;i<11;i++)
			System.out.println(n*i);
		}
		public static void main(String[]args) {
			Scanner sc= new Scanner(System.in);
			int n = sc.nextInt();
			even(n);
			sc.close();
			}
	}


