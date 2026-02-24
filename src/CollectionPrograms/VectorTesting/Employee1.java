package CollectionPrograms.VectorTesting;

public class Employee1 
{
   private String empName;
   private int empSal;
   private String empDept;
   
   public Employee1(String empName,int empSal,String empDept)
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
   
   public String getEmpName()
   {
	   return empName;
   }
   
}
