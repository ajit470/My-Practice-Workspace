package IOStreamsTest;
import java.io.*;
public class BuferedStreamTest 
{
//	by using BufferedByteStream
  void FileOperation1() throws Exception
  {
	System.out.println("Reading the data from a file by using BuferedByteStream");
	BufferedInputStream bit =new BufferedInputStream(new FileInputStream("E:\\CoreJava\\file1.txt"));
    System.out.println("connection created");
    int i;
    while((i=bit.read())!=-1)
    {
    	System.out.print((char)i);
    }
    bit.close();
  }
  void FileOperation2() throws Exception
  {
	  System.out.println("writing Data from file by using BufferedByteStream");
	  BufferedOutputStream bot =new BufferedOutputStream(new FileOutputStream("E:\\CoreJava\\file1.txt"));
      System.out.println("connection Created");
      String data=",because it is awesome!!!";
	   byte arr[]=data.getBytes();
	   bot.write(arr);
	   System.out.println("Data enterd");
	   bot.close();
  }
  //by using BufferedCharacterStream
  void FileOperation3() throws Exception
  {
	  System.out.println("Reading data from file by using BufferedCharacterStream");
	  BufferedReader br = new BufferedReader(new FileReader("E:\\CoreJava\\file1.txt"));
	  System.out.println("Connection Created");
	  int i ;
	  while((i=br.read())!=-1)
	  {
		  System.out.print((char)i);
	  }
	  System.out.println("data reterieved");
	  br.close();
  }
  void FileOperation4() throws Exception
  {
	  System.out.println("Writing data in file using BufferedCharacterStream");
	  BufferedWriter bw = new BufferedWriter(new FileWriter("E:\\CoreJava\\file1.txt",true));
      System.out.println("connection created");
      String msg = ", i am ajit";
      bw.write(msg);
      System.out.println("data entered complete");
      bw.close();
  } 
  public static void main(String[] args) throws Exception
  { 
	  BuferedStreamTest bst1 = new BuferedStreamTest();
	  //bst1.FileOperation1();
	  //bst1.FileOperation2();
	  //bst1.FileOperation3();
	  bst1.FileOperation4();
  }
}
