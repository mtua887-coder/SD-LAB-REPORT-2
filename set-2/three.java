/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class three {
    public static void main(String[] args){
		int n = 5;
		int[] arr = {8,1,7,8,6,9};
		int min = arr[0];

		for(int i=0; i < n; i++){
			System.out.print(arr[i] + " ");
		}

		for(int i=0; i < n; i++){
			if(arr[i] < min)
				min = arr[i];
		}
		
		System.out.println("\nsmallest number: " + min);
	}
}
