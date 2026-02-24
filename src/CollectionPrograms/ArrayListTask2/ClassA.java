package CollectionPrograms.ArrayListTask2;
import java.util.*;



public class ClassA
{
 ArrayList<Student> meth1(ArrayList<String> al1,boolean arr[],ArrayList<Integer>al2)
 {
   System.out.println("------------Task 1---------");
   for(int i=al1.size()-1;i>=0;i--)
	   System.out.println(al1.get(i)+" ");
   
   System.out.println("-----------Task 2---------");
   for(boolean data:arr)
	   System.out.println(data +" ");
   
   System.out.println("\n\n--------------Task 3 ------------");
   ArrayList<Integer> al3 = new ArrayList<Integer>();
   for(int i = al2.size()-1;i>=0;i--)
	   al3.add(al2.get(i));
   System.out.println("al3 : "+al3);
   
   System.out.println("\n\n--------Task 4 -----------");
//   ArrayList<Student> al4 = new ArrayList<Student>();
//   al4.add(new Student("Ajit","Computer Science",83));
//   al4.add(new Student("Shahruk","Computer Science",85));
//   al4.add(new Student("Swapy","Computer Science",87));;
//   System.out.println(al4+" ");
   
   return null;	 
 }
 public static void main(String[] args) 
 {
   ClassA aobj = new ClassA();
   Student std1 = new Student("ajit","computer Science",83);
   Student std2 = new Student("Shahruk","computer Science",85);
   Student std3 = new Student("Swapnil","computer Science",87);
   
   ArrayList<String> input1=new ArrayList<String>();
   input1.add("India");
   input1.add("Cannada");
   input1.add("England");
   
   boolean input2[]= {true, false, true};
   
   ArrayList<Integer> input3 = new ArrayList<Integer>();
   input3.add(10);
   input3.add(20);
   input3.add(30);
   
   ArrayList<Student> result = aobj.meth1(input1,input2,input3);
 }
}
