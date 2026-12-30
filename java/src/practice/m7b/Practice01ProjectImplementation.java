package practice.m7b;

/**
 * AIT 502 syllabus practice — Project implementation
 * Module 7B — Project implementation
 *
 * Given information / input:
 * - Use the Module 7A design and rules (see practice.m7a).
 * - Technicians: T1 Alex, T2 Morgan.
 * - Tickets: 101 Printer offline (Low); 102 Backup failure (High); 103 Software request (Medium); 104 Account lockout (High); 105 Monitor issue (Low).
 *
 * Rules and assumptions:
 * - New tickets start Open and unassigned. Only known technicians can assign an Open ticket, which then becomes Assigned; only Assigned tickets may close.
 * - Closed tickets cannot be reassigned or reopened, and duplicate IDs are rejected.
 *
 * Requirements:
 * 1. Implement separate classes for tickets, technicians, inventory/manager and driver; create all five tickets and both technicians.
 * 2. Assign 102 to T1 and 104 to T2; close 102; leave the remaining tickets Open.
 * 3. Display a full list, the High-priority list, counts by status and each assigned technician's ID.
 * 4. Show that duplicate ID 101, assignment to unknown technician T9, and closing an Open ticket are rejected without corrupting data.
 * 5. Include a written test log describing input, actual behavior and pass/fail.
 *
 * Test cases:
 * - Run the supplied scenario; test an attempted reassignment of closed ticket 102 and an empty inventory.
 *
 * Restrictions:
 * - Implement independently using your own Module 7A design; no copying old project code.
 *
 * Complete independently. No starter implementation or expected answers.
 */
public class Practice01ProjectImplementation {
    // Write your independent implementation here.
}
