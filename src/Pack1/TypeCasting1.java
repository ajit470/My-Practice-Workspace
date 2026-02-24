package Pack1;

public class TypeCasting1 
{
   void Implicit()
   {
	   byte b = 10;
	   System.out.println("byte value is "+b);
	   short s = b;
	   System.out.println("short value is "+s);
	   s++;
	   int i=s++;
	   System.out.println("int value is "+i);
	   System.out.println("short value is "+s);
	   long l =i;
	   System.out.println("long value is :"+(--l));
	   float f =1;
	   System.out.println("the value of float is : "+(f+b));
	   double d=(--f);
	   System.out.println("the value of double is : "+d);
	   show();
	   if(!(d==f))
	   {
		   System.out.println("equal");
	   }
	   else
	   {
		   System.out.println("not equal");
	   }
   }
   public static void main(String[] args) 
   {
	   TypeCasting1 tc1 = new TypeCasting1();
	   tc1.Implicit();
   }
   static void show()
   {
	   char c='A';
	   int a=++c;
	   System.out.println(a);
	   TypeCasting1 tc2 = new TypeCasting1();
	   String s=tc2.meth1();
	   System.out.println(s);
   }
   String meth1()
   {
	   String s="Implicit casting is done by the compiler automatically";
	   return s;
   }
}
