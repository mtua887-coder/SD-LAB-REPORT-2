/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
import java.util.Scanner;
public class ten {
    public static void main(String[] args){
		Scanner helper = new Scanner(System.in);
		System.out.print("enter the string: ");

		String str = helper.nextLine();

		System.out.println(str.toUpperCase());
		System.out.println(str.toLowerCase());
	}
}
