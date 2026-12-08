interface EmployeeVisitor {

    void visit(FullTimeEmployee employee);

    void visit(ContractEmployee employee);
}