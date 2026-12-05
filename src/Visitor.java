public class Visitor implements Comparable<Visitor> {

    private int visitorId;
    private String name;
    private int age;
    private String ticketType;


    public Visitor(int visitorId, String name, int age, String ticketType) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }
        this.visitorId = visitorId;
        this.name = name;
        this.age = age;
        this.ticketType = ticketType;
    }

    public int getVisitorId() { return visitorId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getTicketType() { return ticketType; }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Visitor other = (Visitor) o;
        return this.visitorId == other.visitorId;
    }

    @Override
    public int hashCode() {
       
        return visitorId;
    }
    
    @Override
    public int compareTo(Visitor other) {
        return this.age - other.age;
    }
    
    @Override
    public String toString() {
        return "Visitor{ID=" + visitorId + ", Name=" + name + ", Age=" + age + ", Ticket=" + ticketType + "}";
    }
}

