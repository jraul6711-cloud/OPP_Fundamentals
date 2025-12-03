
public class SalesRep extends Employee {
	private double salesMade;
	
	public SalesRep(String firstName, String lastName, int registration, int age, int daysWorked, 
			int vacationDaysTaken, double salary, int yearsWorked, double salesMade) {
		super(firstName, lastName, registration, age, daysWorked, vacationDaysTaken, salary, yearsWorked);
		this.salesMade = salesMade;
	} // constructor
	
	   public double calculateComission() {
		      return (0.01 * salesMade);// comission = 0.1 * salesMade
		   }
	   
	   public double getSalesMade() {
		   return salesMade;
	   }
	
} // class SalesRepresentative
