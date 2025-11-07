// src/Ride.java
import java.util.Queue;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.Collections;
import java.util.Comparator;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileNotFoundException;

public class Ride implements RideInterface {
    private String rideName;
    private double minHeightRequirement;
    private int maxRidersPerCycle;
    private Employee currentOperator;
    private int numOfCycles;

    private Queue<Visitor> waitingLine;
    private LinkedList<Visitor> rideHistory;

    public Ride() {
        this.rideName = "Generic Ride";
        this.minHeightRequirement = 0.0;
        this.maxRidersPerCycle = 1;
        this.currentOperator = null;
        this.numOfCycles = 0;
        this.waitingLine = new LinkedList<>();
        this.rideHistory = new LinkedList<>();
    }

    public Ride(String rideName, double minHeightRequirement, int maxRidersPerCycle, Employee currentOperator) {
        this.rideName = rideName;
        this.minHeightRequirement = minHeightRequirement;
        this.maxRidersPerCycle = maxRidersPerCycle;
        this.currentOperator = currentOperator;
        this.numOfCycles = 0;
        this.waitingLine = new LinkedList<>();
        this.rideHistory = new LinkedList<>();
    }

    // Getters
    public String getRideName() {
        return rideName;
    }

    public double getMinHeightRequirement() {
        return minHeightRequirement;
    }

    public int getMaxRidersPerCycle() {
        return maxRidersPerCycle;
    }

    public Employee getCurrentOperator() {
        return currentOperator;
    }

    public int getNumOfCycles() {
        return numOfCycles;
    }

    // Setters
    public void setRideName(String rideName) {
        this.rideName = rideName;
    }

    public void setMinHeightRequirement(double minHeightRequirement) {
        this.minHeightRequirement = minHeightRequirement;
    }

    public void setMaxRidersPerCycle(int maxRidersPerCycle) {
        this.maxRidersPerCycle = maxRidersPerCycle;
    }

    public void setCurrentOperator(Employee currentOperator) {
        this.currentOperator = currentOperator;
    }

    @Override
    public String toString() {
        String operatorInfo = (currentOperator != null) ? currentOperator.getName() + " (" + currentOperator.getPosition() + ")" : "None";
        return "Ride: " + rideName +
                ", Min Height: " + minHeightRequirement + "cm" +
                ", Max Riders: " + maxRidersPerCycle +
                ", Operator: " + operatorInfo;
    }

    // --- Implementations of RideInterface methods ---

    @Override
    public void addVisitorToQueue(Visitor visitor) {
        if (visitor != null) {
            waitingLine.add(visitor);
            System.out.println(visitor.getName() + " has joined the waiting line for " + this.rideName + ".");
        } else {
            System.out.println("Cannot add a null visitor to the queue for " + this.rideName + ".");
        }
    }

    @Override
    public Visitor removeVisitorFromQueue() {
        if (!waitingLine.isEmpty()) {
            Visitor removedVisitor = waitingLine.poll();
            System.out.println(removedVisitor.getName() + " has been removed from the waiting line for " + this.rideName + ".");
            return removedVisitor;
        } else {
            System.out.println("The waiting line for " + this.rideName + " is empty. No visitor to remove.");
            return null;
        }
    }

    @Override
    public void printQueue() {
        System.out.println("\n--- Current Waiting Line for " + this.rideName + " (Count: " + waitingLine.size() + ") ---");
        if (waitingLine.isEmpty()) {
            System.out.println("No visitors currently in the waiting line.");
        } else {
            int i = 0;
            for (Visitor visitor : waitingLine) {
                System.out.println((i++) + ": " + visitor.getName() + " (Ticket: " + visitor.getTicketNumber() + ")");
            }
        }
        System.out.println("----------------------------------------");
    }

    @Override
    public void addVisitorToHistory(Visitor visitor) {
        if (visitor != null) {
            rideHistory.add(visitor);
            System.out.println(visitor.getName() + " has been added to the ride history for " + this.rideName + ".");
        } else {
            System.out.println("Cannot add a null visitor to the ride history for " + this.rideName + ".");
        }
    }

    @Override
    public boolean checkVisitorFromHistory(Visitor visitor) {
        if (visitor == null) {
            System.out.println("Cannot check for a null visitor in the ride history for " + this.rideName + ".");
            return false;
        }
        boolean found = rideHistory.contains(visitor);
        if (found) {
            System.out.println(visitor.getName() + " IS in the ride history for " + this.rideName + ".");
        } else {
            System.out.println(visitor.getName() + " IS NOT in the ride history for " + this.rideName + ".");
        }
        return found;
    }

