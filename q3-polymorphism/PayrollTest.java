// Name: Caleb paa kwasi Cobbina | Student ID: 22439446 | Question: Q3(Polymorphism)

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Dr. Mensah", "ST-01", 6500.0),
            new HourlyEmployee("Kojo Owusu", "ST-02", 25.0, 175.0),
            new CommissionEmployee("Efua Darko", "ST-03", 2000.0, 15000.0, 0.08),
            new Intern("Yaw Nyarko", "ST-04")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  -> " + Payroll.describe(e));
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (default 10%%) for %s: GHS %.2f%n",
                staff[2].getName(), Payroll.calculateBonus(staff[2]));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n",
                staff[2].getName(), Payroll.calculateBonus(staff[2], 15.0));
    }
}