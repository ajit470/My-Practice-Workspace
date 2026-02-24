package Pack1;

public class ConstructorTest2 
{
     String Pname;
     int Price;
     
     static String StoreName = "AS_shoppy"; //static string
     
     ConstructorTest2(String name, int rs)
     {
    	 Pname = name;
         Price = rs;
    	 
     }
     public static void main(String[] args) 
     {
    	 ConstructorTest2 product1 = new ConstructorTest2("Soya Oil", 145);	
         ConstructorTest2 product2 = new ConstructorTest2("Sugar",42);
         ConstructorTest2 product3 = new ConstructorTest2("Mother India",60);
       
         System.out.println("Product1 Details : "+product1.Pname+" "+product1.Price+" "+product1.StoreName);
         System.out.println("Product2 Details : "+product2.Pname+" "+product2.Price+" "+product2.StoreName);
         System.out.println("Product3 Details : "+product3.Pname+" "+product3.Price+" "+product3.StoreName+"\n");
         
         product1.Price=56;
         product2.Pname = "Salt";
         product2.Price = 14;
         product1.StoreName="AP_Shoppy"; // this StoreName is update for all objects not only product1 because its static
         
         System.out.println("Product1 Details : "+product1.Pname+" "+product1.Price+" "+product1.StoreName);
         System.out.println("Product2 Details : "+product2.Pname+" "+product2.Price+" "+product2.StoreName);
         System.out.println("Product3 Details : "+product3.Pname+" "+product3.Price+" "+product3.StoreName);
         
    }
}
