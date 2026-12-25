// Name: Addy Maame Ama Boakyewaa
// Student ID: 22453702
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Ama Mensah", "E001", 4500);
        staff[1] = new HourlyEmployee("Kofi Boateng", "E002", 20, 170);
        staff[2] = new CommissionEmployee("Efua Owusu", "E003", 2000, 10000, 0.05);
        staff[3] = new Intern("Yaw Asante", "E004");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Default bonus: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("15% bonus: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}

