package CollectionPrograms.MapInterface;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import java.util.TreeSet;

public class TreeMapTest1 
{
	void meth1()
	  {
		  System.out.println("Implementing TreeMap");
		  TreeMap<Object,Object> tm = new TreeMap<Object,Object>();
		  tm.put(101,"Java"); //Insertion order is not maintain but sorting order of key is maintain
		  tm.put(104,"Java"); //Heterogeneous keys are not allowed & Heterogeneous values are allowed 
		  tm.put(106,null); // null keys are not allowed but null values allowed
		  tm.put(103,1000); //Duplicate values are allowed
		  tm.put(102,"Oracle");//Available from 1.2v 
		  tm.put(109,2000); //capacity is 16
		  tm.put(105,"Oracle"); //Size increase by DOUBLE
		  tm.put(107,"AWS");//It is not synchronized
	      System.out.println("tm : "+tm);
	      
	      System.out.println("Reteriving all the keys in descending order");
	      
	      TreeSet<Object> ts1 = new TreeSet<Object>(tm.keySet());
	      Iterator<Object>i1 = ts1.descendingIterator();
	      ArrayList<Object> al = new ArrayList<Object>();
	      while(i1.hasNext())
	      {
	    	  Object o=i1.next();
	    	 // System.out.println(o+" "+tm.get(o));
	    	  System.out.println(o+" "+al.add(o));
	      }
	      System.out.println("---------------");
	      Iterator<Object> i2 = al.iterator();
	      while(i2.hasNext())
	      {
	    	  Object o = i2.next();
	    	  System.out.println(o+"<=====>"+tm.get(o));
	      }
	  }
	public static void main(String[] args) 
	{
    	TreeMapTest1 tmt = new TreeMapTest1();
    	tmt.meth1();
	}
}
