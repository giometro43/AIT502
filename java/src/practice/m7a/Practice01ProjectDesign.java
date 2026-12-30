package practice.m7a;

/**
 * AIT 502 syllabus practice — Project design
 * Module 7A — Project design
 *
 * Given information / input:
 * - Design a fictional municipal service-ticket system; no production data.
 * - Ticket attributes: unique positive ID, short nonblank description, priority (Low, Medium, High), status (Open, Assigned, Closed), assigned technician (optional until assignment).
 * - Technician attributes: unique nonblank ID and nonblank name.
 *
 * Rules and assumptions:
 * - New tickets start Open and unassigned. Assignment requires a known technician and changes status to Assigned.
 * - Only Assigned tickets may be closed; Closed tickets cannot be reassigned or reopened. Duplicate ticket IDs are rejected.
 * - The system must support listing all tickets, filtering by priority and counting tickets per status.
 *
 * Requirements:
 * 1. Document responsibilities of ticket, technician, ticket inventory/manager and application driver; list fields, relationships and validation rules.
 * 2. Describe proposed public operations and their inputs and behavior in words, without implementing them.
 * 3. Sketch a class relationship diagram and how data will be stored and retrieved.
 * 4. Design at least six test cases: create, assign, close, duplicate ID, unknown technician, invalid transition; record anticipated behavior in your own words.
 *
 * Test cases:
 * - Review the design for every rule and verify there is a responsible class for each operation.
 *
 * Restrictions:
 * - Design only. Use comments or a separate design note; no complete working implementation yet.
 *
 * Complete independently. No starter implementation or expected answers.
 */
public class Practice01ProjectDesign {
    // Write your independent implementation here.
}
