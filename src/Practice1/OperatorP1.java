package Practice1;

public class OperatorP1 
{
    void meth1()
    {
    	int x = 50; 
    	int y = 10;
     	System.out.println(x++); 
    	System.out.println(++x);
        System.out.println(x--);
        System.out.println(--x);
    }
    void meth2(int a, int b)
    {
    	System.out.println("a + b : " +(a+b));
    	System.out.println("a - b : " +(a-b));
    	System.out.println("a / b : " +(a/b));
    	System.out.println("a % b : " +(a%b));
    }
    public static void main(String[] args) 
    {
	   OperatorP1 op1 = new OperatorP1();
	   op1.meth1();
	   System.out.println("=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=");
	   op1.meth2(20, 2);
	}
 }
