package Pack1;

public class First1 
{
  public static void main(String[] args) 
  {
	First1 aobj1=new First1();
	First1 aobj2=new First1();
	
	System.out.println("aobj1 : "+aobj1.getClass());
	System.out.println("aobj1 : "+aobj2.getClass()+"\n");
	
	System.out.println("aobj2 : "+aobj1.toString());
	System.out.println("aobj2 : "+aobj2.toString());
  }
}


/* 
   1) getClass()
         It is going to provide FullyQualifiedClassName
         
         
   2) toString()
        
 */ 
