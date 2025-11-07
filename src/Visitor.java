// src/Visitor.java
public class Visitor extends Person {
    private String ticketNumber;
    private boolean memberStatus;

    public Visitor() {
        super();
        this.ticketNumber = "T-0000";
        this.memberStatus = false;
    }

    public Visitor(String name, int age, String id, String ticketNumber, boolean memberStatus) {
        super(name, age, id);
        this.ticketNumber = ticketNumber;
        this.memberStatus = memberStatus;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public boolean isMemberStatus() {
        return memberStatus;
    }

    public void setTicketNumber(String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    public void setMemberStatus(boolean memberStatus) {
        this.memberStatus = memberStatus;
    }

    @Override
    public String toString() {
        return "Visitor: " + super.toString() + ", Ticket Number: " + ticketNumber + ", Member: " + memberStatus;
    }

    // New method for Part 6: toCsvString
    public String toCsvString() {
        return getName() + "," + getAge() + "," + getId() + "," + ticketNumber + "," + memberStatus;
    }

    // Static method for Part 7: fromCsvString
    public static Visitor fromCsvString(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length == 5) {
            try {
                String name = parts[0];
                int age = Integer.parseInt(parts[1]);
                String id = parts[2];
                String ticketNumber = parts[3];
                boolean memberStatus = Boolean.parseBoolean(parts[4]);
                return new Visitor(name, age, id, ticketNumber, memberStatus);
            } catch (NumberFormatException e) {
                System.err.println("Error parsing age/memberStatus from CSV: " + csvLine + " - " + e.getMessage());
                return null;
            }
        } else {
            System.err.println("Invalid CSV line format: " + csvLine);
            return null;
        }
    }
}