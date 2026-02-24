package Pack1;

public class ClassA 
{
   public ClassA()  //main
   {
	   System.out.println("sunday");
	   ClassA obj = new ClassA(10);
	   System.out.println("tuesday");
	   String s = obj.display("challenge accepted");
	   System.out.println(s);
   }
   public ClassA(int temp) //classA() ;
                    //10
   {
	   System.out.println("saturday");
	   ClassA aobj=new ClassA(10, 20);
	   int a=aobj.meth1()+temp; //a=110
	   System.out.println("===>"+(a+aobj.meth2())); //110+99=209
	   System.out.println("monday");
   }
   String display(String s)
   {
	   System.out.println("in the next statement a am returning string value");
	   return s;
   }
   int meth1()
   {
	   return 100;
   }
   int meth2()
   {
	   return 99;
   }
   public ClassA(int data,int temp) //ClassA(int temp) 
                    //10      20
   {
	   System.out.println("thursday");
	   System.out.println("====>"+(data+new ClassA("hi").meth2()-temp));
	   
   }
   ClassA(String s)
   {
	   System.out.println(s);
   }
   public static void main(String[] args) 
   {
	ClassA obj = new ClassA();   
	System.out.println("output verified");
}
}

