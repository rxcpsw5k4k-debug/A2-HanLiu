public class Toilet implements Inspectable {

    private int toiletId;
    private String location;
    private boolean closedForInspection;
    private String inspectionResult;

    public Toilet(int toiletId, String location) {
        this.toiletId = toiletId;
        this.location = location;
        this.closedForInspection = false;
    }

    @Override
    public void closeForInspection() {
        this.closedForInspection = true;
        System.out.println("Toilet at " + location + " is closed for inspection.");
    }

    @Override
    public void reopenAfterInspection() {
        this.closedForInspection = false;
        System.out.println("Toilet at " + location + " is reopened after inspection.");
    }

    @Override
    public void recordInspectionResult(String result) {
        this.inspectionResult = result;
        System.out.println("Inspection result for toilet at " + location + ": " + result);
    }

    @Override
    public boolean isClosed() {
        return closedForInspection;
    }

    public int getToiletId() { return toiletId; }
    public String getLocation() { return location; }
}
