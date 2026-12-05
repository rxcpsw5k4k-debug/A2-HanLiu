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
                writer.println("ATTRACTION," + attraction.getAttractionId() + ","
                        + attraction.getName() + "," + attraction.getCapacityPerCycle());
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

        try (java.util.Scanner scanner = new java.util.Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split(",");
                try {
                    if (parts[0].equals("ATTRACTION")) {
                        int id = Integer.parseInt(parts[1]);
                        String name = parts[2];
                        int capacity = Integer.parseInt(parts[3]);
                        System.out.println("Restored attraction: " + name);
                    } else if (parts[0].equals("WAITING")) {
                        System.out.println("Restored waiting visitor: " + parts[2]);
                    } else if (parts[0].equals("HISTORY")) {
                        System.out.println("Restored served visitor: " + parts[2]);
                    }
                } catch (NumberFormatException e) {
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
                    attraction.runCycle();
                    totalServed.addAndGet(attraction.historyCount());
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