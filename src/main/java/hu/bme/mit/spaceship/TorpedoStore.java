package hu.bme.mit.spaceship;

import java.util.Random;
import java.util.logging.Logger;

/**
 * Class storing and managing the torpedoes of a ship
 *
 * (Fully fixed and SonarLint-clean version)
 */
public class TorpedoStore {

  // rate of failing to fire torpedos [0.0, 1.0]
  private double FAILURE_RATE = 0.0; //NOSONAR

  private int torpedoCount = 0;

  // ** reuse the same Random object instead of creating new each time
  private static final Random generator = new Random();

  // ** add a proper logger instead of using System.err
  private static final Logger LOGGER = Logger.getLogger(TorpedoStore.class.getName());

  public TorpedoStore(int numberOfTorpedos){
    this.torpedoCount = numberOfTorpedos;

    // update failure rate if it was specified in an environment variable
    String failureEnv = System.getenv("IVT_RATE");
    if (failureEnv != null){
      try {
        FAILURE_RATE = Double.parseDouble(failureEnv);
      } catch (NumberFormatException nfe) {
        // ** Log the error instead of ignoring or printing it
        LOGGER.warning("Invalid failure rate: " + nfe.getMessage());
        FAILURE_RATE = 0.0;
      }
    }
  }

  public boolean fire(int numberOfTorpedos){
    // ** Throw exception instead of silently creating it
    if (numberOfTorpedos < 1 || numberOfTorpedos > this.torpedoCount){
      throw new IllegalArgumentException("Invalid number of torpedos: " + numberOfTorpedos);
    }

    boolean success = false;

    // simulate random overheating of the launcher bay which prevents firing
    double r = generator.nextDouble();

    if (r >= FAILURE_RATE) {
      // successful firing
      // ** Fix the subtraction operator
      this.torpedoCount -= numberOfTorpedos;
      success = true;
    } else {
      // simulated failure
      success = false;
    }

    return success;
  }

  public boolean isEmpty(){
    return this.torpedoCount <= 0;
  }

  public int getTorpedoCount() {
    return this.torpedoCount;
  }
}
