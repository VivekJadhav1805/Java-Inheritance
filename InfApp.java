interface T
{
	void show();
}

class Tchild implements T
{
	public void show()
	{
		System.out.println("I am show method");
	}
}

public class InfApp
{
	public static void main(String x[])
	{
		Tchild  tc=new Tchild();
		tc.show();
	}
}