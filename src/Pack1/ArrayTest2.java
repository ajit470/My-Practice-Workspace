package Pack1;

public class ArrayTest2 
{
	void meth1()
	{	
	//  int arr1[]=new int [0];
	 // System.out.println("arr1 length :"+arr1.length);
	  
	//  arr1[0]=100;
	//  System.out.println(arr1[0]);//it generate ArrayIndexOutOfBoundsException
	
	 // int arr2[]=new int[-5]; //it generate NegativeArraySizeException
	 // System.out.println("arr2 length :"+arr2.length);
	  
	 // boolean arr3[]=new boolean[2147483647]; //maximum length
	  
	  float arr4[]=new float['A'];
	  System.out.println("arr4 + " +arr4.length);
	}
   public static void main(String[] args) 
   {
     ArrayTest2 ar2 = new ArrayTest2();
     ar2.meth1();
   }   
}
