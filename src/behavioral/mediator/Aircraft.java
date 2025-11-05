package behavioral.mediator;

public abstract class Aircraft {
    protected AirTrafficControl atc;
    protected String id;
    
    public Aircraft(AirTrafficControl atc, String id) {
        this.atc = atc;
        this.id = id;
    }
    
    public abstract void requestLanding();
    public abstract void requestTakeoff();
    public abstract void land();
    public abstract void takeoff();
    public abstract void waitInQueue();
    
    public String getId() {
        return id;
    }
}