package behavioral.mediator;

public class Main {
    public static void main(String[] args) {
        ControlTower tower = new ControlTower();
        
        Aircraft flight101 = new CommercialAircraft(tower, "AA101");
        Aircraft flight202 = new CommercialAircraft(tower, "UA202");
        Aircraft flight303 = new CommercialAircraft(tower, "DL303");
        
        tower.registerAircraft(flight101);
        tower.registerAircraft(flight202);
        tower.registerAircraft(flight303);
        
        flight101.requestLanding();
        flight202.requestLanding();
        tower.runwayCleared();
        flight303.requestTakeoff();
    }
}