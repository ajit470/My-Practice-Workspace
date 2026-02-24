 /*WAP Take values of length and breadth of a rectangle 
 from parameterized method and check if it is square
 or not*/
package Practice1;

public class Ifelsetest2 
{
  void square(int length, int breadth)
  {
	if(length == breadth)
		System.out.println("it is asquare");
	else
		System.out.println("it is a rectangle");
  }
  public static void main(String[] args) 
  {
	Ifelsetest2 i1 = new Ifelsetest2();
	i1.square(8, 4);
  }
}
