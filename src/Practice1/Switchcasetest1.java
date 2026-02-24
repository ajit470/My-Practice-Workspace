package Practice1;

public class Switchcasetest1 
{
   void meth1(int x, int y, char operator)
   {
	 switch(operator)
	 {
	   case '+':
		   System.out.println("Addition : "+(x+y));
		   break;
	   case '-':
		   System.out.println("Substraction : "+(x-y));
		   break;
	   case '*':
		   System.out.println("Multiplication : "+(x*y));
		   break;
	   case '/':
		   System.out.println("Division : "+(x/y));
		   break;
	    default:
	    	System.out.println("invalid");
	 }
   }
   public static void main(String[] args) 
   {
	   Switchcasetest1 st1 = new Switchcasetest1();
	   st1.meth1(2, 8, '/');		   
   }
}
