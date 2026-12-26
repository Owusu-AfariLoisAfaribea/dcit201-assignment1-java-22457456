/*
 * Name: [Owusu-Afari Lois Afaribea]
 * Student ID: 22457456
 * Question: 3 - Polymorphism
 */

public class PayrollTest {
    public static void main(String[] args) {

        Employee[] employees = {
                new Employee("Ama", "E001", 4000),
                new HourlyEmployee("Kojo", "E002", 20, 180),
                new CommissionEmployee("Akosua", "E003", 2000, 10000, 0.05),
                new Intern("Kofi", "E004")
        };

        System.out.println("EMPLOYEE DETAILS");

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n",
                Payroll.totalPayroll(employees));

        System.out.printf("Default bonus: GHS %.2f%n",
                Payroll.calculateBonus(employees[0]));

        System.out.printf("Custom bonus: GHS %.2f%n",
                Payroll.calculateBonus(employees[0], 0.15));

        System.out.println("\nEMPLOYEE DESCRIPTIONS");

        for (Employee employee : employees) {
            System.out.println(Payroll.describe(employee));
        }
    }
}