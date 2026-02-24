package Pack1;

public class SwitchTest1 
{
   void meth1(String name, int age, int gender)
   {
	   System.out.println("Implementing Switch case\n");
	   
	   final int i = 400;
	   
	   byte b=30;
	   switch(b+35-5)
	   {
	   case 10:
		   System.out.println("case 10 executed");
		   break;
	   case 20:
		   System.out.println("case 20 executed");
		   break;
	   case 'A'-5:
		   System.out.println("case 60 executed");
		   System.out.println("int & char both are compatable datatype");
		   
		   switch(gender)
		   {
		   case 'M','m':
			   System.out.println("user is male");
		       if(age>=29)
		       System.out.println(name+ " you are eligible");
		       else
		        System.out.println(name+ " you need to wait for "+(29-age)+ " years");
		       break;
		       
		   case 'F','f':
			   System.out.println("user is female");
		       if(age>=26)
		        System.out.println(name+ " you are eligible"); 
		       else
		    	   System.out.println(name+ " you need to wait for "+(26-age)+ " years");
		       
		   }
	   case i:
		   System.out.println("case 400 executed");
		   break;
	   case 50:
		   System.out.println("case 50 executed");
		   break;
		   default:
			   System.out.println("Default case got executed");
			   System.out.println("Invalid data");
	   }
   }
   public static void main(String[] args) 
   {
	SwitchTest1 s1 = new SwitchTest1();
	s1.meth1("Ajit", 21, 'm');
   }
}
