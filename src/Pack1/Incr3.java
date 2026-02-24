package Pack1;

public class Incr3 
{
	void meth1()
	{
      int a = 34; // a = 34
      int b = 21; // b = 21
      int c = a++ + ++b; //c =35 + 20  =55
      int d = --a + --b + c--; //
      int e = a + +b + +c + d--;
      int f = -a + b-- + -c - d++;
      int sum = a + b + c + d + e +f;
      
      System.out.println("a = "+a);
      System.out.println("b = "+b);
      System.out.println("c = "+c);
      System.out.println("d = "+d);
      System.out.println("e = "+e);
      System.out.println("f = "+f);
      System.out.println("sum = "+ sum);
		
	}
	public static void main(String[] args) 
	{
		Incr3 in3 = new Incr3();
		in3.meth1();
	}

}
