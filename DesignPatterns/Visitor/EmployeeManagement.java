import java.util.ArrayList;
import java.util.List;

class EmployeeManagement {

    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void applyVisitor(EmployeeVisitor visitor) {

        for (Employee employee : employees) {
            employee.accept(visitor);
        }
    }
}