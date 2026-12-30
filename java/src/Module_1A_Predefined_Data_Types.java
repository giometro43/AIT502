/*
 * Module 1A — Predefined Data Types:
 * Textbook: Chapter 1, Section 1.2 — Built-in Types.
 * Knowledge Check #1
 * Write a Java program that calculates the annual salary of an IT employee.
 *
 * Given information:
 * - Employee name: Giovanni
 * - Hourly pay: $35.50
 * - Hours worked per week: 40
 * - Weeks worked per year: 52
 * - Full-time employee: True
 *
 * Requirements:
 * 1. Declare variables using appropriate data types for each piece of information.
 * 2. Calculate the weekly salary.
 * 3. Calculate the annual salary.
 * 4. Display the employee's name, weekly salary, annual salary, and full-time status in the console.
 *
 * Restrictions:
 * - Do not hardcode the calculated salaries.
 * - Do not use loops, conditionals, or arrays.
 * - Complete the program independently in Eclipse.
 */
public class Module_1A_Predefined_Data_Types {
    public static void main(String[] args) {
        /*1. Declare variables using
         * appropriate data types for each piece of information.
         */
        String employee_name = "Giovanni Castillo";
        double hourly_pay = 35.50;
        int hours_per_wk = 40;
        int weeks_per_yr = 52;
        boolean full_time_status = true;
        //2. Calculate the weekly salary.
        System.out.print("Weekly Salary = " + (hours_per_wk * hourly_pay));
        //3. Calculate the annual salary.
        System.out.print("\nAnnual Salary = " + (hours_per_wk * hourly_pay) * weeks_per_yr);
        //4. Display the employee's name,
        //weekly salary, annual salary, and full-time status in the console.
        double weekly_salary = hours_per_wk * hourly_pay;
        double annual_salary = (hours_per_wk * hourly_pay) * weeks_per_yr;
        System.out.print("\nEmployee Name : " + employee_name + "\nWeekly Salary : "
            + weekly_salary + "\nAnnual Salary : " + annual_salary +
            "\nFull Time Status : " + full_time_status);

        /*
         * Knowledge Check #2
         * Textbook: Chapter 1, Section 1.2 — Built-in Types
         * Difficulty: Intermediate
         * Problem: Municipal IT Storage Assessment
         * Write a Java program that calculates the storage utilization of a municipal backup server.
         *
         * Given information
         * Server name: COVBACKUP01
         * Total storage capacity: 8192 GB
         * Used storage: 5734 GB
         * Daily storage growth: 12.5 GB
         * Days to project: 30
         * Encryption enabled: True
         * Server classification: B
         *
         * Requirements
         * 1. Declare variables using appropriate data types for each attribute.
         * 2. Calculate the current available storage.
         * 3. Calculate the current storage utilization percentage.
         * 4. Calculate the projected used storage after 30 days.
         * 5. Calculate the projected available storage after 30 days.
         * 6. Calculate the projected storage utilization percentage.
         * 7. Display all original attributes and calculated results in the console.
         *
         * Restrictions
         * - Do not hardcode calculated results.
         * - Do not use conditionals, loops, or arrays.
         * - Avoid redundant calculations.
         * - Follow standard Java variable naming conventions.
         * - Preserve decimal precision in your calculations.
         */
        /*
         * Write a Java program that calculates the storage utilization of a municipal backup server.
         * Given information
         * Server name: COVBACKUP01
         * Total storage capacity: 8192 GB
         * Used storage: 5734 GB
         * Daily storage growth: 12.5 GB
         * Days to project: 30
         * Encryption enabled: True
         * Server classification: B
         */
        //1. Declare variables using appropriate data types for each attribute.
        String serverName = "COVBACKUP01";
        double totalStorage = 8192;
        double usedStorage = 5734;
        double dailyStorageGrowth = 12.5;
        int daysToProject = 30;
        boolean encryptionEnabled = true;
        char serverClassification = 'B';
        //REVISIONS: Create calculation Variables
        double availableStorage = totalStorage - usedStorage;
        double storageUtilizationPercentage = (usedStorage / totalStorage) * 100;
        double storageConsumed30Days = usedStorage + (dailyStorageGrowth * 30);
        //2. Calculate the current available storage.
        System.out.print("\nAvailible storage :" + availableStorage);
        //3. Calculate the current storage utilization percentage.
        System.out.printf("\nStorage Utilization percentage: %.2f", storageUtilizationPercentage);
        //4. Calculate the projected used storage after 30 days.
        System.out.print("\nProjected consumed Storage after 30Days: " + storageConsumed30Days);
        //5. Calculate the projected available storage after 30 days.
        System.out.print("\nProjected available Storage after 30Days: " + (availableStorage - (dailyStorageGrowth * 30)));
        //6. Calculate the projected storage utilization percentage.
        System.out.printf("\nProjected Storage Utilization percentage after 30Days: %.2f", storageConsumed30Days / (totalStorage * 100));
        //7. Display all original attributes and calculated results in the console.
        System.out.printf("\n serverName = " + availableStorage );
        System.out.printf("\n totalStorage = " + availableStorage );
        System.out.printf("\n usedStorage = " + usedStorage );
        System.out.printf("\n dailyStorageGrowth = " + dailyStorageGrowth );
        System.out.printf("\n daysToProject = " + daysToProject );
        System.out.printf("\n encryptionEnabled = " + encryptionEnabled );
        System.out.printf("\n serverClassification = " + serverClassification );
    }
}
