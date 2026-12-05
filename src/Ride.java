public class Ride extends Attraction implements Inspectable {

    private boolean closedForInspection;
    private String inspectionResult;

    public Ride(int attractionId, String name, int capacityPerCycle) {
        super(attractionId, name, capacityPerCycle);
        this.closedForInspection = false;
    }


    @Override
    public boolean canRunCycle() {
        if (getOperator() == null) {
            return false;
        }
        if (getWaitingLineSize() == 0) {
            return false;
        }
        if (closedForInspection) {
            return false;
        }
        return true;
    }

    @Override
    public void closeForInspection() {
        this.closedForInspection = true;
        System.out.println(this.getName() + " is closed for inspection.");
    }

    @Override
    public void reopenAfterInspection() {
        this.closedForInspection = false;
        System.out.println(this.getName() + " is reopened after inspection.");
    }

    @Override
    public void recordInspectionResult(String result) {
        this.inspectionResult = result;
        System.out.println("Inspection result for " + this.getName() + ": " + result);
    }

    @Override
    public boolean isClosed() {
        return closedForInspection;
    }
}