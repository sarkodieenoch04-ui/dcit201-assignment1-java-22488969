// Name: Enoch Sarkodie Ofori
// Student ID: 22488969
// Question 3: Polymorphism Testing

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Enoch", "EMP001", 5000),
            new HourlyEmployee("Ama", "EMP002", 20, 180),
            new CommissionEmployee("Kwame", "EMP003", 3000, 20000, 0.05),
            new Intern("Akosua", "EMP004")
        };

        System.out.println("===== STAFF PAYROLL SYSTEM =====");

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println("------------------------------");
        }

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.printf("10%% Bonus for Enoch: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("15%% Bonus for Enoch: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}