package com.et.array;

public class Multi {

	public static void main(String[] args) {
		int i;
		int j;
	int[][] arr= {{34,78,90,},{4,7,5},{7,90,78}};
		System.out.println("multi");
		for(i=0;i<arr.length;i++)
		{
			for(j=0;j<arr.length;j++) {
				System.out.print(arr[i][j]+"\t");
			}
			System.out.println();
		}

	}

}