    @Override
    public int numberOfVisitors() {
        int count = rideHistory.size();
        System.out.println("There are " + count + " visitors in the ride history for " + this.rideName + ".");
        return count;
    }

    @Override
    public void printRideHistory() {
        System.out.println("\n--- Ride History for " + this.rideName + " (Count: " + rideHistory.size() + ") ---");
        if (rideHistory.isEmpty()) {
            System.out.println("No visitors have taken this ride yet.");
        } else {
            Iterator<Visitor> iterator = rideHistory.iterator();
            int i = 0;
            while (iterator.hasNext()) {
                Visitor visitor = iterator.next();
                System.out.println((i++) + ": " + visitor.getName() + " (Ticket: " + visitor.getTicketNumber() + ")");
            }
        }
        System.out.println("----------------------------------------");
    }

    // New method for Part 4B: Sorting Ride History
    public void sortRideHistory(Comparator<Visitor> comparator) {
        if (rideHistory.isEmpty()) {
            System.out.println("Ride history for " + this.rideName + " is empty, nothing to sort.");
            return;
        }
        Collections.sort(this.rideHistory, comparator);
        System.out.println("Ride history for " + this.rideName + " has been sorted using the provided comparator.");
    }


    @Override
    public void runOneCycle() {
        System.out.println("\nAttempting to run one cycle for " + this.rideName + "...");

        // Check 1: If no ride operator is assigned
        if (this.currentOperator == null) {
            System.out.println("ERROR: Cannot run " + this.rideName + ". No ride operator is assigned.");
            return;
        }

        // Check 2: If there are no waiting visitors in the queue
        if (waitingLine.isEmpty()) {
            System.out.println("ERROR: Cannot run " + this.rideName + ". No visitors in the waiting line.");
            return;
        }

        System.out.println(this.rideName + " is starting a new cycle with operator " + this.currentOperator.getName() + ".");

        int ridersTaken = 0;
        // Take visitors from the queue (up to maxRidersPerCycle) and add them to history
        while (!waitingLine.isEmpty() && ridersTaken < maxRidersPerCycle) {
            Visitor visitor = waitingLine.poll(); // Remove from queue
            if (visitor != null) {
                rideHistory.add(visitor); // Add to history
                System.out.println("- " + visitor.getName() + " has taken the ride and is added to history.");
                ridersTaken++;
            }
        }

        if (ridersTaken > 0) {
            this.numOfCycles++; // Increment cycle count if visitors actually rode
            System.out.println(this.rideName + " completed cycle #" + this.numOfCycles + " with " + ridersTaken + " visitors.");
        } else {
            System.out.println("No visitors were able to take " + this.rideName + " in this cycle (perhaps queue was empty initially).");
        }
    }

    // New method for Part 6: exportRideHistory
    public void exportRideHistory(String filename) {
        System.out.println("\nAttempting to export ride history for " + this.rideName + " to " + filename + "...");
        if (rideHistory.isEmpty()) {
            System.out.println("Ride history for " + this.rideName + " is empty. Nothing to export.");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Visitor visitor : rideHistory) {
                writer.write(visitor.toCsvString());
                writer.newLine();
            }
            System.out.println("Successfully exported " + rideHistory.size() + " visitors from " + this.rideName + " history to " + filename + ".");
        } catch (IOException e) {
            System.err.println("ERROR: Could not write ride history to file " + filename + ". " + e.getMessage());
        }
    }

    // New method for Part 7: importRideHistory
    public void importRideHistory(String filename) {
        System.out.println("\nAttempting to import ride history for " + this.rideName + " from " + filename + "...");
        int importedCount = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                Visitor visitor = Visitor.fromCsvString(line);
                if (visitor != null) {
                    this.rideHistory.add(visitor);
                    importedCount++;
                } else {
                    System.err.println("Skipping malformed line during import: " + line);
                }
            }
            System.out.println("Successfully imported " + importedCount + " visitors to " + this.rideName + " history from " + filename + ".");
        } catch (FileNotFoundException e) {
            System.err.println("ERROR: File not found: " + filename + ". Please ensure the file exists and the path is correct.");
        } catch (IOException e) {
            System.err.println("ERROR: Could not read ride history from file " + filename + ". " + e.getMessage());
        }
    }
}