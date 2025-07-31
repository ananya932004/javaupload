package com.et.strings;

public class Sub {

	public static void main(String[] args) {
		String name="codemithra" ;
		char ch=name. charAt(4);
		System.out. println(ch);
		String s1= "ETHNUS" ;
		
		System.out.println("string length is: "+s1.length());//6 is the length of ET System.out.println("string length is: "+s2. length());
		String s3="Ethnus and Codemithra";
		String substr = s3. substring(0);// Starts with 0 and goes to end
		System.out. println(substr);
		String substr2 = s3. substring(5,10);// Starts from 5 and goes to 10
		System.out. println (substr2);

	}

}
