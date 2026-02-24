package Pack1;

public final class FinalMeth //final classes cant be inherited
{
	  final int i = 10; //final variable is a constant
	  
      final void meth1() //cant be Overridden but we can inherit
      {
    	//  System.out.println(i++);  //C.E
    	  System.out.println("meth1() called");
      }
}

//NOTE
    //private methods we cannot inherit so we cannot override
    //final method we can inherit but we cannot override

//Q) what is the difference between final vs finally vs finalize()
