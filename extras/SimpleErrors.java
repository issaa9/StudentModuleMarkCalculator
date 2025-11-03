import java.util.InputMismatchException;
import java.util.Scanner;   //had to import scanner for it to be used

  public class SimpleErrors {
	  
    public void main(String[] args) {
    	
      Scanner stdin = new Scanner(System.in);        //missing semi colon caused syntax error
      System.out.print("Enter two numbers: ");
      try {
        int input1 = stdin.nextInt();         //missing () after nextInt and changed double to int
        int input2 = stdin.nextInt();         //missing () after nextInt
        
        int num1 = input1;        //changed input1 from double to int in the declaration
        int num2 = input2;			//changed to input2 to match the correct variable name
        
        int oldn1;                //had to declare the variable before using it in the while loop
        int oldn2;				//had to declare the variable before using it in the while loop
		while (num1 % num2 != 0)
		  oldn1 = 0;       //had to initialise oldn1 so no errors occur later on when trying to do division
          oldn1 = num1;
          oldn2 = num2;
          num1 = oldn2;
          num2 = oldn1 % oldn2;
          
        num2 = Math.abs(num2);														//also num2 needs to be a variable call so is taken out of the "" in the print string
        System.out.println("The GCD of "+input1+" and "+input2+" is"+num2);  //moved this line before the catch so it is part of the try section which the local variables are defined for
      } catch (InputMismatchException exception) {				//added a variable called exception for the exception to work
        System.err.println("Error: input must be two numbers.");
        System.exit(1);
      }
      
     stdin.close();   //had to close stdin 
    }
  }