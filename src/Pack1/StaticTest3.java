package Pack1;

public class StaticTest3
{
	     //EXAMPLE 1
// public static void main(String[] args) {
//	int x = 20;
//	System.out.println(x);
//	
//}
// static
// {
//	int x = 10;
//	System.out.println(x + "");
// }
	
//	
		//EXAMPLE 2
//	int x = 10;
//	public static void main(String[] args)
//	{
//		System.out.println(StaticTest3.x);
//	}
//	static
//	{
//		int x = 30;
//		System.out.println(x + "");
//	}
     
	  //EXAMPLE 3
//  static int x = 10;
//
//  public static void main(String[] args)
//  {
//	  StaticTest3 st1 = new StaticTest3 ();
//	  StaticTest3 st2 = new StaticTest3 ();
//	  
//	  st1.x=20;
//	  System.out.print(x + " ");
//	  System.out.println(st2.x);
//  }
  
		//EXAMPLE 4
//  static int x =10;
//  static int y = 20;
//  
//  static 
//  {
//	  System.out.println("---Test11 SB1 called---");
//	  System.out.println("x : "+x);
//	  System.out.println("y : "+y);
//  }
//  static void m1()
//  {
//	  int x=100;
//	  System.out.println("static method called");
//	  System.out.println("x : "+x);
//	  System.out.println("y : "+y);
//  }
//  public static void main(String[] args) {
//	m1();
//}
//  static
//  {
//	  System.out.println("---Test11 Sb2 called---");
//	  System.out.println("x : "+x);
//      System.out.println("y : "+y);
//  }

		//EXAMPLE 5
//    static int x = m1();
//    public static void main(String[] args) {
//		System.out.println(StaticTest3.x);
//		
//	}
//    static
//    {
//    	System.out.println(x);
//    	StaticTest3.x = x+20;
//    	
//    }
//    static int m1()
//    {
//    	StaticTest3.x = 50;
//    	return m2();
//    }
//    static int m2()
//    {
//    	System.out.println(StaticTest3.x);
//    	return 100;
//    }


    static int a=0;
    int b = 0;
    
    StaticTest3()
    {
    	a++;
    	b++;
    	System.out.println("static variable===>"+a); //1  2   3
    	System.out.println("static variable===>"+b);//1   1   1
    	
    	System.out.println("-------");
    }
    void display()
    {
    	System.out.println("accessing static var");
    	System.out.println(StaticTest3.a);
    	System.out.println(a);
    	System.out.println(new StaticTest3().a);
    }
    public static void main(String[] args) {
		new StaticTest3();
		new StaticTest3();
		new StaticTest3();
		System.out.println("#########################");
		new StaticTest3().display();
	}
}
