package diseaseTracker;

import java.util.Arrays;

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
		int[] contacts = new int[contactGraph.degree(id)];
		int j = 0;
		
		for (int i : contactGraph.adj(id)) {
			contacts[j++] = i;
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
	
	/**
	 * test case for population
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		Population pop1 = new Population();
		Population pop2 = new Population();
		
		//test generatePopulation
		System.out.println("===Testing generatePopulation===");
		
		ST<Integer, Person> p1 = pop1.generatePopulation(10);
		ST<Integer, Person> p2 = pop2.generatePopulation(9);
		
		
		System.out.println();
		System.out.println("p1:");
		for (int i : p1.keys()) {
			System.out.println("ID: " + i + "	|	Person: " + p1.get(i));
		}
		System.out.println();
		System.out.println("p2:");
		for (int i : p2.keys()) {
			System.out.println("ID: " + i + "	|	Person: " + p2.get(i));
		}
		System.out.println();
		System.out.println();
		
		//test addContact/getContacts
		System.out.println("===Testing addContact & getContacts===");
		System.out.println();
		
		pop1.addContact(p1.get(0), p1.get(1));
		pop1.addContact(p1.get(0), p1.get(2));
		pop1.addContact(p1.get(0), p1.get(3));
		pop1.addContact(p1.get(0), p1.get(4));
		pop1.addContact(p1.get(0), p1.get(5));
		pop1.addContact(p1.get(0), p1.get(6));
		pop1.addContact(p1.get(0), p1.get(7));
		pop1.addContact(p1.get(0), p1.get(8));
		pop1.addContact(p1.get(0), p1.get(9));
		
		int[] contacts1 = pop1.getContacts(0);
		System.out.println(Arrays.toString(contacts1));
		
		pop2.addContact(p2.get(0), p2.get(1));
		pop2.addContact(p2.get(0), p2.get(2));
		pop2.addContact(p2.get(0), p2.get(3));
		pop2.addContact(p2.get(0), p2.get(4));
		pop2.addContact(p2.get(0), p2.get(5));
		pop2.addContact(p2.get(0), p2.get(6));
		pop2.addContact(p2.get(0), p2.get(7));
		pop2.addContact(p2.get(0), p2.get(8));
		
		int[] contacts2 = pop2.getContacts(0);
		System.out.println(Arrays.toString(contacts2));
		System.out.println();
		System.out.println();
		
		//test getPerson
		System.out.println("===Testing getPerson===");
		System.out.println();
		
		System.out.println("pop1 person 0, susceptible:");
		System.out.println(pop1.getPerson(0));
		System.out.println();
		p1.get(0).vaccinate();
		System.out.println("pop1 person 0, vaccinated:");
		System.out.println(pop1.getPerson(0));
		
		System.out.println();
		System.out.println();
		
		//testing getGraph
		System.out.println("===Testing getGraph===");
		System.out.println();
		System.out.println(pop1.getGraph());
		System.out.println();
		System.out.println(pop2.getGraph());
		System.out.println();
		System.out.println();
		
		//testing getPopSize
		System.out.println("===Testing getPopSize===");
		System.out.println();
		System.out.println("population 1: " + pop1.getPopSize());
		System.out.println("population 2: " + pop2.getPopSize());
		System.out.println();
		
		
		
	}
}
