package diseaseTracker;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;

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
	}
	
	@FXML
	private void handleStartSimulation() {
		
		// === Get Values from sliders ===
		int populationSize = (int) populationSlider.getValue();
		double vaccinationRate = (double) vaxSlider.getValue();
		double transmissionRate = (double) transmissionSlider.getValue();
		int recoveryPeriod = (int) recoverySlider.getValue();
		
		sim = new DiseaseSimulator(populationSize, transmissionRate, vaccinationRate, recoveryPeriod);
		statsSim = new StatisticsSimulator();
		
		// === Create initial Infection ===
		sim.injectInfection(0);
		
		// === Calculate Day 0 stats ===
		statsSim.updateStats(sim.getPopulation());
		
		// === Update Stats Board ===
		refreshStats();
		
		// === Lock Interactables ===
		interactablesLocked(true);
		
		//TODO - drawGraph()
		
	}
	
	@FXML
	private void handleNextDay() {
		currentDay++;
		dayLabel.setText(String.valueOf("Day " + currentDay));

		sim.simulateDay();
		statsSim.updateStats(sim.getPopulation());
		refreshStats();
		//TODO updateDrawing()
	}
	
	@FXML
	private void handleResetDay() {
		
		// === Unlock Interactables ===
		interactablesLocked(false);
		
		// === Reset Day Counter and Text ===
		currentDay = 0;
		dayLabel.setText(String.valueOf("Day " + currentDay));
		clearStats();
		//TODO - Clear Drawing
		
		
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
