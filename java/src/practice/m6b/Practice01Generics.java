package practice.m6b;

/**
 * AIT 502 syllabus practice — Generics
 * Chapter 3 — Generics
 *
 * Given information / input:
 * - Device identifier inventory: CH-SRV-042, PD-LAP-007, CH-SW-011.
 * - Ticket ID inventory: 1024, 1025, 1026 (whole numbers).
 *
 * Rules and assumptions:
 * - Positions are zero-based. Preserve insertion order. Invalid positions must be rejected without changing contents.
 * - Removing an item removes the item at the requested position.
 * - Both empty and populated inventories are valid.
 *
 * Requirements:
 * 1. Create one reusable generic inventory holder supporting insertion at the end, retrieval by position, removal by position, size, and an empty-state check.
 * 2. In your driver create an inventory for text identifiers and a separate one for numeric ticket IDs; insert the supplied values.
 * 3. Display both inventories, retrieve the item at position 1, remove the item at position 0 and report resulting sizes and empty states.
 * 4. Demonstrate invalid retrieval and removal safely; explain how type safety prevents mixing incompatible data.
 *
 * Test cases:
 * - Test empty state before adding, the given operations, out-of-range positions -1 and size, then removing the remaining items.
 *
 * Restrictions:
 * - Use type parameters, not raw types; write one reusable implementation rather than separate holders per data type.
 *
 * Complete independently. No starter implementation or expected answers.
 */
public class Practice01Generics {
    // Write your independent implementation here.
}
