package diseaseTracker;

import edu.princeton.cs.algs4.BreadthFirstPaths;
import edu.princeton.cs.algs4.StdRandom;

/**
 * Handles the spreading of the disease, simulates transmission
 * 
 * @author Caliana Caldwell + Keanu Cruz
 */
public class DiseaseSimulator {
	private Population population;
	//transmission rate is a number for a N in 100 chance of infection
	private double transmissionRate;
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
	 * infects a person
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
	 * 
	 */
	public void simulateDay() { 
		//boolean array for whether a given person was infected at the beginning of the day
		boolean [] infectedToday = new boolean[population.getPopSize()];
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
					
				int randPerson = StdRandom.uniformInt(0, population.getPopSize());
				int j = 3;
				Person contact = population.getPerson(randPerson);
					
				while (j > 0) {
					if (contact == p) {
						continue;
					}
					
					if ((contact.getStatus() == InfectionStatus.INFECTED) 
							|| (contact.getStatus() == InfectionStatus.VACCINATED)
							|| (contact.getStatus() == InfectionStatus.RECOVERED)) {
							
						population.addContact(p, contact); //debating about the need to keep this: do we want every edge to only mean that a contact resulted in an infection?
						j--;
					}
					//has a chance to infect a susceptible person based on transmissonRate
					if (contact.getStatus() == InfectionStatus.SUSCEPTIBLE) {
						population.addContact(p, contact);
							
						double d = StdRandom.uniformDouble(0, 100);
							
						if (d <= transmissionRate) {
							contact.infect();
						}
							
						j--;
					}
				}
			}
		}
	}
	
	/**
	 * vaccinates the population based on the given vaccination rate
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
			boolean recovered = p.getStatus() == InfectionStatus.RECOVERED;
			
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
			
			sb.append("Person id: " + i + "		|	Days infected: " + days + 
					"	|	Recovered: " + recovered + "	|	Path to Patient Zero: " + distance + "\n");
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
	
	
}
