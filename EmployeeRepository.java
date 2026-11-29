package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Holds the employee list in memory. Always kept sorted by name so that
 * binary search can be used at any time.
 */
public class EmployeeRepository {

    public static final Comparator<Employee> BY_NAME =
            (a, b) -> String.CASE_INSENSITIVE_ORDER.compare(a.getName(), b.getName());

    public static final Comparator<Employee> BY_RANK_THEN_NAME =
            Comparator.comparingInt((Employee e) -> e.getManagerType().getRank()).thenComparing(BY_NAME);

    private List<Employee> employees = new ArrayList<>();
    private final List<String> loadWarnings = new ArrayList<>();

    /**
     * Reads a comma-separated file with a header row, for example:
     * First name,Last name,Gender,Email,Salary,Department,Position,Job title,Company
     * Columns are found by header name. Name = first name + last name,
     * Manager Type = "Job title" column, Department = "Department" column.
     * Returns the number of records loaded.
     */
    public int loadFromFile(String fileName) throws IOException {
        List<Employee> loaded = new ArrayList<>();
        loadWarnings.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String headerLine = reader.readLine();
            if (headerLine == null) {
                return 0;
            }
            String[] header = headerLine.split(",", -1);
            int firstCol = columnIndex(header, "First name");
            int lastCol = columnIndex(header, "Last name");
            int deptCol = columnIndex(header, "Department");
            int typeCol = columnIndex(header, "Job title");
            if (firstCol < 0 || lastCol < 0 || deptCol < 0 || typeCol < 0) {
                throw new IOException("Header must contain: First name, Last name, Department, Job title");
            }
            int needed = Math.max(Math.max(firstCol, lastCol), Math.max(deptCol, typeCol)) + 1;

            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length < needed) {
                    loadWarnings.add("Line " + lineNumber + " skipped (not enough values).");
                    continue;
                }
                ManagerType type = ManagerType.fromLabel(parts[typeCol]);
                Department dept = Department.fromLabel(parts[deptCol]);
                if (type == null || dept == null) {
                    loadWarnings.add("Line " + lineNumber + " skipped (unknown job title or department).");
                    continue;
                }
                String name = parts[firstCol].trim() + " " + parts[lastCol].trim();
                loaded.add(new Employee(name, type, dept));
            }
        }
        employees = loaded;
        return employees.size();
    }

    private int columnIndex(String[] header, String columnName) {
        for (int i = 0; i < header.length; i++) {
            if (header[i].trim().equalsIgnoreCase(columnName)) {
                return i;
            }
        }
        return -1;
    }

    public List<String> getLoadWarnings() {
        return loadWarnings;
    }

    /** Names in the file are in random order, so sort once after loading. */
    public void sortByName() {
        employees = SortingAlgorithms.mergeSort(employees, BY_NAME);
    }

    /** Adds an employee and keeps the list sorted. */
    public void add(Employee employee) {
        employees.add(employee);
        sortByName();
    }

    public List<Employee> getAll() {
        return new ArrayList<>(employees);
    }

    public List<Employee> getFirst(int n) {
        return new ArrayList<>(employees.subList(0, Math.min(n, employees.size())));
    }

    public List<Employee> search(String name) {
        return SearchAlgorithms.findByName(employees, name);
    }

    public int size() {
        return employees.size();
    }

    /** Builds the hierarchy: most senior first, so the Senior Manager becomes the root. */
    public EmployeeTree buildTree() {
        List<Employee> byRank = SortingAlgorithms.mergeSort(employees, BY_RANK_THEN_NAME);
        EmployeeTree tree = new EmployeeTree();
        for (Employee e : byRank) {
            tree.insert(e);
        }
        return tree;
    }
}
