package behavioral.mediator;

public class CommercialAircraft extends Aircraft {
    
    public CommercialAircraft(AirTrafficControl atc, String id) {
        super(atc, id);
    }
    
    @Override
    public void requestLanding() {
        System.out.println(id + ": Requesting landing permission");
        atc.requestLanding(this);
    }
    
    @Override
    public void requestTakeoff() {
        System.out.println(id + ": Requesting takeoff permission");
        atc.requestTakeoff(this);
    }
    
    @Override
    public void land() {
        System.out.println(id + ": Landing completed");
    }
    
    @Override
    public void takeoff() {
        System.out.println(id + ": Taking off");
    }
    
    @Override
    public void waitInQueue() {
        System.out.println(id + ": Waiting in queue");
    }
}