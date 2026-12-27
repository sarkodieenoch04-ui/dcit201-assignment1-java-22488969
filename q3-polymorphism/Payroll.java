// Name: Enoch Sarkodie Ofori
// Student ID: 22488969
// Question 3: Polymorphism

public class Payroll {

    // Calculate the total pay for all employees
    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Default bonus of 10%
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // Calculate bonus using a given percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    // Describe each employee based on their type
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " +
                    h.getHoursWorked() + " hours.";
        }

        if (e instanceof CommissionEmployee c) {
            return e.getName() + " made sales worth GHS " +
                    String.format("%.2f", c.getSalesTotal()) + ".";
        }

        if (e instanceof Intern) {
            return e.getName() +
                    " receives a fixed stipend of GHS 1200.00.";
        }

        return e.getName() + " receives a fixed monthly salary.";
    }
}