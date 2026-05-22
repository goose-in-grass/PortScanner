package portscanner;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        CommandHandler handler = new CommandHandler();
        Scanner input = new Scanner(System.in);

        System.out.println("Port Scanner. Введите 'help' для справки.");

        while (true) {
            System.out.print("> ");
            if (!input.hasNextLine()) break;
            String line = input.nextLine().trim();
            if (!handler.handle(line)) break;
        }

        System.out.println("Выход.");
    }
}
