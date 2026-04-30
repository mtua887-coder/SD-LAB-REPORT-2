/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
import java.util.Scanner;
public class seven {
    public static void main(String[] args){
		Scanner helper = new Scanner(System.in);
		System.out.print("enter the time you are going to start really: ");
		int startTime = helper.nextInt();

		int finishTime = startTime + 3;

		if(finishTime <= 10){
			System.out.println("This boy can finish in time");
		}else{
			System.out.println("It's too late to start");
		}

	}
}
