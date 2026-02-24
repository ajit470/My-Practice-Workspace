package CollectionPrograms.set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;

public class HashSetTest1 
{
  void meth1()
  {
	  HashSet<Object> set = new HashSet<Object>();
	  set.add(10); //Insertion order is not maintain 
	  set.add("java"); //Heterogeneous data is allow
	  set.add(null); //null value is allowed
	  set.add(10); //duplicate are not allowed
	  set.add('A');
	  set.add(false);// its default capacity is 16
	  set.add(1); // its size increase by DOUBLE
	  set.add(99); //it is not synchronized
	  
	  System.out.println(set);
	  
	  System.out.println("size() : "+set.size());
	 // System.out.println("get() : "+set.get(1)); //we cant use get() on set implemented classes
	  
	  System.out.println("\nReteriving the data by using for-each loop");
	  for(Object o:set)
		  System.out.print(o+" ");
	  
	  System.out.println("\n\nReteriving the data by using Iterator Interface");
	  Iterator<Object> i = set.iterator();
	  while(i.hasNext())
		  System.out.print(i.next()+" ");
	  
	  System.out.println();
	  System.out.println("\n\nReteriving the data in reverse order by using ListIterator Interface");
	  ArrayList<Object> al = new ArrayList<Object>(set);
	  ListIterator<Object> li = al.listIterator(al.size());
	  while(li.hasPrevious())
	  {
		  System.out.print(li.previous()+" ");
	  }
	  
	  ArrayList<Integer> al2 = new ArrayList<Integer>();
	  al2.add(10);
	  al2.add(10);
	  al2.add(10);
	  al2.add(10);
	  al2.add(10);
	  
	  HashSet<Integer> hs = new HashSet<Integer>(al2);
	  
	  System.out.println("\n\nal2 : "+al2+"===>"+al2.size());
	  System.out.println("hs : "+hs+"===>"+hs.size());
  }
  public static void main(String[] args) 
  {
	  HashSetTest1 hst1 = new HashSetTest1();
	  hst1.meth1();
  }
}
