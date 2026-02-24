package Pack1;

public class Task1
{
    public String meth1() //main()
    {
    	System.out.println(35);
    	return new Task1().meth3(new Task1().meth2())+new Task1().meth4("here ");
    }
    public int meth2()
    {
    	System.out.println(25);
    	return 25+5;
    	
    }
    public String meth3(int a)
    {
    	System.out.println(15);
    	return "is ";
    }
    public String meth4(String s)                
    {
    	System.out.println(45);
    	System.out.print(s);
    	return "awesome";
    }
    public static void main(String[] args) 
    {
	  Task1 T = new Task1();
	  System.out.print("java "+T.meth1());
	}
}
