import java.util.HashMap;

public class Main {
	public static void main(String[] args) {

		// Creating sales team members
		SalesRep rep1 = new SalesRep("Alicia", "Gómez", 101, 30, 200, 5, 30000, 2, 50000);
		SalesRep rep2 = new SalesRep("Marco", "López", 102, 28, 190, 2, 28000, 1, 30000);
		SalesRep rep3 = new SalesRep("Karina", "Hernández", 103, 35, 210, 3, 32000, 4, 70000);

		System.out.println("Sales made by " + rep1.firstName + " are $" + rep1.getSalesMade());
		System.out.println("The comission for " + rep1.firstName + " is $" + rep1.calculateComission());

		System.out.println("Days of vacation for " + rep2.firstName + " are " + rep2.vacationTimeLeft());
		System.out.println("Time to retirement is " + rep3.firstName + " are " + rep3.timeToRetirement()
		+ " years");
		System.out.println("Bonus for " + rep1.firstName + " is $" + rep1.calculateBonus());

		// Now, we add them to the HashMap
		HashMap<Integer, SalesRep> dinamiteTeam = new HashMap<>();
		dinamiteTeam.put(101, rep1);
		dinamiteTeam.put(102, rep2);
		dinamiteTeam.put(103, rep3);

		// Create a manager (manager has personal sales too)
		SalesManager manager = new SalesManager("Adrián", "Bringas", 201, 40, 220, 4, 50000, 10, 20000, dinamiteTeam);

		// Calculate commissions
		double commission = manager.calculateComission();

		// Print results
		System.out.println("Total commission (3%): $" + commission);
	} // main
} // class Main