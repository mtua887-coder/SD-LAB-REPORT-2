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
public class five {
public static void main(String[] args){
		Scanner helper = new Scanner(System.in);
		System.out.println("*** The vermo calculator v1 ***");

		float a = helper.nextFloat();
		char sign = helper.next().charAt(0);
		float b = helper.nextFloat();
		float result = 0;

		switch(sign){
			case '+' -> result = a+b;
			case '-' -> result = a-b;
			case '*' -> result = a*b;
			case '/' -> result = a/b;
		}

		System.out.println(result);
	}
}
