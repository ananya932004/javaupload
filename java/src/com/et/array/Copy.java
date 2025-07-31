package com.et.array;

public class Copy {

	public static void main(String[] args) {
		char[] CopyFrom = {'d','e', 'c','a', 'f', 'f','i','n','t','d'};
				
				char[] соруTо= new char [7];
				
				System.arraycopy(CopyFrom, 2, соруTо, 0, 7) ;
				System.out.println(String.valueOf(соруTо));
	}

}
