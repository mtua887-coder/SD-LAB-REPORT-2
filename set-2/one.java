/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
import java.util.ArrayList;
import java.util.Scanner;
public class one {
    public static void main(String[] args){
		Scanner helper = new Scanner(System.in);		
		
		ArrayList<Integer> nums = new ArrayList<>();
		int n = 5;

		while( n >= 1 ) {
			int num = helper.nextInt();
			nums.add(num);
			n--;
		}

		for(Integer num : nums){
			System.out.print(num + ", ");
		}
	}
}
