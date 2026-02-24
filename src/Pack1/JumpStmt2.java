package Pack1;

public class JumpStmt2 
{
  void meth1()
  {
	  int i = 0, j = 0;  //
	  while (i < 3)  //0<3  1 < 3  2 < 3
	  {
		  do
		  {
			  j++;  //j=1 j=2 j=3 j=4
			  System.out.print(j + " "); //1 2 3 4
		  }
		  while (j < 2); // 1<2  2 < 2  3 < 3
		  i++; //i =0 i=1 i=2
	  }
  }
  public static void main(String[] args) {
	new JumpStmt2().meth1();
}
}
