import java.util.ArrayList;
import java.util.Collections;

public class AssignmentTwo {

    public static void main(String[] args) {

// ===== Part 1: Modelling the park's people =====
Staff manager = new Staff(1, "Alice", 35, "operator");
Visitor visitorA = new Visitor(101, "Bob", 22, "Adult");
Visitor visitorB = new Visitor(102, "Carol", 17, "Child");
Visitor visitorC = new Visitor(103, "David", 30, "Adult");
System.out.println(manager);
System.out.println(visitorA);
System.out.println(visitorB);
System.out.println(visitorC);
ArrayList<Visitor> people = new ArrayList<>();
people.add(visitorA);
people.add(visitorB);
people.add(visitorC);
Collections.sort(people);
for (Visitor v : people) {
    System.out.println(v);
}


// ===== Part 2: Modelling the park's attractions =====
Ride rollerCoaster = new Ride(10, "Roller Coaster", 4);
Show magicShow = new Show(20, "Magic Show", 3);
Toilet mainToilet = new Toilet(30, "Near Main Gate");
rollerCoaster.assignOperator(manager);
rollerCoaster.removeOperator();
manager.performInspection(rollerCoaster);
manager.performInspection(mainToilet);


// ===== Part 3: The waiting line =====
rollerCoaster.joinLine(visitorA);
rollerCoaster.joinLine(visitorB);
rollerCoaster.joinLine(visitorC);
rollerCoaster.displayWaitingLine();
rollerCoaster.serveNextVisitor();
rollerCoaster.displayWaitingLine();

// ===== Part 4: The visit history =====
rollerCoaster.recordServed(visitorA);
rollerCoaster.recordServed(visitorB);
rollerCoaster.recordServed(visitorC);
System.out.println("Has A visited? " + rollerCoaster.hasVisited(visitorA));
System.out.println("Has C visited? " + rollerCoaster.hasVisited(visitorC));
System.out.println("History count: " + rollerCoaster.historyCount());
rollerCoaster.displayHistoryByAge();
rollerCoaster.displayHistoryByNameAndTicket();


// ===== Part 5: Operating an attraction =====
rollerCoaster.assignOperator(manager);
rollerCoaster.joinLine(visitorB);
rollerCoaster.joinLine(visitorC);
rollerCoaster.runCycle();
rollerCoaster.runCycle();
magicShow.assignOperator(manager);
magicShow.runCycle();

// ===== Part 6: Managing the park =====
ThemePark park = new ThemePark();
park.registerAttraction(rollerCoaster);
park.registerAttraction(magicShow);
Attraction found = park.findById(10);
System.out.println("Found attraction: " + found.getName());
park.addVisitorToPark(visitorA);
park.addVisitorToPark(visitorB);
park.addVisitorToPark(visitorC);
System.out.println("Roller Coaster served seats: " + park.seatsServedByAttraction(rollerCoaster));
System.out.println("Magic Show served seats: " + park.seatsServedByAttraction(magicShow));
System.out.println("Distinct visitors in park: " + park.countDistinctVisitors());

// ===== Part 7: Backing up and restoring the park =====
park.backupToFile("park_backup.txt");

ThemePark restored = new ThemePark();
restored.restoreFromFile("park_backup.txt");

System.out.println("--- Comparison after restore ---");
for (Attraction a : park.getAttractionsSnapshot()) {
    Attraction b = restored.findById(a.getAttractionId());
    if (b != null) {
        System.out.println(a.getName() + ": waiting " + a.getWaitingLineSize()
                + " / restored " + b.getWaitingLineSize()
                + ", history " + a.historyCount()
                + " / restored " + b.historyCount());
    }
}

restored.restoreFromFile("missing_file.txt");

restored.restoreFromFile("park_backup.txt");

System.out.println("--- Comparison after restore ---");
for (Attraction a : park.getAttractionsSnapshot()) {
    Attraction b = restored.findById(a.getAttractionId());
    if (b != null) {
        System.out.println(a.getName() + ": waiting " + a.getWaitingLineSize()
                + " / restored " + b.getWaitingLineSize()
                + ", history " + a.historyCount()
                + " / restored " + b.historyCount());
    }
}

restored.restoreFromFile("missing_file.txt");

// ===== Part 8: Running the park concurrently =====
park.runAllAttractionsConcurrently(2);
    }
}
