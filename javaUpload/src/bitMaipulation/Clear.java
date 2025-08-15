package bitMaipulation;

public class Clear {

	public static void main(String[] args) {
		int n=5;
		int pos=2;
		int bitMask=1<<pos;
		int bit=(~(bitMask)) & n;
		System.out.print(bit);
		
		

	}

}
