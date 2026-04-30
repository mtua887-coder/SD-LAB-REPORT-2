/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
import java.util.Scanner;
public class one {
    public static void main(String[] args){
		Scanner helper = new Scanner(System.in);
		System.out.print("Enter the number A: ");
		int A = helper.nextInt();

		System.out.print("Enter the number B: ");
		int C = helper.nextInt();
		
		if((A+C) % 2 == 0){
			int B = (A + C) / 2;
			System.out.println("B exist and it is: " + B);
		} else{
			System.out.println("B doesn't exist as none of the conditions met");
		}
	}
}
