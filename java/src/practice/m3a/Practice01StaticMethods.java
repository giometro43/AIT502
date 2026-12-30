package practice.m3a;

/**
 * AIT 502 syllabus practice — Static methods
 * Chapter 2 — Functions/static methods
 *
 * Given information / input:
 * - Process the following disk records (ID, capacity GB, used GB): DISK-A, 500, 125; DISK-B, 200, 180; DISK-C, 80, 80; DISK-D, 100, 0; DISK-E, 0, 5.
 * - Store or read the records using techniques from earlier modules.
 *
 * Rules and assumptions:
 * - Valid capacity is greater than zero; used space must be between zero and capacity inclusive.
 * - Utilization below 70 percent = Normal; 70 to below 90 = Warning; 90 or above = Critical.
 * - Reject invalid records and continue processing the others.
 *
 * Requirements:
 * 1. Write distinct static methods for validating a record, calculating available space, calculating utilization, determining its status, and displaying a record.
 * 2. The calling program must use those methods for every record and avoid duplicating calculations.
 * 3. For valid disks display ID, capacity, used space, available space, utilization to two decimals and status; for invalid disks display the ID and rejection reason.
 *
 * Test cases:
 * - Run all five supplied records; additionally test utilization exactly 70 and 90 percent, and used space greater than capacity.
 *
 * Restrictions:
 * - Use static methods with meaningful responsibilities; do not put all calculations into the entry point.
 *
 * Complete independently. No starter implementation or expected answers.
 */
public class Practice01StaticMethods {
    // Write your independent implementation here.
}
