package IOStreamsTest;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ByteArrayOutputStream;
public class ByteStreamstest1 
{  
   void FileOperation1() throws Exception    //Reading the data from file
  {
	   System.out.println("Reading the data from a file");
	   FileInputStream fis = new FileInputStream("E:\\CoreJava\\file1.txt");
	   System.out.println("Connection Created");
	   int i;
	   while((i=fis.read())!=-1)
	   {
		   System.out.print((char)i);
	   }
	   System.out.println("\nData reterived");
	   fis.close();
   }
   void FileOperation2() throws Exception  //Writing the data into a file
   {
	   System.out.println("Writing the data into a file");
	   FileOutputStream fos = new FileOutputStream("E:\\CoreJava\\file3.txt",true);
       System.out.println("Connection Created");
	   String data=",because it is awesome!!!";
	   byte arr[]=data.getBytes();
	   fos.write(arr);
	   System.out.println("Data enterd");
	   fos.close();  
   }
   void FileOperation3() throws Exception    //Copying the data
   {
	   System.out.println("Copying the data");
	   FileInputStream fis1 = new FileInputStream("E:\\CoreJava\\img1.jpg");
	   FileOutputStream fos1 = new FileOutputStream("E:\\CoreJava\\img2.jpg");
	   System.out.println("Connection Created");
	   int i;
	   while((i=fis1.read())!=-1)
	   {
		   fos1.write(i);
	   }
	   System.out.println("data copied");
	   fis1.close();
	   fos1.close();
   }
  public static void main(String[] args) throws Exception
  {
	  ByteStreamstest1 bst1 = new ByteStreamstest1();
	bst1.FileOperation1();
	  //bst1.FileOperation2(); 
	 // bst1.FileOperation3();
  }
}
