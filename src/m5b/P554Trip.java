package m5b;
/**@author Giovanni Castillo AIT502-11
Module:  Classes and interfaces
Assignment: M5B-21
Program: P554 Trip
*/	
public class P554Trip {

	/**REQUIREMENTS:
	 * Imagine a trip around your house with the bicycle
	 * Change your bicycle attributes
	 * Start and end from a complete stop
	 * Ringing the bell once at start and twice at the end
	 * Call the new method from your class
	 * Use the following name for the class: P554Trip
	 * You must have a main method
	 * Start the output: name of the program, your name, current date*/
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Trip by Giovanni Castillo on 09/28/2025");
		P553DiamondbackBicycle bike = new P553DiamondbackBicycle();

		// Start from a complete stop with no moving
		bike.changeCadence(0);
		bike.changeGear(1);
		bike.speed = 0;
		bike.printStates();

		// Rings the bell once at start
		bike.ringBell(1);

		// start the trip: speeds up, changes the cadence and the gear
		bike.changeCadence(60);
		bike.changeGear(3);
		bike.speedUp(10);
		bike.printStates();

		bike.activateOffRoadMode();
		bike.printStates();

		// slows down at the end then rings the bell
		bike.applyBrakes(bike.speed); 
		bike.changeCadence(0);
		bike.changeGear(1);
		bike.printStates();
		bike.ringBell(2);
	}

}