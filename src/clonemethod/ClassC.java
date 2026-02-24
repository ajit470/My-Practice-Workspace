package clonemethod;

public class ClassC 
{
   public static void main(String[] args)throws CloneNotSupportedException 
   {
	System.out.println("Implementing Object Cloning");
	
	ClassA aobj1 = new ClassA();
	System.out.println("aobj : "+aobj1.a+" "+aobj1.b);
	
	ClassA aobj2=aobj1;
	aobj2.b=1000;
	
	System.out.println(aobj1.a+" "+aobj1.b+" "+aobj2.b);
	
	ClassB bobj1=new ClassB();
	System.out.println("\nbobj1 : "+bobj1.x+" "+bobj1.y);
	
	ClassB bobj2 = bobj1.createClone();
	bobj2.y=1000;
	System.out.println(bobj1.x+" "+bobj1.y+" "+bobj2.y);
	System.out.println(bobj2.x);
}
}
