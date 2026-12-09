package interpreter.view;

import interpreter.controller.Controller;
import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.stmt.IStmt;
import interpreter.repository.Repository;

import java.util.Scanner;

public class View {

    public void run() {

        Scanner scanner = new Scanner(System.in);
        Examples examples = new Examples();
        int selected = 0;

        while (true) {

            System.out.println();
            System.out.println("1. Select program");
            System.out.println("2. Run selected program");
            System.out.println("0. Exit");
            System.out.print("Option: ");

            if (!scanner.hasNextLine()) {
                return;
            }

            String option = scanner.nextLine();

            if (option.equals("1")) {

                System.out.println("1. Example 1");
                System.out.println("2. Example 2");
                System.out.println("3. Example 3");
                // A3: File reading example
                System.out.println("4. Example 4");
                System.out.print("Select: ");

                if (!scanner.hasNextLine()) {
                    return;
                }

                String choice = scanner.nextLine();

                if (choice.equals("1")) {
                    selected = 1;
                } else if (choice.equals("2")) {
                    selected = 2;
                } else if (choice.equals("3")) {
                    selected = 3;
                } else if (choice.equals("4")) {
                    // A3: Selects Example 4
                    selected = 4;
                } else {
                    System.out.println("Invalid program");
                    continue;
                }

                System.out.println("Program " + selected + " selected");

            } else if (option.equals("2")) {

                IStmt program;

                if (selected == 1) {
                    program = examples.ex1;
                } else if (selected == 2) {
                    program = examples.ex2;
                } else if (selected == 3) {
                    program = examples.ex3;
                } else if (selected == 4) {
                    // A3: Uses the file reading example
                    program = examples.ex4;
                } else {
                    System.out.println("Select a program first");
                    continue;
                }

                // A3: Creates the program state using the factory method
                PrgState state = PrgState.of(program);

                // A3: Creates a separate log file for each example
                Controller controller = new Controller(
                        new Repository(state, "log" + selected + ".txt"), true
                );

                try {
                    controller.allStep();

                    // A5: Handles interpreter and thread interruption exceptions
                } catch (MyException | InterruptedException e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } else if (option.equals("0")) {
                System.out.println("Goodbye!");
                return;

            } else {
                System.out.println("Invalid option");
            }
        }
    }
}