class ContractEmployee implements Employee {

    private String name;
    private double hourlyRate;
    private int hoursWorked;

    public ContractEmployee(
            String name,
            double hourlyRate,
            int hoursWorked) {

        this.name = name;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public String getName() {
        return name;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public void accept(EmployeeVisitor visitor) {
        visitor.visit(this);
    }
}