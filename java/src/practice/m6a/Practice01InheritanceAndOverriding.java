package practice.m6a;

/**
 * AIT 502 syllabus practice — Inheritance and overriding
 * Chapter 3 — Inheritance and overriding
 *
 * Given information / input:
 * - Workstation: ID WS-01, manufacturer ExampleTech, lifecycle Active, operating system Windows 11.
 * - Server: ID SRV-01, manufacturer LabSystems, lifecycle Active, storage capacity 2000 GB.
 * - Additional asset: ID WS-02, manufacturer ExampleTech, lifecycle Retired, operating system Linux.
 *
 * Rules and assumptions:
 * - Asset IDs and manufacturers must be nonblank; lifecycle is Active or Retired.
 * - Operating system must be nonblank; server capacity must be positive.
 *
 * Requirements:
 * 1. Create an encapsulated common Asset class containing identifier, manufacturer and lifecycle.
 * 2. Create Workstation and Server subtypes with their respective additional fields.
 * 3. Provide an inventory display operation on the common type and override it so each subtype displays its own details.
 * 4. In a driver, store the three objects together using the common type, then display all through that common type and demonstrate runtime dispatch.
 * 5. Explain how inheritance differs from composition, in your own words.
 *
 * Test cases:
 * - Test all three assets, empty ID, invalid lifecycle and zero server capacity.
 *
 * Restrictions:
 * - Use inheritance and overriding; do not use type-based branches to decide which display operation to call.
 *
 * Complete independently. No starter implementation or expected answers.
 */
public class Practice01InheritanceAndOverriding {
    // Write your independent implementation here.
}
