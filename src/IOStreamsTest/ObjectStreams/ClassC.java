package IOStreamsTest.ObjectStreams;
import java.io.*;
public class ClassC  
{
  public static void main(String[] args) throws Exception
  {
	System.out.println("performing serialization\n");
	ClassA aobj1 = new ClassA();
	System.out.println(aobj1.a+" "+aobj1.b);
	
	ClassB bobj1 = new ClassB();
	System.out.println(bobj1.x+" "+bobj1.y);
	
	ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("E:\\CoreJava\\Data.ser"));
	System.out.println("\nConnection Created");
	
	oos.writeObject(aobj1);
	oos.writeObject(bobj1);
	
	System.out.println("serialization completed");
	
	System.out.println("performin de-serialization!!!");
	ObjectInputStream ois = new ObjectInputStream(new FileInputStream("E:\\CoreJava\\Data.ser"));
	System.out.println("Connection created");
	
	ClassA aobj2 = (ClassA)ois.readObject();
	System.out.println(aobj2.a+" "+aobj2.b);
	
	ClassB bobj2 = (ClassB)ois.readObject();
	System.out.println(bobj2.x+" "+bobj2.y);
	
	oos.close();
    ois.close();
	
  }
}
