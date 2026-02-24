package CollectionPrograms.MapInterface;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.TreeSet;

public class HashTableTest1
{
  void meth1()
  {
	  System.out.println("Implementing HashTable");
	  Hashtable<Object,Object> ht = new Hashtable<Object,Object>();
	  ht.put(101,"Java"); //Insertion order is not maintain
	  ht.put("Java","Java"); //Heterogeneous keys & heterogeneous values are allowed
	  ht.put(100,"Spring"); //Null keys & null values not allowed
	  ht.put(103,1000); //Duplicate values are allowed
	  ht.put('A',"Oracle"); //It available from java 1.0v [It is LEGACY CLASS]
	  ht.put(109,2000); //It default capacity is 11 
	  ht.put(201,"HTML"); //Size increases by DOUBLE
	  ht.put(10,"AWS"); //It is synchronized
	  
	  System.out.println(ht);
//	  
//	  System.out.println("Reteriving all the keys in Descending order");
//	  TreeSet<Object> ts1 = new TreeSet<Object>(ht.keySet());
//	  Iterator<Object>i1 = ts1.descendingIterator();
//	  ArrayList<Object> al1 = new ArrayList<Object>();
//	  while(i1.hasNext())
//      {
//    	  Object o=i1.next();
//    	 // System.out.println(o+" "+tm.get(o));
//    	  System.out.println(o+" "+al1.add(o));
//      }
//      System.out.println("---------------");
//      Iterator<Object> i2 = al1.iterator();
//      while(i2.hasNext())
//      {
//    	  Object o = i2.next();
//    	  System.out.println(o+"<=====>"+ht.get(o));
//      }
  }
  public static void main(String[] args) 
  {
 	HashTableTest1 htt = new HashTableTest1();
 	htt.meth1();
  }
}
