package controller;

import model.Department;
import model.Employee;
import model.EmployeeRepository;
import model.EmployeeTree;
import model.ManagerType;
import view.ConsoleView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Connects the view and the model. Decides what happens for each menu option. */
public class AppController {

    private static final int MIN_TREE_RECORDS = 20;
    private static final int SORT_DISPLAY_LIMIT = 20;

    private final EmployeeRepository repository;
    private final ConsoleView view;

    public AppController(EmployeeRepository repository, ConsoleView view) {
        this.repository = repository;
        this.view = view;
    }

    public void run() {
        if (!loadFile()) {
            return;
        }
        boolean running = true;
        while (running && view.hasMoreInput()) {
            MenuOption option = view.showMainMenu();
            if (option == null) {
                view.showMessage("Invalid choice. Please enter a number from 1 to 5.");
                continue;
            }
            switch (option) {
                case SORT:
                    handleSort();
                    break;
                case SEARCH:
                    handleSearch();
                    break;
                case ADD_RECORDS:
                    handleAdd();
                    break;
                case CREATE_BINARY_TREE:
                    handleTree();
                    break;
                case EXIT:
                    view.showMessage("Goodbye.");
                    running = false;
                    break;
            }
        }
    }

    private boolean loadFile() {
        while (view.hasMoreInput()) {
            String fileName = view.askFileName();
            try {
                int count = repository.loadFromFile(fileName);
                if (count == 0) {
                    view.showMessage("The file has no valid records. Try another file.");
                    continue;
                }
                repository.sortByName();
                view.showMessage("File read successfully (" + count + " records).");
                for (String warning : repository.getLoadWarnings()) {
                    view.showMessage("Warning: " + warning);
                }
                return true;
            } catch (IOException e) {
                view.showMessage("Could not read file: " + e.getMessage());
            }
        }
        return false;
    }

    private void handleSort() {
        view.showMessage("SORT selected");
        view.showFirstNames(repository.getFirst(SORT_DISPLAY_LIMIT), SORT_DISPLAY_LIMIT);
    }

    private void handleSearch() {
        view.showMessage("SEARCH selected");
        String name = view.askSearchName();
        if (name.isEmpty()) {
            view.showMessage("Name cannot be empty.");
            return;
        }
        view.showSearchResults(name, repository.search(name));
    }

    private void handleAdd() {
        view.showMessage("ADD RECORDS selected");
        List<Employee> added = new ArrayList<>();
        boolean another = true;
        while (another) {
            String name = view.askNewName();
            if (!isValidName(name)) {
                view.showMessage("Invalid name. Use letters, spaces, hyphens or apostrophes only.");
            } else {
                ManagerType type = view.askManagerType();
                if (type == null) {
                    view.showMessage("That Manager Type does not exist. Record not added.");
                } else {
                    Department dept = view.askDepartment();
                    if (dept == null) {
                        view.showMessage("That Department does not exist. Record not added.");
                    } else {
                        Employee employee = new Employee(name, type, dept);
                        repository.add(employee);
                        added.add(employee);
                        view.showMessage("Record added.");
                    }
                }
            }
            another = view.askYesNo("Add another record?");
        }
        if (!added.isEmpty()) {
            view.showNewRecords(added);
        }
    }

    private void handleTree() {
        view.showMessage("Create a binary tree selected");
        if (repository.size() < MIN_TREE_RECORDS) {
            view.showMessage("At least " + MIN_TREE_RECORDS + " records are needed. Currently: "
                    + repository.size() + ". Add more records first.");
            return;
        }
        EmployeeTree tree = repository.buildTree();
        view.showTree(tree);
    }

    private boolean isValidName(String name) {
        return !name.isEmpty() && name.matches("[\\p{L}][\\p{L} '\\-]*");
    }
}
