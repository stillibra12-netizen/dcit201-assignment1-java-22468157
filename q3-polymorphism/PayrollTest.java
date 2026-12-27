// Name: IBRAHIM LAWAL | Student ID: 22468157 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Osei", "STF-001", 4500.0),
            new HourlyEmployee("Yaw Mensah", "STF-002", 25.0, 170.0),
            new CommissionEmployee("Efua Appiah", "STF-003", 2000.0, 15000.0, 0.10),
            new Intern("Kojo Owusu", "STF-004")
        };

        System.out.println("--- Staff List ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.printf("Default Bonus (10%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom Bonus (15%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("\n--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
