/*
 * Name: [Owusu-Afari Lois Afaribea]
 * Student ID: 22457456
 * Question: 3 - Polymorphism
 */

public class Payroll {

    public static double totalPayroll(Employee[] employees) {
        double total = 0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 0.10);
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * percent;
    }

    public static String describe(Employee employee) {

        if (employee instanceof HourlyEmployee h) {
            return employee.getName() + " worked " +
                    h.getHoursWorked() + " hours.";
        }

        if (employee instanceof CommissionEmployee c) {
            return employee.getName() + " made sales of GHS " +
                    c.getSalesTotal();
        }

        return employee.getName() + " receives fixed pay of GHS " +
                employee.calculatePay();
    }
}