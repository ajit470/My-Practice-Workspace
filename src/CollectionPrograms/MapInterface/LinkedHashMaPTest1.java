package CollectionPrograms.MapInterface;

import java.util.LinkedHashMap;


public class LinkedHashMaPTest1 
{
	 void meth1()
	  {
		  System.out.println("Implementing HashMamp");
		  LinkedHashMap<Object,Object> lhm = new LinkedHashMap<Object,Object>();
		  lhm.put(101,"Java"); //Insertion order is not maintain
		  lhm.put("java","Java"); //Heterogeneous key & values are allowed 
		  lhm.put(null,null); // null keys & values are allowed
		  lhm.put('A',1000); //Duplicate are allowed
		  lhm.put(true,"Oracle");//Available from 1.2v [Lwoad factor : 0.75]
		  lhm.put(105,"Oracle"); //capacity is 16
		  lhm.put(101,"AWS"); //Size increase by DOUBLE
		  lhm.put(109,200);//It is not synchronized
	      System.out.println("lhm : "+lhm);
	  }
	 public static void main(String[] args) 
    {
		 LinkedHashMaPTest1 lhmt1 = new LinkedHashMaPTest1();
		 lhmt1.meth1();
   	}
		  
}
