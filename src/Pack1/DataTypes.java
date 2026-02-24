package Pack1;

public class DataTypes 
{
  int i;
  byte b;
  short s;
  long l;
  
  float f;
  double d;
  
  char c;
  boolean flag;
  
  void meth1()
  {
	  System.out.println("printing the default value of datatypes");
	  System.out.println("int value i : "+i);
	  System.out.println("byte value b : "+b);
	  System.out.println("short value s : "+s);
	  System.out.println("long value l : "+l);
	  
	  System.out.println("float value f : "+f);
	  System.out.println("double value d : "+d);
	  
	  System.out.println("char value c : "+c); // /u0000
	  System.out.println("boolean value flag : "+flag);
  }
  void meth2()
  {
	  System.out.println("meth2() called");
	  int i1=100;
	  int i2=50;
	  int i3=i1+i2;
	  System.out.println("\ni3 : "+i3);
	  
	  byte b1=77;     //byte range = -128 to 127
	  byte b2=50;
	  byte b3=(byte)(b1+b2);
	  System.out.println("\nb3 : "+b3);
	  
	  float f=10.9f;
	  System.out.println("\nf : "+f);
	  
	  long x=65463335425L;
	  System.out.println("\nx : "+x);
	  
	  
  }
  public static void main(String[] args)
  {
	DataTypes dt = new DataTypes();
	dt.meth1();
	System.out.println("-----------------");
	dt.meth2();
}
}

/*
   Every number in java is by default considered as int and 
   Every decimal value is by default considered as double
   */
