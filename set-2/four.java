/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class four {
    public static void main(String[] args){
		int n = 5;
		int[] arr = {2,15,9,10,5,8};
		int sum = 0;

		for(int i=0; i < n; i++){
			System.out.print(arr[i] + " ");
		}

		for(int i=0; i < n; i++){
			sum += arr[i];
		}

		float av = (float) sum/n;
		
		System.out.println("\naverage of the array: " + av);
	}
}
