/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject6;

/**
 *
 * @author Student
 */
import java.util.Scanner;
public class Mavenproject6 {
    
    
    public static void main(String[] args ){
        Scanner input = new Scanner(System.in);
        
        String name;
        String surname;
        String username;
        String password;
        int cellphoneNumber;
        
       
      System.out.print("\n----Register----");
         
        
       System.out.print("Enter your name : ");
       name = input.nextLine();
        
       System.out.print("Enter your surname : ");
       surname = input.nextLine();
        
        System.out.print("Enter your username : ");
        username = input.nextLine();
        
        if (username.contains("_") &&
        username.length() <=5 ) {
        System.out.println("Username successfully captured");
        } else {
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
        }
        
        //Ask for password
        System.out.print("Enter your password : ");
        password = input.nextLine();
       
        //Boolean checks
         boolean hasLength = password.length() <= 8;
         boolean hasUppercase = password.matches(".*[A-Z].*");
         boolean hasNum = password.matches(".*[0-9].*");
         boolean hasSpecial = password.matches(".*[^A-Za-z0-9].*");
        
        if (password.length() <=8 && hasUppercase && hasNum && hasSpecial) {
            System.out.println("Password successfully captured");
        } else {
            System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
        }
       
        //Boolean Cellphone number
        System.out.print("Enter your cellphone number : ");
        String CellphoneNumber = input.nextLine();
        
        boolean validcellphoneNumber = false;
        
        //Check if the number starts with +27 and has correct length of (12 characters)
        
        if (CellphoneNumber.matches("\\+27\\d{9}") && CellphoneNumber.length() <= 12){
                validcellphoneNumber = true;
            System.out.println("Cell phone number successfully added");    
         } else { 
             System.out.println("Cell phone number incorrectly formatted or does not contain international code");
         }
         

          //----Login----
        System.out.print("\n----Login----");
        
        System.out.print("Enter username : ");
        String Username = input.nextLine();
        
        System.out.print("Enter password : ");
        String Password = input.nextLine();
        
        boolean loginSuccess = false;
        
        if(username.equals(Username) && password.equals(Password)) {
            loginSuccess = true;
        }
        
        if (loginSuccess) {
            System.out.println("Welcome Tshego Matsemane it is great to see you again.");
        } else {
            System.out.println("Username or password incorrect, please try again.");
        }
        
      
        input.close();
    }
    
   }




     