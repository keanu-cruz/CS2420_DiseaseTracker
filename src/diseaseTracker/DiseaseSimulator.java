package diseaseTracker;

import edu.princeton.cs.algs4.BreadthFirstPaths;
import edu.princeton.cs.algs4.StdRandom;

/**
 * Simulates the average contact spread of an infectious disease.
 * <p> DiseaseSimulator creates a population of a given size 
 * applies an infection transmission rate, a vaccination percentage of population
 * and a recovery period. These variables are used to simulate a day to day
 * progression of how a disease spreads through a population.</p>
 * 
 * @author Caliana Caldwell + Keanu Cruz
 */
public class DiseaseSimulator {
	private Population population;
	private double transmissionRate; //transmission rate is a number for a N in 100 chance of infection
	private double vaccinationRate;
	private int recoverPeriod;
	
	/**
	 * Constructs a DiseaseSimulator using fields population, transmissionRate, vaccinationRate,
	 * and recoverPeriod.
	 * @param population
	 * @param transmissionRate
	 * @param vaccinationRate
	 * @param recoverPeriod
	 */
	public DiseaseSimulator(int populationSize, double transmissionRate, double vaccinationRate, int recoverPeriod) {
		super();
		this.population = new Population();
		this.transmissionRate = transmissionRate;
		this.vaccinationRate = vaccinationRate;
		this.recoverPeriod = recoverPeriod;
		
		population.generatePopulation(populationSize);
	}

	/**
	 * Infects Patient Zero
	 * 
	 * @param ID of the person to be infected
	 */
	public void injectInfection(int personID) {
		Person p = population.getPerson(personID);
		p.infect();
	}
	
	/**
	 * Causes one day to pass, simulates transmissions that could happen in a day,
	 * as well as how many people may recover from the illness in a given day
	 * depending on how long they've been sick.
	 */
	public void simulateDay() { 
		boolean [] infectedToday = new boolean[population.getPopSize()]; // Boolean array for a person infected at the beginning of the day.
		for (int i = 0; i < population.getPopSize(); i ++) {
			infectedToday[i] = population.getPerson(i).getStatus() == 
					InfectionStatus.INFECTED;
		}
		
		for (int i = 0; i < population.getPopSize(); i++) {
			Person p = population.getPerson(i);
			
			if (infectedToday[i]) {
				p.incrementDaysInfected();
				
				if (p.getDaysInfected() >= recoverPeriod) {
					p.recover();
				}
					
				for (int j = 3; j > 0; j--) {
					
					int randPerson = StdRandom.uniformInt(0, population.getPopSize());
					Person contact = population.getPerson(randPerson);
					
					if (contact == p) {
						continue;
					}
					
					if ((contact.getStatus() == InfectionStatus.INFECTED) 
							|| (contact.getStatus() == InfectionStatus.VACCINATED)
							|| (contact.getStatus() == InfectionStatus.RECOVERED)) {
							
						population.addContact(p, contact); //debating about the need to keep this: do we want every edge to only mean that a contact resulted in an infection?
					}
					//has a chance to infect a susceptible person based on transmissonRate
					if (contact.getStatus() == InfectionStatus.SUSCEPTIBLE) {
						population.addContact(p, contact);
							
						double d = StdRandom.uniformDouble(0, 100);
							
						if (d <= transmissionRate) {
							contact.infect();
						}
					}
				}
			}
		}
	}
	
	/**
	 * Vaccinates the population based on the given vaccination rate
	 * 
	 */
	public void vaccinatePopulation() {
		double vaxChance = this.vaccinationRate / 100;
		int vaxNumber = (int) (vaxChance * this.population.getPopSize());
		
		//randomly chooses a person in the population to attempt to vaccinate, but only vaccinates them if they are succeptible.
		for (int i = 0; i < vaxNumber; i++) {
			int randCitizen = (int) StdRandom.uniformDouble(0, this.population.getPopSize());
			
			while (population.getPerson(randCitizen).getStatus() == InfectionStatus.VACCINATED ||
					population.getPerson(randCitizen).getStatus() == InfectionStatus.INFECTED) {
				randCitizen = (int) StdRandom.uniformDouble(0, this.population.getPopSize());
			}
			
			population.getPerson(randCitizen).vaccinate();		
		}
	}
	
	/**
	 * Analyzes how far an outbreak could potentially reach
	 * through a populations connection network.
	 * 
	 * @param id of a Person
	 */
	public String analyzeNetwork (int id) {
		BreadthFirstPaths bfs = new BreadthFirstPaths(this.population.getGraph(), id);
		StringBuilder sb = new StringBuilder();
		
		sb.append("People connected to Patient Zero:\n\n");		
		
		for (int i = 0; i < population.getPopSize(); i++) {
			if (!bfs.hasPathTo(i)) {
				continue;
			}
			
			Person p = population.getPerson(i);
			int days = p.getDaysInfected();
			InfectionStatus status = p.getStatus();
			
			StringBuilder path = new StringBuilder();
			for (int j : bfs.pathTo(i)) {
				if (j == i) {
					path.append(i + "\n");
				}
				else {
					path.append(j + " -> ");
				}
			}
			String distance = path.toString();
			
			sb.append(String.format("Person ID: %-4d |    Days Infected: %-4d |    Infection Status: %-14s |    Path to "
					+ "Patient Zero: %s%n", i, days, status, distance));
			
		}
		
		String network = sb.toString();
		
		return network;
	}

	/**
	 * Returns a population.
	 * @return
	 */
	public Population getPopulation() {
		return population;
	}
	
	/**
	 * test case for disease simulator
	 * 
	 */
	public static void main(String[] args) {
		DiseaseSimulator ds1 = new DiseaseSimulator(50, 40, 40, 15);
		DiseaseSimulator ds2 = new DiseaseSimulator(30, 50, 30, 20);
		
		//testing injectInfection
		System.out.println("===Testing injectInfection & vaccinatePopulation===");
		
		ds1.injectInfection(0);
		ds2.injectInfection(0);
		
		//testing vaccinatePopulation
		ds1.vaccinatePopulation();
		ds2.vaccinatePopulation();
		
		System.out.println("ds1:");
		for (int i = 0; i < ds1.population.getPopSize(); i++) {
			Person p = ds1.population.getPerson(i);
			System.out.println(p.toString());
		}
		System.out.println();
		System.out.println("ds2: ");
		for (int i = 0; i < ds2.population.getPopSize(); i++) {
			Person p = ds2.population.getPerson(i);
			System.out.println(p.toString());
		}
		System.out.println();
		System.out.println();
		
		//testing simulateDay
		ds1.simulateDay();
		ds1.simulateDay();
		ds1.simulateDay();
		ds1.simulateDay();
		ds1.simulateDay();
		ds2.simulateDay();
		ds2.simulateDay();
		ds2.simulateDay();
		ds2.simulateDay();
		ds2.simulateDay();
		
		System.out.println("===Testing simulateDay===");
		System.out.println();
		System.out.println("ds1:");
		for (int i = 0; i < ds1.population.getPopSize(); i++) {
			Person p = ds1.population.getPerson(i);
			System.out.println(p.toString());
		}
		System.out.println();
		System.out.println("ds2: ");
		for (int i = 0; i < ds2.population.getPopSize(); i++) {
			Person p = ds2.population.getPerson(i);
			System.out.println(p.toString());
		}
		System.out.println();
		System.out.println();
		
		System.out.println("===Testing analyzeNetwork===");
		System.out.println();
		System.out.println(ds1.analyzeNetwork(0));
		System.out.println();
		System.out.println(ds2.analyzeNetwork(0));
		
		
		
	}
}
