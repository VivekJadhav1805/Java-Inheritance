/*
Qn3.Write a C program to swap first and last digits of a number.
	Input:- 12345
	Output:- 45312
*/


import java.util.*;
public class SwapFaLaDigit
{
	public static void main(String v[])
	{
		int x=1,n,first,last,mid,z;
		
		Scanner viv=new Scanner(System.in);
		System.out.println("Enter a Number");
		n=viv.nextInt();
		
		int temp = n;
		
		while(n>10)
		{
			n=n/10;
			x=x*10;
		}
		
		first = temp/x;
		last = temp%10;
		mid =(temp%x)/10;
		
		z=(last*x)+(mid*10)+(first);
		System.out.println(z);
	}
}