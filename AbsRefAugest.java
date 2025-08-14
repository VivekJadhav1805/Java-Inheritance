abstract class Value
{
	int a,b;
	void setValue(int x,int y)
	{
		a=x;
		b=y;
	}
	abstract int getResult();
}

class Add extends Value
{
	int getResult()
	{
		return a+b;
	}
}

class Mul extends Value
{
	int getResult()
	{
		return a*b;
	}
}

public class AbsRefAugest
{
	public static void main(String x[])
	{
		Value v=null;
		v=new Add();
		v.setValue(10,20);
		int result=v.getResult();
		System.out.printf("Addition is %d\n",result);
		
		v=new Mul();
		v.setValue(10,20);
		result=v.getResult();
		System.out.printf("Multiplication is %d\n",result);
		
	}
}