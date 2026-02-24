package Pack1;

public class ForTest1 
{
  void meth1()
  {
	  System.out.println("----meth1()----");
      for(int i=1;i<=5;i++)
      {
	    System.out.println(i);
      }
      System.out.println("meth11() execution completed");
  }
  
  void meth2()
  {
	  System.out.println("----meth2()----");
      for(int i=1;i<=3;i++)
       {
    	 for(int j=3;j>=0;j--)
    	  {
    		System.out.println("i : "+i+"-----"+"j : "+j);
    	  }
    	  System.out.println("---------------");
       }
       System.out.println("meth2() execution completed");
  }
  
  void meth3() //infinite loop
  {
	  System.out.println("----meth3()----");
	  int i=1;
      for(;i<=5;)
    	 // int x=10; // C.E
       System.out.println(i);
       i++;
    System.out.println("meth3() execution completed");
  }
  
  void meth4()
  {
	System.out.println("----meth4()----");
	for(int i=1;i<=10;i++)
		System.out.println("i value : "+ ++i+" "+ ++i);
	    System.out.println("meth3() execution completed");
  }
  
  void meth5()
  {
	  System.out.println("----meth5()----");
      for(int i=1;i<=5;i++)
      {
    	char c='A';
    	for(int j=1;j<=i;j++)
    	 {
    		System.out.print(c+" ");
    		c++;
    	 }
    	 System.out.println();
      }
      System.out.println("meth5() execution completed");
  }
  
  void meth6()
  {
	  System.out.println("----meth6()----");
	  int i=1;
      for(System.out.println("----meth6()----"),System.out.println("-----------");i<=3;System.out.println(new ForTest1().meth7()))
      {
	    System.out.println("i value : " +i++);
      }
      System.out.println("meth6() execution completed");
  }
  
   String meth7()
    {
	  System.out.println("meth7() executed");
	  return "java is awesome";
    }
  
  void meth8()
  {
	  System.out.println();
	  int i=1;
	  for(;;)
	  {
		  System.out.println("i value : "+i++);
		  break;
	  }
  }
  public static void main(String[] args) 
  {
	  ForTest1 ft1 = new ForTest1();
	  //ft1.meth1();
	  //ft1.meth2();
	  //ft1.meth3();
	  //ft1.meth5();
	  ft1.meth6();
	  //ft1.meth8();
	  
  }
}
