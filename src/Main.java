import java.util.Scanner;

public class Main {

   public static Scanner scanner = new Scanner(System.in);
   public static boolean appopen;

    public static void main(String[] args) {

        appopen = true;

        System.out.println("***********************");
        System.out.println("Welcome to the Converter App");
        System.out.println("***********************");
        System.out.println("");
        
        while (appopen)
        {
            int menuchoice = 0;

            System.out.println("******* MENU *******");
            System.out.println("1. Convert");
            System.out.println("2. Exit"); 
            System.out.println("*********************");

            System.out.print("Enter menu option: ");
            System.out.println("");

            menuchoice = scanner.nextInt();

            switch(menuchoice)
            {
                case 1:
                    System.out.println("");
                    System.out.println("CONVERT MENU");
                    System.out.println("*********************");
                    System.out.println("");
                    break;

                case 2:
                    appopen = false;
                    break;

                default:
                    System.out.println("Please enter valid input");
                    break;
            }
        }

        System.out.println("");
        System.out.println("***********************");
        System.out.println("Thank you for using our app.");
        System.out.println("***********************");
        // CHOOSE CURRENCY TO CONVERT FROM

        // CHOOSE CURRENTY TO CONVERT TO

        // GET CURRENT CONVERSION RATE

        // CONVERT

        // OUTPUT CONVERTED AMOUNT
        
    }
}
