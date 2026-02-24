package SortingProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.TreeSet;

public class ClassA
{
   void meth1()
   {
	   int arr[]= {1,5,6,7,8,9,4,3,2};
	   System.out.println("Before sorting an Array : "+Arrays.toString(arr));
	   Arrays.sort(arr);
	   System.out.println("After sorting an Array : "+Arrays.toString(arr)+"\n");
	   
	   ArrayList<Integer> al = new ArrayList<Integer>();
	   al.add(10);
	   al.add(50);
	   al.add(30);
	   al.add(40);
	   al.add(20);
	   System.out.println("Before sorting ann ArrayList : "+al);
       System.out.println("Sorting ArrayList by using TreeSet : "+new TreeSet<Integer>(al));
       System.out.println("Original ArrayList: "+al+"\n");
       Collections.sort(al);
       System.out.println("After sorting ArrayList By using Collections : "+al);
       
       
   }
   
   public static void main(String[] args) 
   {  
	ClassA aobj = new ClassA();
	aobj.meth1();
  }
}
