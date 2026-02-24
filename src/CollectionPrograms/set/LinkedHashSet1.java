package CollectionPrograms.set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;

public class LinkedHashSet1 
{
	  void meth1()
	  {
		  LinkedHashSet<Object> lset = new LinkedHashSet<Object>();
		  lset.add(10); //Insertion order is maintain 
		  lset.add("java"); //Heterogeneous data is allow
		  lset.add(null); //null value is allowed
		  lset.add(10); //duplicate are not allowed
		  lset.add('A');
		  lset.add(false);// its default capacity is 16
		  lset.add(1); // its size increase by DOUBLE
		  lset.add(99); //it is not synchronized
		  
		  System.out.println(lset);
		  
		  System.out.println("size() : "+lset.size());
		 // System.out.println("get() : "+lset.get(1)); //we cant use get() on set implemented classes
		  
		  System.out.println("\nReteriving the data by using for-each loop");
		  for(Object o:lset)
			  System.out.print(o+" ");
		  
		  System.out.println("\n\nReteriving the data by using Iterator Interface");
		  Iterator<Object> i = lset.iterator();
		  while(i.hasNext())
			  System.out.print(i.next()+" ");
		  
		  System.out.println();
		  System.out.println("\n\nReteriving the data in reverse order by using ListIterator Interface");
		  ArrayList<Object> al = new ArrayList<Object>(lset);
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
		  LinkedHashSet1 lhst1 = new LinkedHashSet1();
		  lhst1.meth1();
	  }
}
