package m5b;

/**@author Giovanni Castillo AIT502-11
Module: Classes and interfaces
Assignment: M5B-21
Program: P551 Bicycle
*/	
public class P551Bicycle {
	/**Start from the code in section: 
	 * What Is an Interface? 
	 * https://docs.oracle.com/javase/tutorial/java/concepts/interface.html 
	 * to an external site. Adapt the code for interface Bicycle as described below
	 * Add a new method for the interface bicycle: 
	 * ring the bell with a parameter indicating how many time.*/
	
	interface Bicycle {
	    void changeCadence(int newValue);
	    void changeGear(int newValue);
	    void speedUp(int increment);
	    void applyBrakes(int decrement);
	    void ringBell(int times); // New method as per requirements
	}

	static class ACMEBicycle implements Bicycle {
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
	            System.out.println("Ring!");
	        }
	    }

	    public void printStates() {
	        System.out.println("cadence:" + cadence + " speed:" + speed + " gear:" + gear);
	    }
	}

	public static void main(String[] args) {
	    System.out.println("Bicycle Interface by Giovanni Castillo on 09/28/2025");
	    ACMEBicycle bike = new ACMEBicycle();
	    bike.changeCadence(50);
	    bike.changeGear(10);  // lol its a 10 speed bike, those are fast!
	    bike.speedUp(10);
	    bike.applyBrakes(3);
	    bike.printStates();
	    bike.ringBell(3); 
	}
	
}

