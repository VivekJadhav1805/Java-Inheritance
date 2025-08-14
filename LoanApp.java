/*
Q1. Implement Dynamic polymorphism using the following classes.

*/

import java.util.*;
class Loan
{
	int amt;
	int time;
	int rate;
	void setLoanAmount(int amt,int time,int rate)
	{
		this.amt=amt;
		this.time=time;
		this.rate=rate;
	}
	
	int gatMonthlyEmi()
	{
		return=0;
	}
}	
class CarLoan extends Loan
{
	int gatMonthlyEmi()
	{
		int p= (amt*time*rate)/(12*100)+amt;
		return p/(time*12);
	}
}
	
class HomeLoan extends Loan
{
	int gatMonthlyEmi()
	{
		int p= (amt*time*rate)/(12*100)+amt;
		return p/(time*12);
	}
}

public class LoanApp
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Loan Amount:");
		int amt=sc.nextInt();
		
		System.out.println("Enter the Loan time Period Year:");
		int time=sc.nextInt();
		
		System.out.println("Enter the Loan Rate:");
		int rate=sc.nextInt();
		
		Loan l=null;
		l=new CarLoan();
		l.setLoanAmount(int amt,int time,int rate);
		int r=l.gatMonthlyEmi();
		System.out.println("Monthly Emi for Car is :"+ r);
		
		l=new HomeLoan();
		l.setLoanAmount(int amt,int time,int rate);
		int r=l.gatMonthlyEmi();
		System.out.println("Monthly Emi for Home is :"+ r);
		
		
	}
}