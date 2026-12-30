package practice.m5b;

/**
 * AIT 502 syllabus practice — Classes and interfaces
 * Chapter 3 — Classes and interfaces
 *
 * Given information / input:
 * - Device 1: label Lab-Switch, address 192.0.2.10, Online, monitoring enabled.
 * - Device 2: label Lab-Server, address 192.0.2.20, Offline, monitoring disabled.
 *
 * Rules and assumptions:
 * - Name and address must be nonblank. Treat addresses as text; full IP validation is not required.
 * - Status is either Online or Offline. Monitoring is a Boolean setting.
 * - Availability means the device is Online, independently of monitoring status.
 *
 * Requirements:
 * 1. Create a NetworkDevice class with private state for the four attributes, a way to construct devices, and controlled access and updates.
 * 2. Create a Monitorable interface specifying operations to report status and availability; make your concrete device class honor that contract.
 * 3. In a separate driver create the two devices, display their original states, change device 2 to Online and enable monitoring, and display its updated state.
 * 4. Demonstrate calling status/availability through the interface and reject invalid data without silently changing valid prior state.
 *
 * Test cases:
 * - Test both original states, the update, a blank label, and an invalid status.
 *
 * Restrictions:
 * - Use separate source files as needed. Do not copy the original bicycle exercises or expose all fields publicly.
 *
 * Complete independently. No starter implementation or expected answers.
 */
public class Practice01ClassesAndInterfaces {
    // Write your independent implementation here.
}
