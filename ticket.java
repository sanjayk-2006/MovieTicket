

import java.io.*;
import java.util.*;

class ticket
{
	public static void main(String []args)
	{
		System.out.println("Enter Your Age");
		Scanner s=new Scanner(System.in);

		int age=s.nextInt();
		int price=200;
		
		if(age<=5){
			System.out.println("Enjoy the Movie *it's free for you* ");
		}
		else if(age>5  && age<=12){
			
			System.out.println("Your Ticket Amount" + (price/100)*50);
		}
		else if(age>13  && age<=17){
			System.out.println("Your Ticket Amount" + (price/100)*25);
		}
		else if(age>18  && age<=59){
			System.out.println("Your Ticket Amount" + price);
		}
		else if(age>=60){
			System.out.println("Your Ticket Amount" + (price/100)*40);
		}
		else{
			System.out.println("You Entered Invalid Age");
		}

	}
}