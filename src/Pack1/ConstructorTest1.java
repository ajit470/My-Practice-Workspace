package Pack1;

public class ConstructorTest1 
{
  String empName;
  int empSal;
  String empDept;
  
  static String empCompany = "TCS";
  
  ConstructorTest1(String name, int sal, String dept)
  {
	  empName = name;
	  empSal = sal;
	  empDept = dept;
  }
  public static void main(String[] args) 
  {
	  ConstructorTest1 emp1 = new ConstructorTest1("john",10000,"java");
	  ConstructorTest1 emp2 = new ConstructorTest1("winston",40000,"AWS");
	  ConstructorTest1 emp3 = new ConstructorTest1("Athena",60000,"Spring");
	  
	  System.out.println("emp1 details : "+emp1.empName+" "+emp1.empSal+" "+emp1.empDept+" "+emp1.empCompany);
	  System.out.println("emp2 details : "+emp2.empName+" "+emp2.empSal+" "+emp2.empDept+" "+emp2.empCompany);
	  System.out.println("emp3 details : "+emp3.empName+" "+emp3.empSal+" "+emp3.empDept+" "+emp3.empCompany+"\n");

	  emp1.empSal = 95000;
	  emp1.empCompany = "HCL";
	  
	  System.out.println("emp1 details : "+emp1.empName+" "+emp1.empSal+" "+emp1.empDept+" "+emp1.empCompany);
	  System.out.println("emp2 details : "+emp2.empName+" "+emp2.empSal+" "+emp2.empDept+" "+emp2.empCompany);
	  System.out.println("emp3 details : "+emp3.empName+" "+emp3.empSal+" "+emp3.empDept+" "+emp3.empCompany);

  }
}
