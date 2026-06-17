//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        PayrollSystem payrollSystem = new PayrollSystem();
        FullTimeEmployee emp1 = new FullTimeEmployee("Pavan", 7, 50000.0);
        PartTimeEmployee emp2 = new PartTimeEmployee("Jagdish", 8,20, 100);

        payrollSystem.addEmployee(emp1);
        payrollSystem.addEmployee(emp2);
        System.out.println("Initial Employee Details: ");
        payrollSystem.displayEmployeeInfo();

        System.out.println("Removing Employees: ");
        payrollSystem.removeEmployee(7);
        System.out.println("Remaining Employee Details: ");
        payrollSystem.displayEmployeeInfo();

    }
}