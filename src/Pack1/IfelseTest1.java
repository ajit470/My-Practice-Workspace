package Pack1;

public class IfelseTest1 
{
    void meth1(int i)
    {
    	System.out.println("----meth1()----");
    	if(!(i<='A'))
    	{
    		System.out.println("if block executed");
    	}
    	System.out.println("meth1() execution completed");
    }
    void meth2(int i)
    {
    	System.out.println("----meth2()----");
    	if(i<=5)
    	    System.out.println("if block executed");
    		System.out.println("meth2() execution completed");
    }
    void meth3(int i, int num) //i=1 num=9
    {
    	System.out.println("----meth3()---");
    	if(i<=5)
    	{
    		if(num%2==0)
    		{
    			System.out.println(num+ "is even");
    		}
    		else
    		{
    			System.out.println(num+" is odd");
    		}
    	}
    	System.out.println("meth3() execution completed");
    }
    void meth4(int i)
    {
    	System.out.println("----meth4()----");
    	if(i<=5)
    	{
    		System.out.println("if block executed");
    		System.out.println("HI");
    	}
    	else
    	
    		System.out.println("else block executed");
         	System.out.println("Hello");	
    	    System.out.println("meth4() execution completed");
    	
    }
    void meth5(int i)
    {
    	System.out.println("----meth5()----");
    	if(true)
    	{
    		System.out.println("if block executed");
    	}
    	else
    	{
    		System.out.println("else block executed");
    	}
    	System.out.println("meth5() execution completed");
    }
    void meth6(int num)
    {
    	System.out.println("----meth6()----");
    	if(num>0)
    	{
    		System.out.println(num+" is positive");
    	}
    	else if(num<0)
    	{
    		System.out.println(num+" is negative");
    	}
    	else
    	{
    		System.out.println(num+ "is equal to 0");
    	}
    	System.out.println("meth6() execution completed");
    }
    public static void main(String[] args) 
    {
	  IfelseTest1 it1 = new IfelseTest1();
	  it1.meth1('a');
	  System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-\n");
	  it1.meth2(50);
	  System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-\n");
	  it1.meth3(1, 9);
	  System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-\n");
	  it1.meth4(1);
	  System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-\n");
	  it1.meth5(1000);
	  System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-\n");
	  it1.meth6(0);
	}
}
