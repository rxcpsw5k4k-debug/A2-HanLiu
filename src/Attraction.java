import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


public abstract class Attraction {

    private int attractionId;
    private String name;
    private Staff operator;
    private int capacityPerCycle;
    private int cyclesRun;
    private LinkedList<Visitor> waitingLine;
    private ArrayList<Visitor> servedHistory;


    public Attraction(int attractionId, String name, int capacityPerCycle) {
        this.attractionId = attractionId;
        this.name = name;
        this.capacityPerCycle = capacityPerCycle;
        this.cyclesRun = 0;
        this.waitingLine = new LinkedList<>();
        this.servedHistory = new ArrayList<>();

    }

    public int getAttractionId() { return attractionId; }
    public String getName() { return name; }
    public Staff getOperator() { return operator; }
    public int getCapacityPerCycle() { return capacityPerCycle; }
    public int getCyclesRun() { return cyclesRun; }
    public int getWaitingLineSize() { return waitingLine.size(); }

    public ArrayList<Visitor> getWaitingLineSnapshot() {
        return new ArrayList<>(waitingLine);
    }

    public ArrayList<Visitor> getHistorySnapshot() {
        return new ArrayList<>(servedHistory);
    }

    
    public void assignOperator(Staff staff) {
        this.operator = staff;
        System.out.println("Assigned operator " + staff.getName() + " to " + this.name);
    }

    public void removeOperator() {
        System.out.println("Removed operator from " + this.name);
        this.operator = null;
    }

    public void joinLine(Visitor visitor) {
        waitingLine.add(visitor);
        System.out.println(visitor.getName() + " joined the waiting line for " + this.name);
    }

    public Visitor serveNextVisitor() {
        if (waitingLine.isEmpty()) {
            System.out.println("The waiting line for " + this.name + " is empty.");
            return null;
        }
        Visitor next = waitingLine.removeFirst();
        System.out.println(next.getName() + " is next to be served at " + this.name);
        return next;
    }
        public void displayWaitingLine() {
        System.out.println("Waiting line for " + this.name + ":");
        if (waitingLine.isEmpty()) {
            System.out.println("  (empty)");
            return;
        }
        for (Visitor v : waitingLine) {
            System.out.println("  - " + v.getName() + " (age " + v.getAge() + ")");
        }
    }
        public abstract boolean canRunCycle();

            public void recordServed(Visitor visitor) {
        servedHistory.add(visitor);
        System.out.println(visitor.getName() + " has been recorded in the history of " + this.name);
    }
        public boolean hasVisited(Visitor visitor) {
        return servedHistory.contains(visitor);
    }
        public int historyCount() {
        return servedHistory.size();
    }
        public void displayHistory() {
        System.out.println("Visit history for " + this.name + ":");
        if (servedHistory.isEmpty()) {
            System.out.println("  (no visitors yet)");
            return;
        }
        for (Visitor v : servedHistory) {
            System.out.println("  - " + v);
        }
    }
        public void displayHistoryByAge() {
        ArrayList<Visitor> sorted = new ArrayList<>(servedHistory);
        Collections.sort(sorted);
        System.out.println("History sorted by age:");
        for (Visitor v : sorted) {
            System.out.println("  - " + v);
        }
    }
        public void displayHistoryByNameAndTicket() {
        ArrayList<Visitor> sorted = new ArrayList<>(servedHistory);
        sorted.sort(new Comparator<Visitor>() {
            @Override
            public int compare(Visitor a, Visitor b) {
                int byName = a.getName().compareTo(b.getName());
                if (byName != 0) {
                    return byName;
                }
                return a.getTicketType().compareTo(b.getTicketType());
            }
        });
        System.out.println("History sorted by name then ticket type:");
        for (Visitor v : sorted) {
            System.out.println("  - " + v);
        }
    }
        public void runCycle() {
        if (!canRunCycle()) {
            System.out.println(this.name + " cannot run a cycle right now.");
            return;
        }

        int taken = 0;
        while (taken < capacityPerCycle && !waitingLine.isEmpty()) {
            Visitor visitor = serveNextVisitor();
            recordServed(visitor);
            taken++;
        }

        cyclesRun++;
        System.out.println("Cycle completed at " + this.name + ". Total cycles run: " + cyclesRun);
    }




}