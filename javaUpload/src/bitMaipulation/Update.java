package bitMaipulation;
import java.util.*;
public class Update {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int op=sc.nextInt();
		int n=5;//0101
		int pos=1;
		int bitMask=1<<pos;
		//set
		if(op == 1) {
			int num=bitMask | n;
			System.out.print(num);
		}
		//clear
		
		else if(op == 0) {
			int bit=(~(bitMask)) & n;
			System.out.print(bit);
			sc.close();
		}

	}

}
