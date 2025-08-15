package bitMaipulation;
import java.util.*;
public class Toggle {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

		        // Input number
		        System.out.print("Enter the number (n): ");
		        int n = sc.nextInt();

		        // Input bit position
		        System.out.print("Enter the bit position to toggle (pos): ");
		        int pos = sc.nextInt();

		        // Create bitmask for the given position
		        int bitmask = 1 << pos;

		        // Toggle the bit using XOR (^)
		        int result = n ^ bitmask;

		        System.out.println("Number after toggling bit at position " + pos + " is: " + result);

		        sc.close();
		    }
	}


