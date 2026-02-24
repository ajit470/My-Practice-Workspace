package Pack1;

public class IterationTest1 
{
  void meth1(int i)
  {
	  System.out.println("----meth1()----");
	  while(i<=5)
	  {
		  System.out.println("i value : "+i);
	  }
	  System.out.println("meth1() execution completed");
  }
  void meth2(int a)
  {
	  while(a<=10)
	  {
		  System.out.println("i value : "+a++);
		  a++;
	  }
	  System.out.println("meth2() execution completed");
	  
  }
  
  void meth3(int b)
  {
	  while(b<=10)
	  {
		  System.out.println("i value : "+ b++ +" "+ ++b);
		  
	  }
	  System.out.println("meth3() execution completed");
  }
  
  void meth4(int c)
  {
	  while(c<=5)
	  
		  System.out.println("i value : "+c);
		  c++;
		  System.out.println("meth4");
		  
	  
	  System.out.println("meth3() execution completed");
  }
  void meth5(int d)
  {
	 do
	  {
		  System.out.println("i value : "+d++);
		  d++;
	  }
	 while(d<=10);
	  System.out.println("meth2() execution completed");
	  
  }
  
  public static void main(String[] args) 
  {
	  IterationTest1 itr1 = new IterationTest1();
	 // itr1.meth1();
	 // itr1.meth2(1);
	  //itr1.meth3(1);
	  itr1.meth4(1);
  }
}
