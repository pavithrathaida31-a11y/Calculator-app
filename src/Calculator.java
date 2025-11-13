import java.lang.runtime.SwitchBootstraps;
import  java.util.Scanner;

public class Calculator {
    public static void   main(String[] argsS){
        Scanner scan= new Scanner(System.in);
        System.out.println("Select operation");
        System.out.println("1.add");
        System.out.println("2.sub");
        System.out.println("3.mul");
        System.out.println("4.div");
        int choice=scan.nextInt();
        System.out.println("Enter first number: ");
        Double num1=scan.nextDouble();
        System.out.println("Enter second number: ");
        Double num2=scan.nextDouble();
        Double result;
        switch (choice) {
            case 1:
                result = num1 + num2;
                System.out.println(num1 + "+" + num2 + "=" + result);
                break;
            case 2:
                result = num1 - num2;
                System.out.println(num1 + "-" + num2 + "=" + result);
                break;
            case 3:
                result = num1 * num2;
                System.out.println(num1 + "*" + num2 + "=" + result);
                break;
            case 4:
                if (num2 == 0) {
                    System.out.println("devison by zero");

                } else {
                    result = num1 / num2;
                    System.out.println(num1 + "/" + num2 + "=" + result);
                }
                break;
            default:
                System.out.println("Invalid choice");
                break;
        }
        scan.close();





        }


    }



