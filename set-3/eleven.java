/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
import java.util.Scanner;
public class eleven {
    public static void main(String[] args){
		Scanner helper = new Scanner(System.in);
		System.out.print("enter the amount of kg pulp reaceived: ");
		int n = helper.nextInt();
		
		int totalPages = n * 1000;
		int totalNoteBooks = (int) Math.floor(totalPages/100);

		System.out.println("total " + totalNoteBooks + " notebooks can be made out of " + n + " kg pulp");

		helper.close();
	}
}
