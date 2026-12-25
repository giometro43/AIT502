package m1b;

/**@author Giovanni Castillo AIT502-11
Module: Conditionals
Assignment: M1B-21	
Program: 155 Leader Board
*/
public class P155LeaderBoard {
	/* Requirements: 
	 * Read from the command line the user name (a single word) and number of points (double) for 3 gamers. 
	 * Print the leader board starting with the user having the most points. */
	public static void main(String[] args) {
		System.out.println("Leader Board by Giovanni Castillo on 08/31/2025");
		
		// initialize the variables to be used for the scores in CLI
		String user1 = args[0];
		double points1 = Double.parseDouble(args[1]);
		String user2 = args[2];
		double points2 = Double.parseDouble(args[3]);
		String user3 = args[4];
		double points3 = Double.parseDouble(args[5]);
	
		
		if(points1 < points2) { 
			String tempUser = user1;
			user1 = user2;
			user2 = tempUser;
			double tempPoints = points1;
			points1 = points2;
			points2 = tempPoints;
			}
		if (points2 < points3) {
			//exchanges user 2 with user3
			String tempUser = user3;
			user3 = user2;
			user2 = tempUser;
			double tempPoints = points3;
			points3 = points2;
			points2 = tempPoints;
 
			if (points1 < points2) { // nested if statement
				tempUser = user1;
				user1 = user2;
				user2 = tempUser;
				tempPoints = points1;
				points1 = points2;
				points2 = tempPoints;
			}
		}
		System.out.println("LEADER BOARD: ");
		System.out.println("user " + user1 + ",  - Points: " + points1);
		System.out.println("user " + user2 + ",  - Points: " + points2);
		System.out.println("user " + user3 + ",  - Points: " + points3);

		
	}

}
