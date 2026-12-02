package diseaseTracker;

import edu.princeton.cs.algs4.Graph;
import edu.princeton.cs.algs4.ST;

/**
 * represents a population of a given amount of people
 * 
 * @author Caliana Caldwell + Keanu Cruz
 */
public class Population {
	private Graph contactGraph;
	private ST<Integer, Person> people;
	private int popSize;
	
	/**
	 * randomly generates a Population of a given size.
	 * 
	 * @param size
	 */
	public ST<Integer, Person> generatePopulation(int size) {
		people = new ST<Integer, Person>();
		popSize = size;
		for (int i = 0; i < size; i++) {
			//TODO - add a way for vaccination status to be selected randomly, given
			//the user-input chance of vaccination.
			Person p = new Person(i, false);
			people.put(i, p);
		}
		
		// initialize contactGraph with vertices correspondent to each personID
		contactGraph = new Graph(popSize);
		
		
		return people;
	}
	
	/**
	 * represents two people coming into contact with each other
	 * 
	 * @param person1
	 * @param person2
	 */
	public void addContact(Person person1, Person person2) {
		int pID1 = -1;
		int pID2 = -1;
		
		for (int i : people.keys()) {
			if (people.get(i) == person1) {
				pID1 = i;
			}
			if (people.get(i) == person2) {
				pID2 = i;
			}
			
		}
		
		if (pID1 == -1 || pID2 == -1 || pID1 == pID2) {
			return;
		}
		
		for (int neighbor : contactGraph.adj(pID1)) {
			if (neighbor == pID2) {
				return;
			}
		}
	
		contactGraph.addEdge(pID1, pID2);
		
	}
	
	/**
	 * retrieves a person's information based on their ID
	 * 
	 * @param personID
	 */
	public Person getPerson(int id) {
		if (people.contains(id)) {
			return people.get(id);
		}
		
		return null;
	}
	
	/**
	 * returns all IDs of people that a given Person has had contact with
	 * 
	 * @param personID
	 */
	public int[] getContacts(int id) {
		int[] contacts = new int[popSize];
		
		for (int i : contactGraph.adj(id)) {
			int j = 0;
			contacts[j] = i;
			j++;
		}
		
		return contacts;
	}
	
	/**
	 * returns a Graph of the population
	 * 
	 */
	public Graph getGraph() {
		return contactGraph;
		
	}
	
	/**
	 * returns the size of the population
	 * 
	 */
	public int getPopSize() {
		return popSize;
	}
	
	
}
