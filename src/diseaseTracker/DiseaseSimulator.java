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
	public void simulateDay() { //TODO - Change logic to match graph.adj() for a contact.
		
		boolean[] infectedToday = new boolean[population.getPopSize()];
		
		for (int i = 0; i < population.getPopSize(); i ++) {
			infectedToday[i] = population.getPerson(i).getStatus() == 
					InfectionStatus.INFECTED;
		}
		
		for (int i = 0; i < population.getPopSize(); i++) {
			
			Person p = population.getPerson(i);
			
			boolean dayZero = true;
			
			if (infectedToday[i]) {
				
				if (!dayZero) {
					p.incrementDaysInfected(); // added by Keanu
				}
				
				dayZero = false;
				
				if(p.getDaysInfected() >= recoverPeriod) {
					p.recover();// separated logic to increment days infected then recover check.  //changed to use the recover() method
					continue;
				}
				
				for (int contactID : population.getGraph().adj(i)) {
					Person contact = population.getPerson(contactID);
					
					if (contact.getStatus() == InfectionStatus.SUSCEPTIBLE) {
						double chance = StdRandom.uniformDouble(0, 100);
						
						if (chance < transmissionRate) {
							contact.infect();
						}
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
	public BreadthFirstPaths analyzeNetwork (int id) {
		BreadthFirstPaths bfs = new BreadthFirstPaths(this.population.getGraph(), id);
		return bfs;
	}

	/**
	 * Returns a population.
	 * @return
	 */
	public Population getPopulation() {
		return population;
	}
	
	
}
