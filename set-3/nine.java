/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
import java.util.Scanner;
public class nine {
    public static void main(String[] args){
		Scanner helper = new Scanner(System.in);
		System.out.print("how many hours you work each day: ");
		int x = helper.nextInt();

		System.out.print("how many hours you work in wednesday, it's a chill day, remember! ");
		int y = helper.nextInt();


		int totalHours = (x * 4) + y;

		System.out.println("total number of working hours per week: " + totalHours);
	}
}
