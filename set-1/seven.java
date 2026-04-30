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
public class seven {
    public static void main(String[] args){
		Scanner helper = new Scanner(System.in);
		System.out.print("enter the table number: ");
		int n = helper.nextInt();

		for(int i = 1; i <= 10; i++){
			System.out.println(n + " * " + i + " = " + (n * i));	
		}
	}
}
