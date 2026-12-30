package practice.m1a;

/**
 * AIT 502 syllabus practice — Predefined data types
 * Chapter 1.2 — Built-in types
 *
 * Given information / input:
 * - City department: Information Technology
 * - License classification: G (one character)
 * - Auto-renewal enabled: true
 * - Purchased (paid) seats: 212
 * - Assigned (in use) seats: 187
 * - Price per purchased seat per month: $18.75
 * - Proposed additional purchased seats: 15
 * - Months per year: 12
 *
 * Rules and assumptions:
 * - All purchased seats are billed, whether assigned or unused.
 * - The proposal increases purchased seats only; assigned seats remain 187.
 * - The monthly price per seat remains unchanged.
 *
 * Requirements:
 * 1. Declare a variable for each supplied attribute using an appropriate data type.
 * 2. Calculate current unused seats and current utilization (assigned seats as a percentage of purchased seats).
 * 3. Calculate the current annual cost of all purchased seats.
 * 4. Calculate the proposed purchased-seat total, unused-seat total, and proposed annual cost.
 * 5. Calculate the additional annual cost caused by the proposal.
 * 6. Display the original attributes and all calculated results using descriptive labels; show currency and percentages to two decimal places.
 *
 * Test cases:
 * - Run with the supplied values.
 * - Change additional purchased seats from 15 to 0, then to 30; the calculations and labels must reflect the new value without editing the formulas.
 *
 * Restrictions:
 * - No loops, conditional statements or arrays. Do not hardcode calculated results or repeat calculations unnecessarily.
 *
 * Complete independently. No starter implementation or expected answers.
 */
public class Practice01BuiltInTypes {
	 public static void main(String[] args) {
    // Write your independent implementation here.
//	1. Declare a variable for each supplied attribute using an appropriate data type.

	//		 * - City department: Information Technology
	String cityDepartment = "Information Technology";
	//		 * - License classification: G (one character)
	char licenseClass = 'G';
	//		 * - Auto-renewal enabled: true
	boolean licenseAutoRenewal = true;
	//		 * - Purchased (paid) seats: 212
	int paidSeats = 212;
	//		 * - Assigned (in use) seats: 187
	int assignedSeats = 187;
	//		 * - Price per purchased seat per month: $18.75
	double seatPriceMonthly = 18.75;
	//		 * - Proposed additional purchased seats: 15
	int proposedNewSeats = 15;
	//		 * - Months per year: 12
	int monthsPerYear = 12;
//	 * 2. Calculate current unused seats and current utilization (assigned seats as a percentage of purchased seats).
	int unusedSeats = paidSeats - assignedSeats;
	double seatUtilizationPercentage = (assignedSeats / paidSeats) * 100;
//	 * 3. Calculate the current annual cost of all purchased seats.
	double annualSeatCost = (paidSeats * seatPriceMonthly) * monthsPerYear;
//	 * 4. Calculate the proposed purchased-seat total, unused-seat total, and proposed annual cost.
	int proposedSeatTotal = paidSeats + proposedNewSeats;
	//redundant already defined right? unless the proposed seat total unused was the desired calc
	int proposedUnusedSeatTotal = proposedSeatTotal - assignedSeats;
	double proposedAnnualCost = (proposedSeatTotal * seatPriceMonthly) * monthsPerYear;
	
//	 * 5. Calculate the additional annual cost caused by the proposal.
	double additionalSeatAnnualCost = proposedAnnualCost - annualSeatCost;
//	 * 6. Display the original attributes and all calculated results using descriptive labels; show currency and percentages to two decimal places.
	System.out.print("cityDepartment = " + cityDepartment);
	System.out.print("\nlicenseClass = " + licenseClass);
	System.out.print("\nlicenseAutoRenewal = " + licenseAutoRenewal);
	System.out.print("\npaidSeats = " + paidSeats);
	System.out.print("\nassignedSeats = " + assignedSeats);
	System.out.print("\nseatPriceMonthly = " + seatPriceMonthly);
	System.out.print("\nproposedNewSeats = " + proposedNewSeats);
	System.out.print("\nmonthsPerYear = " + monthsPerYear);
	System.out.print("\nunusedSeats = " + unusedSeats);
	System.out.print("\nseatUtilizationPercentage = " + seatUtilizationPercentage);
	System.out.print("\nannualSeatCost = " + annualSeatCost);
	System.out.print("\nproposedSeatTotal = " + proposedSeatTotal);
	System.out.print("\nproposedUnusedSeatTotal = " + proposedUnusedSeatTotal);
	System.out.print("\nproposedAnnualCost = " + proposedAnnualCost);
	System.out.print("\nadditionalSeatAnnualCost = " + additionalSeatAnnualCost);




	}
}
