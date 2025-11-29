import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        int total = 0;
        Scanner input = new Scanner(System.in);
        int number = 0;
        String operator = "";

       System.out.println("\nBelow are the operations to use when doing the calculation, enter 'exit' to abort");
       System.out.println("1.Addition (+)\n2.Subtraction (-)\n3.Multiplication (*)\n4.Division (/)\n=. to get the total");

       System.out.print("Enter a number: ");
       total = input.nextInt();

       while (true) {
            System.out.print("Enter an operation (1-4): ");
            operator = input.next();

            if (operator.equalsIgnoreCase("exit")){
                System.out.println("Total: " + total);
                break;
            }

            if (operator.equals("=")) {
                System.out.println("Total: " + total);
                break;
            }

            System.out.print("Enter a number: ");
            number = input.nextInt();
    

            switch (operator) {
            case "1":
                total += number;
                break;
            case "2":
                total -= number;
                break;
            case "3":
                total *= number;
                break;
            case "4":
                if (number == 0) {
                    System.out.println("Cannot divide by zero");
                    break;
                }
                total /= number;
                break;
            default:
                System.out.println("Invalid operation");
                break;
        }
       }
    }
}
