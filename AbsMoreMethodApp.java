abstract class Test
{
	abstract void s1();
	abstract void s2();
	abstract void s3();
}

class TestADP extends Test
{
	void s1 ()
	{
		
	}
	void s2 ()
	{
		
	}
	void s3 ()
	{
		
	}
}
class TestChildFirst extends TestADP
{
	void s1()
	{
		System.out.println("I Requared s1 method");
	}
}

class TestChildSecond extends TestADP
{
	void s2()
	{
		System.out.println("I Request s2 method");
	}
}

public class AbsMoreMethodApp
{
	public static void main(String x[])
	{
		TestChildFirst tf=new TestChildFirst();
		tf.s1();
		TestChildSecond ts=new TestChildSecond();
		ts.s2();
	}
}