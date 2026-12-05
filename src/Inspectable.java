public interface Inspectable {

    void closeForInspection();

    void reopenAfterInspection();

    void recordInspectionResult(String result);

    boolean isClosed();
}
