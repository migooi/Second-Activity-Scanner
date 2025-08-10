
package miguel.scanneractivity1;

import java.util.Scanner;

public class ScannerActivity1 {

    public static void main(String[] args) {
        
        System.out.println("PS: Put Space After You Type Your Name");
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter Your First Name: ");
        
        String firstName = input.nextLine();
        
        System.out.print("Enter Your Middle Name: ");
        
        String middleName = input.nextLine();
        
        System.out.print("Enter your Last Name: ");
        
        String lastName = input.nextLine();
        
        System.out.println("My name is " + firstName + middleName + lastName);
        
        input.close();
    }
}
