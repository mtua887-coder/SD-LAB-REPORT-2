/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class seven {
    public static void main(String[] args){
		int[] arr = {2,5,1,4,3,9};
		
		System.out.println("unsorted array");

		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i] + " ");
		}

		System.out.println();

		for(int i = 0; i < arr.length; i++){
			for(int j = 0; j < arr.length - 1 - i; j++){
				if(arr[j] > arr[j+1]){
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}

		System.out.println("\nsorted array");
		
		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i] + " ");
		}

	}
}
