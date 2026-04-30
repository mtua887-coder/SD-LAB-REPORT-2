/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class six {
    public static void main(String[] args){
		int[] arr = {1,5,4,6,9};
		int target = 9;
		int l = 0;
		int h = arr.length - 1;
		boolean found = false;
	
		while(l <= h){
			int mid = l + (h - l)/2;
			int val = arr[mid];

			if(val < target){
				l = mid + 1;		
			}

			if(val > target) {
				h = mid - 1;
			}

			if(val == target){
				found = true;
				break;
			}
		}

		System.out.println(found ? "element 5 found in the array" : "element not found");
	}
}
