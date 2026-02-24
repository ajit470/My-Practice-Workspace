package Pack1;

public class Incr4
{
 void meth1()
 {
	 int x = 10;
	 System.out.println("Before x: "+x); //10
	 x=x++; //x=10;
	 System.out.println("After x : "+x+"\n");  //10
	 
	 int y = 20;
	 System.out.println("Before y : "+y); //20;
	 int z=y++; // z=20   y=21;
	 System.out.println("After y : "+y); //21;
	 System.out.println("z value : "+z+"\n"); //20
	 
	 int i=50;
	 System.out.println("Before i : "+i);//50;
	 i=i++ + ++i; //i=50 + 52=102;
	 System.out.println("After i : "+i+"\n"); //102
	 
	 int k=100;
	 System.out.println("Before k : "+k); //100
	 k=k++ +10; // k=100+10=110
	 System.out.println("After k : "+k+"\n"); //110
	 
	 int m=100;
	 System.out.println("Before m : "+m); //100
	 m=++m +10; // m=101+10=111
	 System.out.println("After m : "+m+"\n"); //111
	 
	 System.out.println("Sum : "+(x+y+z+i+k+m));
	 
 }
 public static void main(String[] args) 
 {
   Incr4 in4 = new Incr4();
   in4.meth1();
 }
}
