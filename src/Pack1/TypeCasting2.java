package Pack1;

public class TypeCasting2 
{
   void implicit()
   {
	   System.out.println("performing inmplicit typecastoing\n");
	   byte b1 = 50;
	   int i1  = b1;
	   System.out.println("byte value b1 : "+b1);
	   System.out.println("int value i1 : "+i1);
	   char c = 'A'; 
	   int i2 = c;
	   double d1 = c;
	   System.out.println("char value c : "+c);
	   System.out.println("int value i2 : "+i2);
	   System.out.println("double value d1 : "+d1+"\n");
	   long l = 1001;
	   float f = 1;
	   System.out.println("long value l : "+l);
	   System.out.println("float value f : "+f);
	   
   }
   void explicit()
   {
	   System.out.println("performing explicit type casting\n");
	   int i1 = 100;
	   byte b1 = (byte)i1;
	   System.out.println("int value i1 : "+i1);
	   System.out.println("byte value b1 : "+b1);
	   int i2 = 500;
	   byte b2 =(byte)i2;
	   System.out.println("int value i2 : "+i2);
	   System.out.println("byte value b2 : "+b2);
	   float f = 10.999f;
	   byte b3 = (byte)f;
	   System.out.println("float value f : "+f);
	   System.out.println("byte value b3 : "+b3+"\n");   
   }
   void meth1(byte b)
   {
	   System.out.println("meth1() called");
   }
   public static void main(String[] args)
   {
	TypeCasting2 t1 = new TypeCasting2();
	t1.implicit();
	System.out.println("-------------");
	t1.explicit();
	System.out.println("-------------------");
	t1.meth1((byte)5); 
}   
}
