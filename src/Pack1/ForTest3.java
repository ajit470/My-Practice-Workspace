package Pack1;

public class ForTest3 
{
  void display()
  {
	  int a=10;
	  for(int k=(a++new ForTest3().meth1(5))+(++a+3)+(++a+3);k>10;k++)
	  {
		  System.out.println(k+6);
		  break;
	  }
  }
  int meth1(int a)
  {
	  return new ForTest3().meth2(10+1,15-3)+(a*2);
  }
}
