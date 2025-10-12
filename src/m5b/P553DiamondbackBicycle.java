package m5b;
/**@author Giovanni Castillo AIT502-11
Module:  Classes and interfaces
Assignment: M5B-21
Program: P553 Diamondback Bicycle
*/	
public class P553DiamondbackBicycle {

	/**REQUIREMENTS:
	 * Pick a brand of bycicle that you like
	 * Start from the code in section: 
	 * What Is an Interface? 
	 * https://docs.oracle.com/javase/tutorial/java/concepts/interface.html 
	 * to an external site.
	 * Adapt the code for class ACMEBicycle as described below
	 * Implement the method for ring the bell. Write in the console 
	 * "Clang! Clang!..." for how many times the parameter indicates.
	 * Add a new method for your brand bicycle 
	 * that makes sense only for your brand (something special about it)
	 *
	 * My brand is Diamondback, its a mountain bike brand.
	 * So I will add a method for off-road mode. */
	
	int cadence = 0;
	int speed = 0;
	int gear = 1;

	public void changeCadence(int newValue) {
		cadence = newValue;
	}

	public void changeGear(int newValue) {
		gear = newValue;
	}

	public void speedUp(int increment) {
		speed = speed + increment;
	}

	public void applyBrakes(int decrement) {
		speed = speed - decrement;
	}

	public void ringBell(int times) {
		for (int i = 0; i < times; i++) {
			System.out.println("ring! ring!...");
		}
	}

	public void activateOffRoadMode() {
		gear = 1; // low gear for off-road
		cadence = 80; 
		speed = speed / 2; 
		System.out.println("off road modee activated!"
		+ " gear set to " + gear + ", cadence set to " + cadence +
		", speed reduced to " + speed + ". "+ "ready for the mountain!");
	}

	public void printStates() {
		System.out.println("cadence:" + cadence + " speed:" + speed + " gear:" + gear);
	}

	public static void main(String[] args) {
		System.out.println("Diamondback Bicycle by Giovanni Castillo on 09/28/2025");
		P553DiamondbackBicycle bike = new P553DiamondbackBicycle();
		bike.changeCadence(70);
		bike.changeGear(3);
		bike.speedUp(15);
		bike.applyBrakes(5);
		bike.printStates();
		bike.ringBell(2); // Demonstrate bell ringing
		bike.activateOffRoadMode(); // Demonstrate off-road mode
	}

}