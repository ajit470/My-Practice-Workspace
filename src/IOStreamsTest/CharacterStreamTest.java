package IOStreamsTest;
import java.io.*;
import java.io.FileWriter;
public class CharacterStreamTest 
{
  void FileOperation1() throws Exception 
  {
	  System.out.println("Reading a data from fie");
	  FileReader fr = new FileReader("E:\\CoreJava\\file1.txt");
	  System.out.println("Connection Created");
	  int i;
	  while((i=fr.read())!=-1)
	  {
		  System.out.print((char)i);
	  }
	  fr.close();
  }
  void FileOperation2() throws Exception
  {
	  System.out.println("Writing a data in file");
	  FileWriter fw = new FileWriter("E:\\CoreJava\\file3.txt",true);
	  System.out.println("Connection Created");
	  String msg = " , & platform independent";
	  fw.write(msg);
	  System.out.println("data entered");
	  fw.close();
  }
  void FileOperation3() throws Exception
  {
	  System.out.println("coppying data");
	  FileReader fr = new FileReader("E:\\CoreJava\\file1.txt");
	  FileWriter fw = new FileWriter("E:\\CoreJava\\file3.txt",true);
	  System.out.println("Connection Created");
	  int i;
	  while((i=fr.read())!=-1)
	  {
		  fw.write(i);
	  }
	  System.out.println("Data Copied");
	  fw.close();
	  fr.close();
  }
  public static void main(String[] args) throws Exception
  {
	  CharacterStreamTest cst = new CharacterStreamTest();
	  //cst.FileOperation1();
	  //cst.FileOperation2();
	  cst.FileOperation3();
  } 
}
