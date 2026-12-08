class ReportVisitor implements EmployeeVisitor {

    @Override
    public void visit(FullTimeEmployee employee) {

        System.out.println(
            "Full-Time Employee Report"
        );

        System.out.println(
            "Name: " + employee.getName()
        );

        System.out.println(
            "Monthly Salary: " +
            employee.getMonthlySalary()
        );
    }

    @Override
    public void visit(ContractEmployee employee) {

        System.out.println(
            "Contract Employee Report"
        );

        System.out.println(
            "Name: " + employee.getName()
        );

        System.out.println(
            "Hourly Rate: " + employee.getHourlyRate()
        );

        System.out.println(
            "Hours Worked: " + employee.getHoursWorked()
        );
    }
}