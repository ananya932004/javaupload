package com.et.array;

public class Jagged {

	public static void main(String[] args) {
		int i;
		int j;
		int arr[][]=new int[3][];
		arr[0]=new int [3];
		arr[1]=new int [4];
		arr[2]=new int [1];
		
		
		int count=1;
		for(i=0;i<arr.length;i++) {
		
			for(j=0;j<arr[i].length;j++) {
			arr[i][j]=count++;
	}
}
				for(i=0;i<arr.length;i++) 
				{
				for(j=0;j<arr[i].length;j++){
					System.out.print(arr[i][j]+" ");
	}System.out.println();
		}
	}
		}
				
				
		
		

	


