package CollectionPrograms.Queue;
import java.util.*;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListQuueue1 
{
  public void meth1()
  {
	  System.out.println("meth1() called\n");
	  
	  LinkedList<Object> ll1 = new LinkedList<Object>(); // 1st LinkedList Object
	  ll1.add(10);
	  ll1.offer(20);
	  System.out.println(ll1);
	  
	  List<Object> ll2 = new LinkedList<Object>(); //2nd linkedlist Object
      ll2.add(100);
//      ll2.offer(200); // C.E because of accessing Queue interface method
      System.out.println("\n"+ll1);
  }
  public static void main(String[] args) 
  {
	  LinkedListQuueue1 llq1 = new LinkedListQuueue1();
	  llq1.meth1();
  }
  
}
/*
    COLLECTION ==> add() ==> It add the element
    
    LIST ==> add() ==> It adds the elements
      ArrayList
      LinkedList
      Vector
      
    
    QUEUE ==> offer() ==> It adds the elements
    LinkedList
    PriorityQueue
*/