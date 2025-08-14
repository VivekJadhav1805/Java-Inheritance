/*
What is java programto check whether number is Armstrong or not.
	Armstrong Number:- 153
*/

import java.util.*;
public class Armstrong
{
	public static void main(String x[])
	{
		int n,cube=0,rem=0,temp=no,sum=0;
		
		Scanner viv=new Scanner(System.in);
		System.out.println("Enter the Number");
		n=viv.nextInt();
		
		while(no!=0)
		{
			rem=no%10;
			cube=(int)math.pow(rem,3);
			sum=sum+cube;
			no=no/10;
			
		}
		
		if(temp==sum)
		{
			System.out.println("It is Armstrong Number");
		}
		else
		{
			System.out.println("It is Not Armstrong Number");
		}
	}
}