/*
Q3.Example for dynamic polymorphism

Note: Reverse class reverse the character array and return from getReslt()
method means you have to override getResult()in Reveres and ExtractDigitSum
this class can override getResult()and extract integer from String and 
Calculate its sum and return it.
*/



import java.util.*;
class  CharParent
{
	char ch[];
	
	void setCharArray(char ch[])
	{
		this.ch=ch;
	}
	
	char[] getResult()
	{
		return null;
	}
}

class Reverse extends CharParent
{
	char[] getResult()
	{
		for(int i=ch.length-1; i>=0; i--)
		{
			System.out.println(""+ch[i]);
		}
		return ch;
	}
}

class ExtractDigitSum extends CharParent
{
	int Digit()
	{
		int sum=0;
		for(int i=0; i<ch.length; i++)
		{
			if(ch[i]>='0'&&ch[i]<='9')
			{
				sum=sum+ch[i]-48;
			}
		}
		return sum;
	}
}

public class CharParentApp
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Character array=");
		char ch[]=new char[5];
		for(int i=0; i<ch.length; i++)
		{
			ch[i]=sc.next().charAt(0);
		}
		
		CharParent cp=null;	
		System.out.println("1:Reverse Character Array\n2:Calculate sum of digit");
		int choice=sc.nextInt();
		switch(choice)
		{
			case 1:
				cp=new Reverse();
				cp.setCharArray(ch);
				char s[]=new char[5];
				System.out.println("Reverse array");
				s=cp.getResult();
				break;
			case 2:
				ExtractDigitSum es=new ExtractDigitSum();
				es.setCharArray(ch);
				int sum=es.Digit();
				System.out.println("Sum="+sum);
				break;
		}
	}
}