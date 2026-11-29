package diseaseTracker;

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
	public void simulateDay() { //TODO - Change logic to match graph.adj() for a contact.
		for (int i = 0; i < population.getPopSize(); i++) {
			Person p = population.getPerson(i);
			if (p.getStatus() == InfectionStatus.INFECTED) {
				
				p.incrementDaysInfected(); // added by Keanu
				
				if(p.getDaysInfected() >= recoverPeriod) {
					p.setStatus(InfectionStatus.RECOVERED); // separated logic to increment days infected then recover check.
				}
			}
			if (p.getStatus() == InfectionStatus.SUSCEPTIBLE) {
				double d = StdRandom.uniformDouble(0, 100);
				if (d <= transmissionRate) {
					p.setStatus(InfectionStatus.INFECTED);
				}
			}
		}
	}
	
	public void vaccinatePopulation() {
		//TODO - create a vaccinated total for population using vaccinationRate.
	}
	
	/**
	 * Analyzes how far an outbreak could potentially reach
	 * through a populations connection network.
	 */
	public void analyzeNetwork () {
		//TODO - create BFS path that show how many reachable and how far furthest reach is.
	}

	/**
	 * Returns a population.
	 * @return
	 */
	public Population getPopulation() {
		return population;
	}
	
	
}