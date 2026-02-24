package Pack1;

public class VarTest 
{
   int x=10; //Instance (or) Global (or) Non static variable
   static int y;
   
   boolean flag;
   static float f;
   
   //static int x;
   //String y;
   //static double f;
   //char flag;   // we cant have same name for instance or static variables   
   void meth1()
   {
	   int z=30; //Local variable
	   
	   System.out.println("meth1() called");
	   
	   System.out.println("Instance variable : "+x); //by using identifier name
	   System.out.println("Instance variable : "+new VarTest().x); // by using class object
	   System.out.println("---------------------------");
	   System.out.println("static variable : "+y); //by using identifier 
	   System.out.println("static variable : "+new VarTest().y); //by using Class Object
	   System.out.println("static variable : "+VarTest.y); //by using ClassName
	   System.out.println("---------------------------");
	   System.out.println("Local variable : "+z); //by using identifier 
	   System.out.println("---------------------------");
   }
   void meth2()
   {
	   System.out.println("meth2() called");
	   
	   int x=111;
	   int y=222;
	   
	   System.out.println("Instance variable : "+new VarTest().x); //by using Class Object
	   System.out.println("static variable : "+VarTest.y); //by using ClassName
	  // System.out.println("Local variable : "+z); //CompileTime Error
	   System.out.println("Local variable x : "+x+" and y :"+y);
	   System.out.println("---------------------------");
   }
   void meth3()
   {
	   System.out.println("meth3() called");
	   
	   int num;
	   System.out.println("Instance variable Flag : "+flag);
	   System.out.println("static variable : "+f);
	  // System.out.println("Local variable : "+num); //CompileTime Error
   }
   public static void main(String[] args) 
   {
	VarTest vt = new VarTest();
	vt.meth1();
	vt.meth2();
	vt.meth3();
}
}
