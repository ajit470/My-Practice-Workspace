package CollectionPrograms.ArrayListTask1;
import java.util.*;
public class ClassA 
{
  String empName;
  int empSal;
  String empDept;
  
  public ClassA(String empName,int empSal,String empDept)
  {
	  this.empName = empName;
	  this.empSal = empSal;
	  this.empDept = empDept;
  }
  @Override
  public String toString()
  {
	  return empName+" "+empSal+" "+empDept;
  }
}
