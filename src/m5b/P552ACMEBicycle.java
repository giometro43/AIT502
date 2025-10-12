package m5b;
/**@author Giovanni Castillo AIT502-11
Module:  Classes and interfaces
Assignment: M5B-21
Program: P552 ACME Bicycle
*/	
public class P552ACMEBicycle {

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
			System.out.println("Ring! Ring!...");
		}
	}

	public void printStates() {
		System.out.println("cadence:" + cadence + " speed:" + speed + " gear:" + gear);
	}

	public static void main(String[] args) {
		System.out.println("ACME Bicycle by Giovanni Castillo on 09/28/2025");
		P552ACMEBicycle bike = new P552ACMEBicycle();
		bike.changeCadence(50);
		bike.changeGear(2);
		bike.speedUp(10);
		bike.applyBrakes(3);
		bike.printStates();
		bike.ringBell(3); 
	}
}