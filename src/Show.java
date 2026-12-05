public class Show extends Attraction {

    public Show(int attractionId, String name, int capacityPerCycle) {
        super(attractionId, name, capacityPerCycle);
    }

    @Override
    public boolean canRunCycle() {
        return getOperator() != null;
    }
}
