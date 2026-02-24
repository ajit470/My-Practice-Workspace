package CollectionPrograms;
import java.util.*;
public class LinkedListTest1 
{
  void meth1()
  {
	  LinkedList<Object> ll = new LinkedList<Object>();
      ll.add(10); //insertion order is maintain
      ll.add("java");
      ll.add(10);
      ll.add(null);
      ll.add(true);
      ll.add('A');
      ll.add(200);
      
      System.out.println(ll+" ");
      
      System.out.println("\nReteriving data by using for-each loop");
      for(Object o:ll)
    	  System.err.print(o+" ");
      System.out.println();
//      System.out.println("\nReteriving data by using for loop");
//      for(int i=0;i<=ll.size()-1;i++)
//    	  System.out.print(ll.get(i)+" ");
      
      System.out.println("\n\nReteriving data by using ListIterator");
      ListIterator<Object> li=ll.listIterator(ll.size()-1);
      
//      `
    	  
      
      System.out.println();
      while(li.hasPrevious())
      {
    	  System.out.print(li.hasPrevious()+" ");
  
      }
  }
  public static void main(String[] args) 
  {
	LinkedListTest1 llt = new LinkedListTest1();
	llt.meth1();
  }
}
