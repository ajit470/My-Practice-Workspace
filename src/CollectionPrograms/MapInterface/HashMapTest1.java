package CollectionPrograms.MapInterface;

import java.util.*;
import java.util.Map.Entry;

public class HashMapTest1 
{
  void meth1()
  {
	  System.out.println("Implementing HashMamp");
	  HashMap<Object,Object> map = new HashMap<Object,Object>();
	  map.put(101,"Java"); //Insertion order is not maintain
	  map.put("java","Java"); //Heterogeneous key & values are allowed 
	  map.put(null,null); // null keys & values are allowed
	  map.put('A',1000); //Duplicate are allowed
	  map.put(true,"Oracle");//Available from 1.2v [Lwoad factor : 0.75]
	  map.put(105,"Oracle"); //capacity is 16
	  map.put(101,"AWS"); //Size increase by DOUBLE
	  map.put(109,200);//It is not synchronized
	  
	  System.out.println(map);
	  
	  System.out.println("map.get(105) : "+map.get(105));
	  map.put(105, "HTML");
	  System.out.println("map.get('A') : "+map.get('A'));
	  System.out.println("\n"+map);
      
	  
	  System.out.println();
	  ArrayList<Object> al = new ArrayList<Object>(map.keySet());
	  LinkedList<Object> ll = new LinkedList<Object>(map.keySet());
	  Vector<Object> v = new Vector<Object>(map.keySet());
	  HashSet<Object> hs = new HashSet<Object>(map.keySet());
	  LinkedHashSet<Object> lhs = new LinkedHashSet<Object>(map.keySet());
	  
	  System.out.println("al : "+al);
	  System.out.println("ll : "+ll);
	  System.out.println("v : "+v);
	  System.out.println("hs : "+hs);
	  System.out.println("lhs : "+lhs);
	  System.out.println("\n\n");
	  for(Object o:al)
	  {
		  System.out.println(o+" "+map.get(o));
	  } 
	  
	  System.out.println("\nBy using entrySet");
	  ArrayList<Object> al2 = new ArrayList<Object>(map.entrySet());
	  Iterator<Object> i = al2.iterator();
	  while(i.hasNext())
	  {
	  System.out.println(i.next());
	  }
  }
  public static void main(String[] args) 
  {
	  HashMapTest1 hmt = new HashMapTest1();
      hmt.meth1();
  }
}
