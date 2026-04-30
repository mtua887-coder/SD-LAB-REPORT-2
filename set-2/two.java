/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */

public class two {
    public static void main(String[] args){
		int n = 5;
		int[] arr = {2,1,3,9,6,4};
		int max = arr[0];

		for(int i=0; i < n; i++){
			System.out.print(arr[i] + " ");
		}

		for(int i=0; i < n; i++){
			if(arr[i] > max)
				max = arr[i];
		}
		
		System.out.println("\nlargest number: " + max);
	}
}
