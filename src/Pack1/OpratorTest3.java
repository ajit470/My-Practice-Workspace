package Pack1;

public class OpratorTest3
{
  void meth1()
  {
	  int x=7, y=3;
	  boolean isEqual = x == y;  //false
	  boolean isGreaterThan = x > y; //true
	  boolean isLessThan = x < y; //false
	  boolean isNotEqual = x != y; //true
	  
	  System.out.println("Is Equal: "+isEqual);
	  System.out.println("is Greater Than: "+isGreaterThan);
	  System.out.println("Is less than: "+isLessThan);
	  System.out.println("Is Not Equal: "+isNotEqual);
      
  }
  void meth2()
  {
	  boolean p = true, q = false;
	  boolean logicalAnd = p && q; //
	  boolean logicalOr = p || q; 
	  boolean logicalNotP = !p;
	  boolean logicalNotQ = !q;
      
	  System.out.println("Logical AND : "+logicalAnd);
	  System.out.println("Logical Or : "+logicalOr);
      System.out.println("Logical NOT of P : "+logicalNotP);
      System.out.println("Logical NOT of Q : "+logicalNotQ);
  }
  public static void main(String[] args)
  {
	OpratorTest3 ot3 = new OpratorTest3();
	ot3.meth1();
	System.out.println("======================");
	ot3.meth2();
	
  }
  
}
