package clonemethod;

public class ClassB implements Cloneable
{
  int x= 111;
  int y= 222;
  
  ClassB createClone() throws CloneNotSupportedException
  {
	ClassB obj=(ClassB)super.clone();
	return obj;
  }
}
