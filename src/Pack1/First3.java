package Pack1;

public class First3
{
 String meth1(int x, String s)
 {
	 System.out.println("hi");
	 System.out.println(x+12);
	 return s+ "is awesome";
 }
 public static void main(String[] args) 
 {
	First3 f3 = new First3();
	String result = f3.meth1(3, "java ");
	System.out.println("result :"+result);
}
 
}
