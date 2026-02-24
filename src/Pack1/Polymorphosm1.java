package Pack1;
//Base class
class Animal 
{
 // Method in the base class
 void sound() 
 {
     System.out.println("The animal makes a sound");
 }
}

//Subclass of Animal
class Dog extends Animal 
{
 // Overriding the sound method of Animal class
 @Override
 void sound() 
 {
     System.out.println("The dog barks");
 }
}

//Another subclass of Animal
class Cat extends Animal {
 // Overriding the sound method of Animal class
 @Override
 void sound() 
 {
     System.out.println("The cat meows");
 }
}

public class Polymorphosm1 
{
  public static void main(String[] args) 
  {
     // Creating instances of Dog and Cat
     Animal myDog = new Dog(); // Creating a Dog object as an Animal
     Animal myCat = new Cat(); // Creating a Cat object as an Animal

     // Demonstrating polymorphism
     myDog.sound();  // Calls the Dog's overridden sound method
     myCat.sound();  // Calls the Cat's overridden sound method
 }
}

