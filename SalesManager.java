import java.util.HashMap;

public class SalesManager extends SalesRep {
	HashMap<Integer, SalesRep> salesTeam = new HashMap<>();
	
	public SalesManager(String firstName, String lastName, int registration, int age, int daysWorked, 
			int vacationDaysTaken, double salary, int yearsWorked, double salesMade, HashMap<Integer, SalesRep> 
	salesTeam) 
	{
		super(firstName, lastName, registration, age, daysWorked, vacationDaysTaken, salary, yearsWorked, 
				salesMade);
		this.salesTeam = salesTeam;
	}
	
	@Override
	public double calculateComission() {
		double totalSales = 0;
		for (SalesRep srep : salesTeam.values()) {
			totalSales += srep.getSalesMade();
		}
		return (0.03 * (totalSales + getSalesMade()));
	} // calculateComission
	
} // class SalesManager
