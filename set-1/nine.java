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
public class nine {
    public static void main(String[] args){
		Scanner helper = new Scanner(System.in);
		System.out.print("enter the number: ");
		int n = helper.nextInt();

		int sum = (n * (n + 1)) / 2;

		System.out.println("Sum of 1 to " + n + ": " + sum);
	}
}
