package CollectionPrograms.VectorTesting;
import java.util.*;
public class ClassA
{
  void meth1()
  {
  System.out.println("Implementing Vector\n");
  
  Vector <Object>v=new Vector<Object>();
  
  v.add(10); //Insertion order is maintained
  v.add("Java"); //Heterogeneous data is allowed
  v.add(null); //null value is allowed
  v.add(10); //Duplicate are allowed
  v.add('A'); //It is Available from java 1.0 [It is a Lagacy Class]
  v.add(true);//Its default capacity is 10
  v.add(66);//Its size increase by DOUBLE
  v.add(1);//It is Synchronized
  
  System.out.println(v);
  
  System.out.println("\ncapacity() : "+v.capacity());
  System.out.println("size() : "+v.capacity());
  
  v.add(3,100);
  System.out.println(v);
  v.set(6,false);
  System.out.println(v);
  v.add(5);
  v.add(v.size()-1,500);
  System.out.println(v);
  
  System.out.println("\ncapacity() : "+v.capacity());
  System.out.println("size() : "+v.size());
  
  System.out.println("\nReteriving the elements by for loop ");
  for(int i=0;i<=v.size()-1;i++)
	  System.out.print(v.get(i)+" ");
  System.out.println();
  
  for(int i=v.size()-1;i>=0;i--)
	  System.out.print(v.get(i)+" ");
  
  System.out.println("\n\nReteriving the data by using foreach loop");
  for(Object o:v)
	  System.out.print(o + " ");
  System.out.println();
  
  System.out.println("\nReteriving the element by using Enumeration  Interface");
  Enumeration<Object> e=v.elements();
  while(e.hasMoreElements())
  {
	  System.out.print(e.nextElement()+" ");
  }
  
  System.out.println("\n\nReteriving the elements by using Iterator");
  Iterator<Object> i=v.iterator();
  while(i.hasNext())
  {
	  System.out.print(i.next()+" ");
  }
  
  ArrayList<Object> al=new ArrayList<Object>();
  //al.addAll(v);  // 1st Way
  for(Object o:v)  // 2nd Way
	  al.add(o);
  
  System.out.print("\n\nVector : "+v);
  System.out.println("\n\nArrayList :"+al);
  }
  void meth2()
  {
	System.out.println("Passing User define Class Object into Vector");
	
	Vector<Employee1> v = new Vector<Employee1>();
	
	v.add(new Employee1("Kishan",90000,"Java"));
	v.add(new Employee1("John",80000,"AWS"));
	v.add(new Employee1("Athena",70000,"Spring"));
	
	Enumeration<Employee1> e = v.elements();
	while(e.hasMoreElements())
	{
		//System.out.println(e.nextElement());
	      Employee1 emp=e.nextElement();
	      String s=emp.getEmpName();
	      System.out.println(s+"===>"+s.length());
	      
	}

  }
  public static void main(String[] args) 
  {
	ClassA aobj = new ClassA();
	aobj.meth1();
	aobj.meth2();
  }
}
