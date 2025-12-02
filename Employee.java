
public class Employee {
	String firstName;
	String lastName;
	int registration;
	int age;
	int daysWorked;
	int vacationDaysTaken;
	double salary;
	int yearsWorked;
	
	public Employee(String firstName, String lastName, int registration, int age, int daysWorked, 
			int vacationDaysTaken, double salary, int yearsWorked) 
	{
		this.firstName = firstName;
		this.lastName = lastName;
		this.registration = registration;
		this.age = age;
		this.daysWorked = daysWorked;
		this.vacationDaysTaken = vacationDaysTaken;
		this.salary = salary;
		this.yearsWorked = yearsWorked;
	} // constructor
	
	   public int timeToRetirement() {
		   int min = 60 - age;
		   if  (min > 40 - yearsWorked) {
			   min = 40 - yearsWorked;
		   } // if
		   return min;
		   // time to retirement = min(60 - age, 40 - yearsWorked)
		   } // time to retirement

		   public int vacationTimeLeft() 
		   {
		       return (daysWorked/360)*(30 - vacationDaysTaken);
			   // vacation time left = (daysWorked/360)*(30 - vacationDaysTaken)
		   } // vacation time left

		   public double calculateBonus() {
		       return 0.02 * salary;
			   // bonus = 2.2*salary
		   } // calculate bonus
} // class Employee
