package view;

import controller.MenuOption;
import model.Department;
import model.Employee;
import model.EmployeeTree;
import model.ManagerType;

import java.util.List;
import java.util.Scanner;

/** All input and output. This class never changes the data. */
public class ConsoleView {

    private final Scanner scanner = new Scanner(System.in);

    // ---------- Input ----------

    public String askFileName() {
        System.out.print("Please enter the filename to read: ");
        return readLine();
    }

    public MenuOption showMainMenu() {
        System.out.println();
        System.out.println("Do You wish to SORT or SEARCH:");
        for (MenuOption option : MenuOption.values()) {
            System.out.println(option.getNumber() + ". " + option.getLabel());
        }
        System.out.print("Enter choice: ");
        String input = readLine();
        try {
            return MenuOption.fromNumber(Integer.parseInt(input.trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public String askSearchName() {
        System.out.print("Enter the name to search for: ");
        return readLine().trim();
    }

    public String askNewName() {
        System.out.print("Enter name: ");
        return readLine().trim();
    }

    public ManagerType askManagerType() {
        System.out.println("Choose Manager Type:");
        ManagerType[] types = ManagerType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i].getLabel());
        }
        System.out.print("Enter number: ");
        int index = parseIndex(readLine(), types.length);
        return index == -1 ? null : types[index];
    }

    public Department askDepartment() {
        System.out.println("Choose Department:");
        Department[] depts = Department.values();
        for (int i = 0; i < depts.length; i++) {
            System.out.println((i + 1) + ". " + depts[i].getLabel());
        }
        System.out.print("Enter number: ");
        int index = parseIndex(readLine(), depts.length);
        return index == -1 ? null : depts[index];
    }

    public boolean askYesNo(String question) {
        System.out.print(question + " (y/n): ");
        String answer = readLine().trim();
        return answer.equalsIgnoreCase("y") || answer.equalsIgnoreCase("yes");
    }

    private int parseIndex(String input, int max) {
        try {
            int number = Integer.parseInt(input.trim());
            if (number >= 1 && number <= max) {
                return number - 1;
            }
        } catch (NumberFormatException e) {
            // fall through
        }
        return -1;
    }

    private String readLine() {
        return scanner.hasNextLine() ? scanner.nextLine() : "";
    }

    public boolean hasMoreInput() {
        return scanner.hasNextLine();
    }

    // ---------- Output ----------

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showFirstNames(List<Employee> employees, int limit) {
        System.out.println("First " + limit + " names in alphabetical order:");
        for (int i = 0; i < employees.size(); i++) {
            System.out.println((i + 1) + ". " + employees.get(i).getName());
        }
    }

    public void showSearchResults(String name, List<Employee> matches) {
        if (matches.isEmpty()) {
            System.out.println("No employee found with the name \"" + name + "\".");
            return;
        }
        for (Employee e : matches) {
            System.out.println("Name:         " + e.getName());
            System.out.println("Manager Type: " + e.getManagerType());
            System.out.println("Department:   " + e.getDepartment());
        }
    }

    public void showNewRecords(List<Employee> newRecords) {
        System.out.println("Newly added records:");
        for (Employee e : newRecords) {
            System.out.println("- " + e);
        }
    }

    public void showTree(EmployeeTree tree) {
        System.out.println("Employee hierarchy (level-order traversal):");
        List<List<Employee>> levels = tree.levelOrder();
        for (int i = 0; i < levels.size(); i++) {
            System.out.println("Level " + (i + 1) + ":");
            for (Employee e : levels.get(i)) {
                System.out.println("   " + e);
            }
        }
        System.out.println("Tree height (levels): " + tree.getHeight());
        System.out.println("Total node count: " + tree.getCount());
    }
}
