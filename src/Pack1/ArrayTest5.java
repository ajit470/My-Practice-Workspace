package Pack1;
import java.util.Arrays;
public class ArrayTest5 
{
 int[] meth1()
 {
	 int arr[]= {2,2,3};
	 for(int i=0; i<=arr.length-2;i++)
	 {
		 if(arr[i]==2 && arr[i+1]==3)
		 {
			 arr[i+1]=0;
		 }
	 }
	 return arr;
 }
 public static void main(String[] args) 
 {
	 ArrayTest5 at5 = new ArrayTest5();
	 int result[]=at5.meth1();
	 System.out.println(Arrays.toString(result));
 }
}
