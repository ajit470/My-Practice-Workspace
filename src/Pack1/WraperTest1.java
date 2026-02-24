package Pack1;

public class WraperTest1 
{
  void meth1()
  {
	  System.out.println("Performing  Auto-boxing");
	  
	  int i = 100;
	  Integer ival1=i;
	  Integer ival2=new Integer(i);
	  Integer ival3=Integer.valueOf(i);
	  
	  System.out.println("int PDT i : "+i);
	  System.out.println("int WCO iva1l3 : "+ival1);
	  System.out.println("int WCO ival3 : "+ival2);
	  System.out.println("int WCO ival3 : "+ival3+"\n");
	  
	  char c = 'A';
	  Character cval = Character.valueOf(c);
	  System.out.println("char PDT c : "+c);
	  System.out.println("Character WCO cval : "+cval+"\n");
	  
	  boolean flag = true;
	  Boolean bval1 = new Boolean(flag);
	  Boolean bval2 = Boolean.valueOf(flag);
	  System.out.println("boolean PDT flag : "+flag);
	  System.out.println("Boolean WCO bval1 : "+bval1);
	  System.out.println("Boolean WCO bval2 : "+bval2+"\n");
   }
   void meth2()
   {
	   System.out.println("Performing Auto-Unboxing");
	   
	   Byte bval = new Byte((byte)5);
	   byte b1=bval;
	   byte b2=bval.byteValue();
	   
	   System.out.println("Byte WCO bval1 : "+bval);
	   System.out.println("Byte PDT b1 : "+b1);
	   System.out.println("Byte PDT b2 : "+b2+"\n");
	   
	   Character cval = new Character('A');
	   char c1=cval.charValue();
	   System.out.println("Character cval : "+cval);
	   System.out.println("Character PDT c1 : "+c1+"\n");
	   
	   System.out.println("Range of Byte : "+Byte.MIN_VALUE+" to "+Byte.MAX_VALUE);
	   System.out.println("Range of Integer : "+Integer.MIN_VALUE+" to "+Integer.MAX_VALUE);
	   
	   System.out.println("----------------------------");
	   
	   int R_num = Integer.parseInt(new WraperTest1().studentRollNumber());
	   System.out.println("R_num value : "+R_num);
	   
   }
   String studentRollNumber()
   {
	   return "100";
   }
   public static void main(String[] args) 
   {
	WraperTest1 wt1 = new WraperTest1();
	wt1.meth1();
	System.out.println("------------------");
	wt1.meth2();
   }
}

