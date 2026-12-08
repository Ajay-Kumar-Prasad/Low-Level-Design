class SalaryVisitor implements EmployeeVisitor {

    @Override
    public void visit(FullTimeEmployee employee) {

        System.out.println(
            employee.getName() +
            " Salary: " +
            employee.getMonthlySalary()
        );
    }

    @Override
    public void visit(ContractEmployee employee) {

        double salary =
                employee.getHourlyRate() *
                employee.getHoursWorked();

        System.out.println(
            employee.getName() +
            " Salary: " + salary
        );
    }
}