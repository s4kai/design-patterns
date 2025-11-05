package behavioral.mediator;

import java.util.ArrayList;
import java.util.List;

public class ControlTower implements AirTrafficControl {
    private final List<Aircraft> aircrafts = new ArrayList<>();
    private boolean runwayAvailable = true;
    
    @Override
    public void registerAircraft(Aircraft aircraft) {
        aircrafts.add(aircraft);
        System.out.println("Control Tower: " + aircraft.getId() + " registered");
    }
    
    @Override
    public void requestLanding(Aircraft aircraft) {
        if (runwayAvailable) {
            runwayAvailable = false;
            aircraft.land();
            System.out.println("Control Tower: Landing approved for " + aircraft.getId());
        } else {
            aircraft.waitInQueue();
            System.out.println("Control Tower: " + aircraft.getId() + " must wait, runway busy");
        }
    }
    
    @Override
    public void requestTakeoff(Aircraft aircraft) {
        if (runwayAvailable) {
            runwayAvailable = false;
            aircraft.takeoff();
            System.out.println("Control Tower: Takeoff approved for " + aircraft.getId());
        } else {
            System.out.println("Control Tower: " + aircraft.getId() + " must wait, runway busy");
        }
    }
    
    public void runwayCleared() {
        runwayAvailable = true;
        System.out.println("Control Tower: Runway is now available");
    }
}