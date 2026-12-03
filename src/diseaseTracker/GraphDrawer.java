package diseaseTracker;

import edu.princeton.cs.algs4.Graph;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.paint.Color;

import edu.princeton.cs.algs4.StdRandom;

/**
 * Draws people and their contacts in reference to a contactGraph.
 * <p> Draws lines that connect two people who have made contact (edge in a graph) then 
 * assigns one of four colored circles to a person dependent on their InfectionStatus 
 * (vertex in a graph).</p>
 * 
 *
 * @author Keanu Cruz + Caliana Caldwell
 *
 */
public class GraphDrawer {

	private Pane graphPane;
	private double[] x;
	private double[] y;

	/**
	 * Constructs GraphDrawer to graphPane in GUI.
	 * @param graphPane
	 */
	public GraphDrawer(Pane graphPane) {
		this.graphPane = graphPane;
	}
	
	/**
	 * Draws edges and vertexes of a contactGraph.
	 * @param population
	 */
	public void drawGraph(Population population) {
		
		Graph graph = population.getGraph();
		int size = graph.V();
		
		// === Generate Positions ===
		if (x == null) {
			x = new double[size];
			y = new double[size];
			
			for (int i = 0; i < size; i++) {
				x[i] = StdRandom.uniformDouble(25.0, graphPane.getWidth() - 25);
				y[i] = StdRandom.uniformDouble(25.0, graphPane.getHeight() - 25);
			}
		}
		
		graphPane.getChildren().clear();
		
		// === Draw Connections ===
		for (int i = 0; i < size; i++) {
			for (int contact : graph.adj(i)) {
				
				if (i < contact) {
					Line line = new Line(x[i], y[i], x[contact], y[contact]);
					line.setStroke(Color.web("#8D8E8F" , 0.3));
					
					graphPane.getChildren().add(line);
				}
			}
		}
		
		// === Draw People ===
		for (int i = 0; i < size; i++) {
			
			Person person = population.getPerson(i);
			
			Circle circle = new Circle(x[i], y[i], 6);
			circle.setFill(getColor(person));
			
			graphPane.getChildren().add(circle);
		}
	}
	
	/**
	 * Assigns Color based on Infection Status
	 * @param person
	 * @return
	 */
	private Color getColor(Person person) {
		if (person.getStatus() == InfectionStatus.INFECTED) {
			return Color.web("#ff3a3a");
		}
		
		if (person.getStatus() == InfectionStatus.RECOVERED) {
			return Color.web("#ff8104");
		}
		
		if (person.getStatus() == InfectionStatus.VACCINATED) {
			return Color.web("#4cff49");
		}
		
		return Color.web("#46afff");
	}
}
