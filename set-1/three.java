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
public class three {
    public static void main(){
		Scanner helper = new Scanner(System.in);
		System.out.print("enter a number: ");
		
		int n = helper.nextInt();
		boolean isEven = true;
		
		if(n % 2 != 0){
			isEven = false;
		}

		System.out.println(isEven ? "Even" : "Odd");
	}
}
