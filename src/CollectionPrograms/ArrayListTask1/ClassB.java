package CollectionPrograms.ArrayListTask1;
import java.util.*;
public class ClassB 
{
  void meth1()
  {
	  System.out.println("Passing user defined class Object into ArrayList");
	  
	  ArrayList<ClassA> al = new ArrayList<ClassA>();
	  
	  ClassA emp1 = new ClassA("Athena",10000,"Java");
	  ClassA emp2 = new ClassA("Fathima",30000,"Oracle");
	  ClassA emp3 = new ClassA("Lakshmi",70000,"Spring");
	  
	  al.add(emp1);
	  al.add(emp2);
	  al.add(emp3);
	  
	  al.add(new ClassA("Cristine",6500,"DevOps"));
	  System.out.println(al);
	  
	  System.out.println("\nReterning the data by using Iterator\n");
	  
	  Iterator<ClassA> i = al.iterator();
	  while(i.hasNext())
	  {
		  System.out.println(i.next());
	  }
  }
  public static void main(String[] args) 
  {
	ClassB bobj = new ClassB();
	bobj.meth1();
  }
}
