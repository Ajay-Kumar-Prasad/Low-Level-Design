public class Main {

    public static void main(String[] args) {

        EmployeeManagement management =
                new EmployeeManagement();

        Employee emp1 =
                new FullTimeEmployee("Ajay", 60000);

        Employee emp2 =
                new ContractEmployee("Rahul", 500, 120);

        management.addEmployee(emp1);
        management.addEmployee(emp2);

        // Operation 1: Salary calculation
        System.out.println("=== Salary Reports ===");

        EmployeeVisitor salaryVisitor =
                new SalaryVisitor();

        management.applyVisitor(salaryVisitor);

        // Operation 2: Employee reports
        System.out.println("\n=== Employee Details ===");

        EmployeeVisitor reportVisitor =
                new ReportVisitor();

        management.applyVisitor(reportVisitor);
    }
}