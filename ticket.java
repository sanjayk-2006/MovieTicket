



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
			int amount1=(price/100)*50;
			int total1=amount1-price;	

			System.out.println("Your Ticket Amount" + total1);
		}
		else if(age>13  && age<=17){
			int amount2=(price/100)*25;
			int total2=amount2-price;
			System.out.println("Your Ticket Amount" + total2);
		}
		else if(age>18  && age<=59){

			System.out.println("Your Ticket Amount" + price);
		}
		else if(age>=60){
			int amount3=(price/100)*40;
			int total3=amount3-price;
			System.out.println("Your Ticket Amount" + total3);
		}
		else{
			System.out.println("You Entered Invalid Age");
		}

	}
}
