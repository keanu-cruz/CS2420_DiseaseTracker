package diseaseTracker;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;

/**
 * Controls functionality between classes and DiseaseTrackerGUI
 *
 * @author Keanu Cruz + Caliana Caldwell
 *
 */
public class DiseaseTrackerController {
	private StatisticsSimulator statsSim;
	private DiseaseSimulator sim;
	private int currentDay = 0;
	private final int patientZero = 0;

	@FXML
	private Label statsSusceptibleLabel;
	@FXML
	private Label statsInfectedLabel;
	@FXML
	private Label statsVaccinatedLabel;
	@FXML
	private Label statsRecoveredLabel;
	@FXML
	private Label dayLabel;
	@FXML
	private Pane graphPane;
	@FXML
	private GraphDrawer graphDrawer;
	@FXML
	private Slider populationSlider;
	@FXML
	private Label populationLabel;
	@FXML
	private Slider vaxSlider;
	@FXML
	private Label vaxLabel;
	@FXML
	private Slider transmissionSlider;
	@FXML
	private Label transmissionLabel;
	@FXML
	private Slider recoverySlider;
	@FXML
	private Label recoveryLabel;
	@FXML
	private Button startButton;
	@FXML
	private Button analyzeNetworkButton;
	@FXML
	private TextArea analyzeText;

	/**
	 * Initializes Sliders and Listener for GUI.
	 */
	@FXML
	public void initialize() {
		
		// === Sliders Initialized to Labels ===
	    populationSlider.valueProperty().addListener(
	        (observable, oldValue, newValue) -> {
	        		populationLabel.setText(
	                String.valueOf(newValue.intValue())
	            );
	        }
	    );
	    
	    vaxSlider.valueProperty().addListener(
		        (observable, oldValue, newValue) -> {
		        		vaxLabel.setText(
		                String.valueOf(newValue.intValue() + "%")
		            );
		        }
		    );
	    
	    transmissionSlider.valueProperty().addListener(
		        (observable, oldValue, newValue) -> {
		        		transmissionLabel.setText(
		                String.valueOf(newValue.intValue() + "%")
		            );
		        }
		    );
	    
	    recoverySlider.valueProperty().addListener(
		        (observable, oldValue, newValue) -> {
		        		recoveryLabel.setText(
		                String.valueOf(newValue.intValue() + " Days")
		            );
		        }
		    );
	    
	    // === Event Listener for Analyze Network Button ===
	    analyzeNetworkButton.setOnMouseClicked(event -> {
			if (sim != null) {
				analyzeText.setText(String.valueOf(sim.analyzeNetwork(patientZero)));
			}
	    });
	}
	
	/**
	 * Reads Values from sliders and runs simulation, stats
	 *  and drawing once start is clicked.
	 */
	@FXML
	private void handleStartSimulation() {
		
		// === Get Values from sliders ===
		int populationSize = (int) populationSlider.getValue();
		double vaccinationRate = (double) vaxSlider.getValue();
		double transmissionRate = (double) transmissionSlider.getValue();
		int recoveryPeriod = (int) recoverySlider.getValue();
		
		sim = new DiseaseSimulator(populationSize, transmissionRate, vaccinationRate, recoveryPeriod);
		statsSim = new StatisticsSimulator();
		graphDrawer = new GraphDrawer(graphPane);
		
		// === Create initial Infection ===
		sim.injectInfection(patientZero);
		
		// === Vaccinate Population based on slider ===
		sim.vaccinatePopulation();
		
		// === Calculate Day 0 stats ===
		statsSim.updateStats(sim.getPopulation());
		
		// === Update Stats Board ===
		refreshStats();
		
		// === Lock Interactables ===
		interactablesLocked(true);
		
		// === Draw Graph ===
		graphDrawer.drawGraph(sim.getPopulation());
		
		
	}
	
	/**
	 * Updates Simulation for Next Day Button Logic.
	 */
	@FXML
	private void handleNextDay() {
		// === Advance Day & Day Label ===
		currentDay++;
		dayLabel.setText(String.valueOf("Day " + currentDay));

		// === Run Sim ===
		sim.simulateDay();
		statsSim.updateStats(sim.getPopulation());
		refreshStats();
		
		// === Update Graph ===
		graphDrawer.drawGraph(sim.getPopulation());
		
	}
	
	/**
	 * Clears all simulation logic, stats, and drawings.
	 */
	@FXML
	private void handleResetDay() {
		
		// === Unlock Interactables ===
		interactablesLocked(false);
		
		// === Reset Day Counter and Text ===
		currentDay = 0;
		dayLabel.setText(String.valueOf("Day " + currentDay));
		clearStats();
		
		// === Clear Graph Drawing ===
		graphPane.getChildren().clear();
		
		// === Clear Text Area ===
		analyzeText.clear();
		
		
	}
	

	/**
	 * Updates Stats Dashboard numbers.
	 */
	private void refreshStats() {
		statsSusceptibleLabel.setText(String.valueOf(statsSim.getSusceptibleCount()));
		statsInfectedLabel.setText(String.valueOf(statsSim.getInfectedCount()));
		statsVaccinatedLabel.setText(String.valueOf(statsSim.getVaccinatedCount()));
		statsRecoveredLabel.setText(String.valueOf(statsSim.getRecoveredCount()));
	}
	
	/**
	 * Clears Stats Dashboard numbers.
	 */
	private void clearStats() {
		statsSusceptibleLabel.setText("N/A");
		statsInfectedLabel.setText("N/A");
		statsVaccinatedLabel.setText("N/A");
		statsRecoveredLabel.setText("N/A");
	}
	
	/**
	 * Allows locking or unlocking of interactables.
	 */
	private void interactablesLocked(boolean isLocked) {
		populationSlider.setDisable(isLocked);
		vaxSlider.setDisable(isLocked);
		transmissionSlider.setDisable(isLocked);
		recoverySlider.setDisable(isLocked);
		startButton.setDisable(isLocked);
	}
}
