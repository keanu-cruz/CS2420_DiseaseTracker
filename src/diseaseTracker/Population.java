package diseaseTracker;

import edu.princeton.cs.algs4.Graph;
import edu.princeton.cs.algs4.ST;

/**
 * Represents a population of a given amount of people
 * 
 * @author Caliana Caldwell + Keanu Cruz
 */
public class Population {
	private Graph contactGraph;
	private ST<Integer, Person> people;
	private int popSize;
	
	/**
	 * Randomly generates a Population of a given size.
	 * 
	 * @param size
	 */
	public ST<Integer, Person> generatePopulation(int size) {
		people = new ST<Integer, Person>();
		popSize = size;
		for (int i = 0; i < size; i++) {
			Person p = new Person(i, false);
			people.put(p.getId(), p);
		}
		
		// initialize contactGraph with vertices correspondent to each personID
		contactGraph = new Graph(popSize);
		
		
		return people;
	}
	
	/**
	 * Represents two people coming into contact with each other
	 * 
	 * @param person1
	 * @param person2
	 */
	public void addContact(Person person1, Person person2) {
		int pID1 = person1.getId();
		int pID2 = person2.getId();
		
		if (pID1 == pID2) {
			return;
		}
		
		contactGraph.addEdge(pID1, pID2);
		
	}
	
	/**
	 * Retrieves a person's information based on their ID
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
	 * Returns all IDs of people that a given Person has had contact with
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
	 * Returns a Graph of the population
	 * 
	 */
	public Graph getGraph() {
		return contactGraph;
		
	}
	
	/**
	 * Returns the size of the population
	 * 
	 */
	public int getPopSize() {
		return popSize;
	}
}
