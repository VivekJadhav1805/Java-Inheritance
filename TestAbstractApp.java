abstract class Test
{
	protected abstract void show();
}

class TestChild extends Test
{
	protected void show()
	{
		System.out.println("I am show method");
	}
}

public class TestAbstractApp
{
	public static void main(String x[])
	{
		TestChild t1=new TestChild();
		t1.show();
	}
}