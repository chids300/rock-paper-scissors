import java.util.Scanner;

public class ConsoleUser extends User {

    final private Scanner inputScanner = new Scanner(System.in);

    public ConsoleUser() {

    }

    @Override
    void setName() {
        System.out.println("enter your name");

        while(!inputScanner.hasNextLine()){
            System.out.println("enter a valid string");
            inputScanner.next();
            System.out.println("enter your name");
        }

        name = inputScanner.nextLine();
    }

    @Override
    int playTurn() {
        System.out.println("enter 1. Rock 2. Paper 3. Scissors");

        while(!inputScanner.hasNextInt()){
            System.out.println("enter a valid integer");
            inputScanner.nextLine();
            System.out.println("enter 1. Rock 2. Paper 3. Scissors");
        }

        int turn = inputScanner.nextInt();

        return turn - 1;

    };
}
