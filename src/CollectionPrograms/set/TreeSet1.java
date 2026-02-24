package CollectionPrograms.set;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class TreeSet1 
{
	 void meth1()
	  {
		  TreeSet<Object> ts = new TreeSet<Object>();
		  ts.add(10); //Insertion order is maintain 
		  ts.add(22); //Heterogeneous data is allow
		//  ts.add(null); //null value is not allowed
		  ts.add(10); //duplicate are not allowed
		  ts.add(44);
		  ts.add(77);// its default capacity is 16
		  ts.add(12); // its size increase by DOUBLE
		  ts.add(99); //it is not synchronized
	      
		  System.out.println(ts+"\n");
		  
		  System.out.println("size() : "+ts.size());
		  //System.out.println("get() : "+ts.get(1)); //we cant use get() on set implements classes
		  
		  System.out.println("\nReteriving the data in descending order");
		  Iterator<Object> i = ts.descendingIterator();
	      while(i.hasNext())
	      {
	    	  System.out.print(i.next()+" ");
	    	  
	      }
	      
	      System.out.println("\n\nheadSet() : "+ts.headSet(44));
	      System.out.println("tailSet() : "+ts.tailSet(44));
	  }
	 public static void main(String[] args) 
	 {
		TreeSet1 ts1 = new TreeSet1();
		ts1.meth1();
   	}
}
