package CollectionPrograms;
import java.util.*;
public class ArrayListTest1 
{
  void meth1()
  {
  ArrayList<Integer> al = new ArrayList<Integer>();
  al.add(10); // insertion Order Is maintain
  al.add(33); 
  al.add(null);
  al.add(10);
  al.add(66);
  al.add(13);
  al.add(11);
  al.add(100);
  
  System.out.println("al : "+al);
  
  System.out.println("\nsize() : "+al.size());
  System.out.println("get() : "+al.get(0));
  System.out.println("get() : "+al.get(al.size()-3));
  
  System.out.println("\nReteriving data in forward direction by using for loop");
  for(int i=0; i<=al.size()-1; i++)
  {
	  System.out.print(al.get(i)+" ");
  }
  
  System.out.println("\n\nreteriving data in backward direction using for loop");
  for(int i=al.size()-1;i>=0;i--)
  {
	  System.out.print(al.get(i)+" ");
  }
  
  System.out.println("\n\nReteriving the data by using foreach loop");
  for(Object o:al) //(or) for(integer o:al) (or) for(int o:al)
  {
	  System.out.print(o+" ");
  }
  
  System.out.println("\n\nReteriving data by using Iterator loop");
  Iterator<Integer> i=al.iterator();
  while(i.hasNext())
  {
	  System.out.print(i.next()+" ");
  }
  
  System.out.println("\n\n-------------METHODS-------------");
  System.out.println("isEmpty() : "+al.isEmpty());
  //al.clear();
  System.out.println("isEmpty() : "+al.isEmpty());
  System.out.println("contains() : "+al.contains(100));
  
  ArrayList<Integer> al2 = new ArrayList<Integer>();
  al2.add(10);
  al2.add(100);
  System.out.println("containsAll() : "+al.containsAll(al2));
  System.out.println("Before : "+al);
  al.addAll(1,al2);
  System.out.println("After : "+al);
  al.set(1, 555);
  System.out.println("After : "+al);
  System.out.println("remove() : "+al.remove((Object)100));
  //System.out.print(al);
  //System.out.println("retainAll() : "+al.retainAll(al2));
  System.out.println("After : "+al);
  }
  public static void main(String[] args) 
  {
	  ArrayListTest1 alt = new ArrayListTest1();
	  alt.meth1();
  }
}
