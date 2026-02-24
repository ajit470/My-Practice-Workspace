package CollectionPrograms.Queue;

import java.util.PriorityQueue;

public class PriorityQueueTest1
{
   public void meth1()
   {
	   System.out.println("Implementing PriorityQueue");
	   
	   PriorityQueue<Object> pq = new PriorityQueue<Object>();
	   pq.add(25); //Insertion order is 
	   pq.offer(220); //Heterogeneous data is not allowed
//	   pq.offer(null); //Null value is not allowed
	   pq.offer(29); //Duplicates are allowed
	   pq.offer(44); // It is available from java 1.5v
	   pq.offer(44); //Default capacity is 11
	   pq.offer(58); // Its size increase by DOUBLE
	   pq.offer(6); // It is not synchronized
       
	   System.out.println(pq);
	   
	   System.out.println("\nremove() : "+pq.remove());
	   System.out.println("\nremove() : "+pq.remove());
	   System.out.println("\nremove() : "+pq.remove());
	   
	   System.out.println(pq);
	   
	   System.out.println("\npoll() : "+pq.poll());
	   System.out.println(pq);
	   System.out.println("\npoll() : "+pq.poll());
	   System.out.println(pq);
	   
//	   pq.clear();
//	   System.out.println(pq);
	   
	   System.out.println("\npeek() : "+pq.peek());
	   System.out.println(pq);
	   
	   System.out.println("\n\npeek() : "+pq.peek());
	   System.out.println(pq);
   }
   public static void main(String[] args) 
   {
	   PriorityQueueTest1 pqt1 = new PriorityQueueTest1();
	   pqt1.meth1();
   }
}
