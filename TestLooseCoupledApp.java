abstract class Num
{   int no,r=0;
   void setValue(int x)
   {  no=x;
   }
  abstract int getResult();
}
class Rev extends Num
{
   
   int getResult()
   { while(no!=0)
     {  int rem=no%10;
	no=no/10;
	r=r*10+rem;
     }
      return r;
   }
}
class CountDigit extends Num
{   
   int getResult()
   { while(no!=0)
     {  int rem=no%10;
	no=no/10;
	 ++r;
     }
      return r;
   }
}
class NumOperation
{
    public void operateNum(Num n,String operationType)
    {  int result=n.getResult();
	 System.out.printf("%s\t%d\n",operationType,result);
    }
}
public class TestLooseCoupledApp
{  public static void main(String x[])
   {
	NumOperation nop=new NumOperation();
	Num n1 = new Rev();
	n1.setValue(1234);
	nop.operateNum(n1,"Reverse Number");
         n1=new CountDigit();
        n1.setValue(12345);
	nop.operateNum(n1,"Number of Digit");
   }	
}
