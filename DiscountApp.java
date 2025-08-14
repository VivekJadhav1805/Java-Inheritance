/*
Q2. Implement dynamic polymorphism 

Note: if new customer than you have to give discoun 10% on total 
bill means you have to override getDiscountAmount()in new customer 
 and if customer is old than give discount 20% so you hava to 
 getDiscountAmount()in oldCustomer.
 
*/

import java.util.*;
class Discount
{
	int rate,qty;
	
	void setProductDetail(int rate, int qty)
	{
		this.rate=rate;
		this.qty=qty;
	}
	
	int getDiscountAmount()
	{
		return 0;
	}
}

class NewCustomer extends Discount
{
	int getDiscountAmount()
	{
		int total=0,disamt=0;
		total=(rate*qty);
		disamt=(total*10)/100;
		System.out.println("Total Bill="+total);
		return disamt;
	}
}

class OldCustomer extends Discount
{
	int getDiscountAmount()
	{
		int total=0,disamt=0;
		total=(rate*qty);
		disamt=(total*20)/100;
		System.out.println("Total Bill="+total);
		return disamt;
	}
}

public class DiscountApp
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Rate:");
		int rate=sc.nextInt();
		
		System.out.print("Qty:");
		int qty=sc.nextInt();
		
		Discount d=new Discount();
		char ch;
		do{
			System.out.println("1:New Custmore Discount\n2:Old custmore Discount");
			int c=sc.nextInt();
		
			switch(c)
			{
			
				case 1:
					d=new NewCustomer();
					d.setProductDetail(rate,qty);
					int b=d.getDiscountAmount();
					System.out.println("Discount bill="+b);
					break;
				
				case 2:
					d=new OldCustomer();
					d.setProductDetail(rate,qty);
					int b1=d.getDiscountAmount();
					System.out.println("Discount bill="+b1);
					break;	
			
				default:
				System.out.println("Invalid Input");
				break;
			}	
			
			System.out.println("Do you want to Contunue:If yes Enter y");
			ch=sc.next().charAt(0);
			
		} while(ch=='y');
		
	}
}

 