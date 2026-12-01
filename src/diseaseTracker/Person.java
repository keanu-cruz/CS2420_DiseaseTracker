package diseaseTracker;

/**
 * Represents a person using an ID number and a list of potential infection
 * details.
 *
 * @author Keanu Cruz + Caliana Caldwell
 *
 */
public class Person {
	private int id;
	private InfectionStatus status = InfectionStatus.SUSCEPTIBLE;
	private int daysInfected = 0;
	private boolean vaccinated = false;

	/**
	 * Constructs a singular person.
	 * 
	 * @param id number that represents a person
	 * @param vaccinated person can be immune if set to true.
	 */
	public Person(int id, boolean vaccinated) {
		super();
		this.id = id;
		this.vaccinated = vaccinated;

		if (vaccinated) {
			this.status = InfectionStatus.VACCINATED;
		}
		//added by Caliana
		else {
			this.status = InfectionStatus.SUSCEPTIBLE;
		}
	}

	/**
	 * Changes persons infection status to INFECTED if not already VACCINATED.
	 */
	public void infect() {
		if (!vaccinated) {
			status = InfectionStatus.INFECTED;
			daysInfected = 0;
		}
	}

	/**
	 * Changes persons infection status to RECOVERED.
	 */
	public void recover() {
		if (!vaccinated) {
			status = InfectionStatus.RECOVERED;
		}
	}

	/**
	 * Changes persons infection status to VACCINATED.
	 */
	public void vaccinate() {
		if (status == InfectionStatus.INFECTED) {
			return;
		}
		status = InfectionStatus.VACCINATED;
		vaccinated = true;
	}

	/**
	 * Returns the infection status of a Person.
	 * 
	 * @return status
	 */
	public InfectionStatus getStatus() {
		return status;
	}
	
	/**
	 * sets the infection status of a Person
	 * 
	 * @param new InfectionStatus
	 */
	public void setStatus(InfectionStatus s) {
		//added by Caliana
		this.status = s;
	}

	/**
	 * Returns unique number that represents a person.
	 * 
	 * @return id
	 */
	public int getId() {
		return id;
	}

	/**
	 * Returns number of days infected;
	 * 
	 * @return daysInfected
	 */
	public int getDaysInfected() {
		return daysInfected;
	}
	
	/**
	 * Increments days infected by 1.
	 * @return
	 */
	public int incrementDaysInfected() {
		return daysInfected++;
	}

	/**
	 * Returns true if person is VACCINATED.
	 * 
	 * @return vaccinated
	 */
	public boolean isVaccinated() {
		return vaccinated;
	}


	@Override
	public String toString() {
		return "Person [id = " + id + ", status = " + status + ", daysInfected = " + daysInfected + ", vaccinated = "
				+ vaccinated + "]";
	}

	/**
	 * Test Client for Person.
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		Person p1 = new Person(1, false);
		Person p2 = new Person(2, false);
		Person p3 = new Person(3, true);
		
		// === Test toString()
		System.out.println("=== Test toString ===");
		System.out.println(p1.toString());
		System.out.println(p3.toString());
		System.out.println();
		
		// === Test isVaccinated()
		System.out.println("=== Test isVaccinated ===");
		System.out.println("Expected: p1 - false | p3 - true");
		System.out.println("Actual:   p1 - " + p1.isVaccinated() + " | p3 - " + p3.isVaccinated());
		System.out.println();

		// === Test infect() ===
		System.out.println("=== Test Infect ===");
		p1.infect();
		p3.infect();

		System.out.println("Expected: p1 - INFECTED | p3 - VACCINATED");
		System.out.println("Actual:   p1 - " + p1.getStatus() + " | p3 - " + p3.getStatus());
		System.out.println();

		// === Test recover() ===
		System.out.println("=== Test Recover ===");
		p1.recover();
		p3.recover(); // if vaccinated there should be no need to recover

		System.out.println("Expected: p1 - RECOVERED | p3 - VACCINATED");
		System.out.println("Actual:   p1 - " + p1.getStatus() + " | p3 - " + p3.getStatus());
		System.out.println();
		
		// === Test vaccinate() ===
		System.out.println("=== Test Vaccinate ===");
		p1.vaccinate(); // basic testing to vaccinate. May add additional functionality with a threshold.
		p3.vaccinate(); 

		System.out.println("Expected: p1 - VACCINATED | p3 - VACCINATED");
		System.out.println("Actual:   p1 - " + p1.getStatus() + " | p3 - " + p3.getStatus());
		System.out.println();
		
		

	}

}
