/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class five {
    public static void main(String[] args){
		int evenNums = 0;
		int oddNums = 0;
		int[] arr = {5,10,2,9,12,8};
		
		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i] + " ");
		}

		System.out.println();

		for(int i = 0; i < arr.length; i++){
			if(arr[i] % 2 == 0){
				evenNums++;
			} else{
				oddNums++;
			}
		}

		System.out.println("Even numbers: " + evenNums);
		System.out.println("Odd numbers: " + oddNums);
	}
}
