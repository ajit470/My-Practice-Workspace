package Pack1;

import java.util.Arrays;

public class ArrayTest4 
{
  String[] meth1(int arr[])
  {
	 System.out.println("arr : "+Arrays.toString(arr)+"(length : "+arr.length+")");
	 String data[]= {"hi", "hello","java"};
	  return data;
//	  return new String[] {"hi", "hello","java"};
  }
  public static void main(String[] args) 
  {
	  ArrayTest4 at4 = new ArrayTest4();
	
	//  at4.meth1(new int[] {10,20,30});  //1st way
	  
	  int input[]= {10,20,30};
	  String result[]=at4.meth1(input); //2nd way
	  System.out.println("result : "+Arrays.toString(result));
  }   
}
