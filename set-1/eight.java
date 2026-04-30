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
public class eight {
    public static void main(String[] args){
		Scanner helper = new Scanner(System.in);
		System.out.print("enter a number: ");

		int n = helper.nextInt();
		int fact = 1;

		while(n > 1){
			fact *= n;
			n--;
		}

		System.out.println("factorial : " + fact);
	}
}
