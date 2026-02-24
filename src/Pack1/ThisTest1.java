package Pack1;

public class ThisTest1 
{
  static void meth1()
  {
	  System.out.println("meth1() called");
  }
  void meth2()
  {
	  ThisTest1.meth1();
	  System.out.println("meth2() called");
  }
  void meth3()
  {
	  this.meth2();
	  System.out.println("meth3() called");
  }
  public static void main(String[] args) 
  {	
	  ThisTest1 tt1 = new ThisTest1(); 
	  tt1.meth3();
	  //this.meth3(); // C.E because we vcant use this keyword inside a static area
  }
}
