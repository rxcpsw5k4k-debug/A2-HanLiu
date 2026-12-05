import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;


public class ThemePark {

    private HashMap<Integer, Attraction> attractions;
    private HashSet<Visitor> allVisitors;

    public ThemePark() {
        this.attractions = new HashMap<>();
        this.allVisitors = new HashSet<>();
    }

    public void registerAttraction(Attraction attraction) {
        attractions.put(attraction.getAttractionId(), attraction);
        System.out.println("Registered attraction: " + attraction.getName());
    }

    public Attraction findById(int attractionId) {
        return attractions.get(attractionId);
    }
    
    public java.util.Collection<Attraction> getAttractionsSnapshot() {
    return attractions.values();
    }


    public int seatsServedByAttraction(Attraction attraction) {
        return attraction.historyCount();
    }

    public int countDistinctVisitors() {
        return allVisitors.size();
    }

    public void addVisitorToPark(Visitor visitor) {
        allVisitors.add(visitor);
    }

    public void backupToFile(String filePath) {
    try (java.io.PrintWriter writer = new java.io.PrintWriter(filePath)) {
        for (Attraction attraction : attractions.values()) {
            String type = attraction instanceof Ride ? "RIDE" : "SHOW";
            writer.println("ATTRACTION," + type + "," + attraction.getAttractionId() + ","
                    + attraction.getName() + "," + attraction.getCapacityPerCycle());

            Staff op = attraction.getOperator();
            if (op != null) {
                writer.println("OPERATOR," + attraction.getAttractionId() + ","
                        + op.getStaffId() + "," + op.getName() + ","
                        + op.getAge() + "," + op.getRole());
            }

            for (Visitor v : attraction.getWaitingLineSnapshot()) {
                writer.println("WAITING," + attraction.getAttractionId() + ","
                        + v.getVisitorId() + "," + v.getName() + ","
                        + v.getAge() + "," + v.getTicketType());
            }
            for (Visitor v : attraction.getHistorySnapshot()) {
                writer.println("HISTORY," + attraction.getAttractionId() + ","
                        + v.getVisitorId() + "," + v.getName() + ","
                        + v.getAge() + "," + v.getTicketType());
            }
        }
        System.out.println("Backup saved to " + filePath);
    } catch (Exception e) {
        System.out.println("Backup failed: " + e.getMessage());
    }
}


    public void restoreFromFile(String filePath) {
        java.io.File file = new java.io.File(filePath);
        if (!file.exists()) {
            System.out.println("Restore failed: file not found (" + filePath + ")");
            return;
        }

        Attraction current = null;

    try (java.util.Scanner scanner = new java.util.Scanner(file)) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.isBlank()) {
                continue;
            }
            String[] p = line.split(",");
            try {
                if (p[0].equals("ATTRACTION")) {
                    String type = p[1];
                    int id = Integer.parseInt(p[2]);
                    String name = p[3];
                    int capacity = Integer.parseInt(p[4]);
                    if (type.equals("RIDE")) {
                        current = new Ride(id, name, capacity);
                    } else {
                        current = new Show(id, name, capacity);
                    }
                    registerAttraction(current);
                } else if (p[0].equals("OPERATOR")) {
                    int attractionId = Integer.parseInt(p[1]);
                    int staffId = Integer.parseInt(p[2]);
                    String name = p[3];
                    int age = Integer.parseInt(p[4]);
                    String role = p[5];
                    Staff staff = new Staff(staffId, name, age, role);
                    Attraction target = findById(attractionId);
                    if (target != null) {
                        target.assignOperator(staff);
                    }
                } else if (p[0].equals("WAITING")) {
                    int attractionId = Integer.parseInt(p[1]);
                    int visitorId = Integer.parseInt(p[2]);
                    String name = p[3];
                    int age = Integer.parseInt(p[4]);
                    String ticket = p[5];
                    Visitor v = new Visitor(visitorId, name, age, ticket);
                    Attraction target = findById(attractionId);
                    if (target != null) {
                        target.joinLine(v);
                    }
                } else if (p[0].equals("HISTORY")) {
                    int attractionId = Integer.parseInt(p[1]);
                    int visitorId = Integer.parseInt(p[2]);
                    String name = p[3];
                    int age = Integer.parseInt(p[4]);
                    String ticket = p[5];
                    Visitor v = new Visitor(visitorId, name, age, ticket);
                    Attraction target = findById(attractionId);
                    if (target != null) {
                        target.recordServed(v);
                    }
                }
            } catch (RuntimeException e) {
                System.out.println("Skipped malformed line: " + line);
            }
        }
        System.out.println("Restore completed from " + filePath);
    } catch (Exception e) {
        System.out.println("Restore failed: " + e.getMessage());
    }
}
    public void runAllAttractionsConcurrently(int cyclesPerAttraction) {
        ExecutorService pool = Executors.newFixedThreadPool(attractions.size());
        AtomicInteger totalServed = new AtomicInteger(0);

        for (Attraction attraction : attractions.values()) {
            pool.submit(() -> {
                for (int i = 0; i < cyclesPerAttraction; i++) {
                    int before = attraction.historyCount();
                    attraction.runCycle();
                    int after = attraction.historyCount();
                    totalServed.addAndGet(after - before);
                }
            });
        }

        pool.shutdown();
        try {
            pool.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            System.out.println("Concurrency interrupted: " + e.getMessage());
        }

        System.out.println("All attractions finished. Total served (counted per cycle): " + totalServed.get());
        System.out.println("Distinct visitors in the park: " + countDistinctVisitors());
    }

}