// Name: Addy Maame Ama Boakyewaa
// Student ID: 22453702
// Question 3

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee employee : staff) {
            total = total + employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 10 / 100;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}