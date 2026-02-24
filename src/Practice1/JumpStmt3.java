package Practice1;

public class JumpStmt3 
{
  String meth1(int a, int b, int c)
  {
	  String result;
	  if(a>b)
	  {
		  if(b>c)
		  {
			  result="a > b > c";
		  }
		  else if(a > c)
		  {
			  result = "a > c > b";
		  }
		  else
		  {
			  result = "c > a > b";
		  }
	  }
	  else
	  {
		  if(a>c)
		  {
			  result = "b > a > c";
		  }
		  else if(b > c)
		  {
			  result = "b > c > a";
		  }
		  else
		  {
			  result = "c > b > a";
		  }
	  }
	  if(a == b)
	  {
		  if(b == c)
		  {
			  result = "a == b == c";
		  }
		  else if(a > c)
		  {
			  result = "a == b > c";
		  }
		  else
		  {
			  result = "c > a == b";
		  }
	  }
	  else if(b == c)
	  {
		  if(a > b)
		  {
			  result = "a > b == c";
		  }
		  else
		  {
			  result = "b == c > a";
		  }
	  }
	  else if(a == c)
	  {
		  if(a > b)
		  {
			  result = "b > a == c";
		  }
		  else
		  {
			  result = "a == c > b";
		  }
	  }
	  return result;
  }
  public static void main(String[] args) 
  {
	  JumpStmt3 js3 = new JumpStmt3();
	  System.out.println(js3.meth1(3, 2, 1));
	  System.out.println(js3.meth1(1, 2, 3));
	  System.out.println(js3.meth1(2, 3, 1));
	  System.out.println(js3.meth1(1, 1, 1));
	  System.out.println(js3.meth1(2, 2, 3));
	  System.out.println(js3.meth1(3, 1, 1));
	  System.out.println(js3.meth1(1, 3, 2));
	  System.out.println(js3.meth1(2, 1, 2));
  }
}
