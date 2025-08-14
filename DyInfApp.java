interface Num
{
	void setValue(int no);
	int getResult();
}
class Rev implements Num
{
	int no;
	public void setValue(int no)
	{
		this.no=no;
	}
	public int getResult()
	{
		int rev=0;
		while(no!=0)
		{
			int rem=no%10;
			no=no/10;
			rev=rev*10+rem;
		}
		return rev;
	}
}

class CountDigit implements Num
{
	int no;
	public void setValue(int no)
	{
		this.no=no;
	}
	public int getResult()
	{
		int count=0;
		while(no!=0)
		{
			int rem=no%10;
			no=no/10;
			++count;
		}
		return count;
	}
}

public class DyInfApp
{
	public static void main(String x[])
	{
		Num n=new Rev();
		n.setValue(1234);
		int result=n.getResult();
		System.out.println("Reverse Number is:"+result);
		
		n=new CountDigit();
		n.setValue(1234);
		result=n.getResult();
		System.out.println("Digit Count is:"+result);
	
	}
}