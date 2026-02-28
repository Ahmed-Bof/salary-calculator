import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

/**
 * Salary Calculator (Hourly-Based)
 *
 * Input : Hourly Rate + Hours Worked per Month Basic Salary = Hourly Rate ×
 * Hours Worked Gross Salary = Basic Salary + Allowances Net Salary = Gross
 * Salary - Deductions
 *
 * Allowances (% of Basic Salary): - Housing : 20% - Transport : 10% - Meal : 5%
 *
 * Deductions (% of Gross Salary): - Income Tax : 15% - Social Security : 11% -
 * Health Insurance: 3%
 */
public class Salary {

    static final double HOUSING_RATE = 0.20;
    static final double TRANSPORT_RATE = 0.10;
    static final double MEAL_RATE = 0.05;

    static final double TAX_RATE = 0.15;
    static final double SOCIAL_SEC_RATE = 0.11;
    static final double HEALTH_RATE = 0.03;

    static final int HOURS_PER_DAY = 8;
    static final int DAYS_PER_MONTH = 22;

    static double calculateBasicSalary(double hourlyRate, int hoursWorked) {
        return hourlyRate * hoursWorked;
    }

    static double calculateAllowances(double basicSalary) {
        return basicSalary * (HOUSING_RATE + TRANSPORT_RATE + MEAL_RATE);
    }

    static double calculateDeductions(double grossSalary) {
        return grossSalary * (TAX_RATE + SOCIAL_SEC_RATE + HEALTH_RATE);
    }

    static double calculateNetSalary(double grossSalary, double totalDeductions) {
        return grossSalary - totalDeductions;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Map<Integer, String>  idToName        = new HashMap<>();

        Map<Integer, Double>  idToHourlyRate  = new HashMap<>();

        Map<Integer, Integer> idToHoursWorked = new HashMap<>();

        System.out.print("How many employees do you want to enter? ");
        int size = scanner.nextInt();
        scanner.nextLine();

        if (size <= 0) {
            System.out.println("Error: Number of employees must be greater than 0.");
            scanner.close();
            return;
        }

        System.out.println("\n============================================");
        System.out.println("         ENTER EMPLOYEE DATA");
        System.out.println("============================================");

        for (int i = 1; i <= size; i++) {
            System.out.println("\n  [ Employee " + i + " ]");

            System.out.print("  Enter Employee ID   : ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("  Enter Employee Name : ");
            String name = scanner.nextLine();

            System.out.print("  Enter Hourly Rate   : ");
            double hourlyRate = scanner.nextDouble();

            System.out.print("  Enter Hours Worked  : ");
            int hoursWorked = scanner.nextInt();
            scanner.nextLine();

            if (hourlyRate < 0 || hoursWorked < 0) {
                System.out.println("  Error: Hourly rate and hours worked cannot be negative. Please enter valid data.");
                i--;
                continue;
            }

            if (idToName.containsKey(id)) {
                System.out.println("  Error: Employee ID " + id + " already exists. Please enter a valid ID.");
                i--;
                continue;
            }

            idToName.put(id, name);
            idToHourlyRate.put(id, hourlyRate);
            idToHoursWorked.put(id, hoursWorked);
        }

        System.out.println("\n============================================");
        System.out.println("          AVAILABLE EMPLOYEES");
        System.out.println("============================================");
        System.out.printf("  %-10s %-20s %-15s %-10s%n", "ID", "Name", "Hourly Rate", "Hours Worked");
        System.out.println("  ----------------------------------------------------------");
        for (Map.Entry<Integer, String> entry : idToName.entrySet()) {
            int    eId    = entry.getKey();
            String eName  = entry.getValue();
            double eRate  = idToHourlyRate.get(eId);
            int    eHours = idToHoursWorked.get(eId);
            System.out.printf("  %-10d %-20s %-15.2f %-10d%n", eId, eName, eRate, eHours);
        }
        System.out.println("============================================");

        System.out.print("\nEnter Employee ID to calculate salary: ");
        int selectedId = scanner.nextInt();
        scanner.nextLine();

        boolean idExists = idToName.containsKey(selectedId);
        do {
            if (!idExists) {
                System.out.print("Invalid ID. Please enter a valid Employee ID: ");
                selectedId = scanner.nextInt();
                scanner.nextLine();
                idExists = idToName.containsKey(selectedId);
            }
        } while (!idExists);

      

        String selectedName = idToName.get(selectedId);
        double hourlyRate   = idToHourlyRate.get(selectedId);
        int    hoursWorked  = idToHoursWorked.get(selectedId);

        if (hoursWorked > 176 && hoursWorked <= 200) {
            hourlyRate = hourlyRate + (hourlyRate * 0.25);
        } else if (hoursWorked > 200) {
            hourlyRate = hourlyRate + (hourlyRate * 0.50);
        }

        double basicSalary    = calculateBasicSalary(hourlyRate, hoursWorked);

        double housingAllow   = basicSalary * HOUSING_RATE;
        double transportAllow = basicSalary * TRANSPORT_RATE;
        double mealAllow      = basicSalary * MEAL_RATE;
        double totalAllow     = calculateAllowances(basicSalary);

        double grossSalary    = basicSalary + totalAllow;

        double incomeTax      = grossSalary * TAX_RATE;
        double socialSec      = grossSalary * SOCIAL_SEC_RATE;
        double healthIns      = grossSalary * HEALTH_RATE;
        double totalDeduct    = calculateDeductions(grossSalary);

        double netSalary      = calculateNetSalary(grossSalary, totalDeduct);

        System.out.println("\n============================================");
        System.out.printf("  Salary Report for : %-22s%n", selectedName);
        System.out.printf("  Employee ID       : %-22d%n", selectedId);
        System.out.println("============================================");

        System.out.println("\n  -- INPUT SUMMARY --");
        System.out.printf("  Hourly Rate (after OT adj): %8.2f EGP%n", hourlyRate);
        System.out.printf("  Hours Worked              : %8d hrs%n",    hoursWorked);

        System.out.println("\n  -- BASIC SALARY --");
        System.out.printf("  Hourly Rate x Hours       : %8.2f EGP%n", basicSalary);

        System.out.println("\n  -- ALLOWANCES --");
        System.out.printf("  Housing      (20%%)        : %8.2f EGP%n", housingAllow);
        System.out.printf("  Transport    (10%%)        : %8.2f EGP%n", transportAllow);
        System.out.printf("  Meal          (5%%)        : %8.2f EGP%n", mealAllow);
        System.out.printf("  Total Allowances          : %8.2f EGP%n", totalAllow);

        System.out.println("\n  -- GROSS SALARY --");
        System.out.printf("  Basic + Allowances        : %8.2f EGP%n", grossSalary);

        System.out.println("\n  -- DEDUCTIONS --");
        System.out.printf("  Income Tax   (15%%)        : %8.2f EGP%n", incomeTax);
        System.out.printf("  Social Sec.  (11%%)        : %8.2f EGP%n", socialSec);
        System.out.printf("  Health Ins.   (3%%)        : %8.2f EGP%n", healthIns);
        System.out.printf("  Total Deductions          : %8.2f EGP%n", totalDeduct);

        System.out.println("\n--------------------------------------------");
        System.out.printf("  NET SALARY (Take-Home)    : %8.2f EGP%n", netSalary);
        System.out.println("============================================");

        scanner.close();
    }
}