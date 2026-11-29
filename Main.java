import controller.AppController;
import model.EmployeeRepository;
import view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        EmployeeRepository repository = new EmployeeRepository();
        ConsoleView view = new ConsoleView();
        new AppController(repository, view).run();
    }
}
