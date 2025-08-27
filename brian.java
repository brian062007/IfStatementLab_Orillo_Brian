/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package brianpogihahaha;
import java.util.Scanner;
/**
 *
 * @author Student
 */
public class brian {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your Age");
        int age=input.nextInt();  
        System.out.println("age");
        if (age<13){
        System.out.println("you are a child");
            }
    
       else if (age >=13 && age <=19){
       System.out.println("You are a Teenager.");
            
       }    
       else {//>=20
       System.out.println("you are a adult");
    }
        
        
       
        Scanner  scanner= new Scanner(System.in);
        System.out.print("Please enter today's temperature in Celsius: ");
        double temperature= input.nextDouble();
        System.out.println("temperature");
         if (temperature<0){
         System.out.print("Freezing Point");
         }
         else if (age <=0 && age <=25){
             System.out.print("Normal Weather");
         }
         else{//>25
             System.out.print("Hot Weather");
         }
       System.out.println("Please enter your test score");
       double score= input.nextDouble();
       System.out.println("score");
       if (score >=90){
        System.out.println("Excellent");   
       
       }
       else if (score >=75){
       System.out.println("good");
       }
       else{
           System.out.println("Needs Improvements");
       }
       System.out.println("Enter the radius of a circle");
       System.out.println("Area of a circle");
       double radius=input.nextDouble();
       System.out.println(radius);
       double x=Math.PI, y=radius;
  
       if (radius<=0){
       System.out.println("Invalid radius");
      }
       else {
       System.out.println(x*Math.pow(y, 2));
      }
       System.out.println("Circumference of a circle");
       double radius2=input.nextDouble();
       double z=radius2;
       System.out.println(radius2);
        if (radius2<=0){
       System.out.println("Invalid radius");
      }
       else{
       System.out.println(2*x*z);
      }
    
      System.out.println("Enter an integer");
      int integer=input.nextInt();
      System.out.println(integer);
     
     if (integer % 2==0){
       System.out.println("Integer is even");
     }
     else{
      System.out.println("Integer is odd");
   }
}
}


            

