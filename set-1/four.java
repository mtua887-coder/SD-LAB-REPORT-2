/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package c251083;

/**
 *
 * @author HP
 */
import java.util.Scanner;
public class four {
    public static void main(String[] args){
		Scanner helper = new Scanner(System.in);
		System.out.print("enter three numbers (seperated by space): ");
		
		int a = helper.nextInt();
		int b = helper.nextInt();
		int c = helper.nextInt();

		System.out.println("The largest number between " + a + ", " + b + " and " + c + " is: " + Math.max(a,Math.max(b,c)));    
	}
}
