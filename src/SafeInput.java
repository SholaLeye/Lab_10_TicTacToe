import java.util.Scanner;

public class SafeInput {

    public static int getRangedInt(Scanner console, String prompt, int low, int high) {
        int retVal = 0;
        boolean done = false;
        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (console.hasNextInt()) {
                retVal = console.nextInt();
                if (retVal >= low && retVal <= high) {
                    done = true;
                } else {
                    System.out.println("Error: Number must be between " + low + " and " + high);
                }
            } else {
                System.out.println("Error: Invalid integer input.");
                console.next(); // consume invalid input
            }
        } while (!done);
        return retVal;
    }

    public static boolean getYNConfirm(Scanner console, String prompt) {
        String input = "";
        boolean done = false;
        do {
            System.out.print(prompt + " [Y/N]: ");
            input = console.next().trim().toLowerCase();
            if (input.equals("y") || input.equals("n")) {
                done = true;
            } else {
                System.out.println("Error: Please enter Y or N.");
            }
        } while (!done);
        return input.equals("y");
    }
}
