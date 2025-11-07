// src/AssignmentTwo.java
public class AssignmentTwo {

    public static void main(String[] args) {
        System.out.println("Starting Theme Park Management System...");
        AssignmentTwo app = new AssignmentTwo();

        // Uncomment the parts you want to run for testing
        app.partThree();
        app.partFourA();
        app.partFourB();
        app.partFive();
        app.partSix(); // Run Part 6 first to create the file for Part 7
        app.partSeven();
    }

    public void partThree() {
        System.out.println("\n--- Running Part 3: Waiting Line ---");

        Ride rollerCoaster = new Ride("Roller Coaster", 120.0, 4, null);

        System.out.println("\nAdding visitors to the queue:");
        Visitor v1 = new Visitor("Alice", 25, "P001", "T101", true);
        Visitor v2 = new Visitor("Bob", 30, "P002", "T102", false);
        Visitor v3 = new Visitor("Charlie", 20, "P003", "T103", true);
        Visitor v4 = new Visitor("Diana", 35, "P004", "T104", false);
        Visitor v5 = new Visitor("Eve", 18, "P005", "T105", true);
        Visitor v6 = new Visitor("Frank", 40, "P006", "T106", false);

        rollerCoaster.addVisitorToQueue(v1);
        rollerCoaster.addVisitorToQueue(v2);
        rollerCoaster.addVisitorToQueue(v3);
        rollerCoaster.addVisitorToQueue(v4);
        rollerCoaster.addVisitorToQueue(v5);
        rollerCoaster.addVisitorToQueue(v6);

        rollerCoaster.printQueue();

        System.out.println("\nRemoving visitors from the queue:");
        rollerCoaster.removeVisitorFromQueue();
        rollerCoaster.removeVisitorFromQueue();

        rollerCoaster.printQueue();

        rollerCoaster.removeVisitorFromQueue();
        rollerCoaster.removeVisitorFromQueue();
        rollerCoaster.removeVisitorFromQueue();
        rollerCoaster.removeVisitorFromQueue();
        rollerCoaster.removeVisitorFromQueue(); // Try to remove from an empty queue
        rollerCoaster.printQueue(); // Should be empty
    }

    public void partFourA() {
        System.out.println("\n--- Running Part 4A: Ride History ---");

        Ride carousel = new Ride("Carousel", 90.0, 10, null);

        Visitor v1 = new Visitor("Grace", 10, "P007", "T201", true);
        Visitor v2 = new Visitor("Harry", 12, "P008", "T202", false);
        Visitor v3 = new Visitor("Ivy", 8, "P009", "T203", true);
        Visitor v4 = new Visitor("Jack", 15, "P010", "T204", false);
        Visitor v5 = new Visitor("Karen", 9, "P011", "T205", true);
        Visitor v_not_in_history = new Visitor("Liam", 11, "P012", "T206", false);

        System.out.println("\nAdding visitors to ride history:");
        carousel.addVisitorToHistory(v1);
        carousel.addVisitorToHistory(v2);
        carousel.addVisitorToHistory(v3);
        carousel.addVisitorToHistory(v4);
        carousel.addVisitorToHistory(v5);

        System.out.println("\nChecking for visitors in history:");
        carousel.checkVisitorFromHistory(v3);
        carousel.checkVisitorFromHistory(v_not_in_history);

        carousel.numberOfVisitors();
        carousel.printRideHistory();
    }

    public void partFourB() {
        System.out.println("\n--- Running Part 4B: Sorting Ride History ---");

        Ride spinningTeacups = new Ride("Spinning Teacups", 80.0, 6, null);

        System.out.println("Adding visitors to ride history (unsorted):");
        spinningTeacups.addVisitorToHistory(new Visitor("Zoe", 22, "P013", "T301", false));
        spinningTeacups.addVisitorToHistory(new Visitor("Adam", 25, "P014", "T302", true));
        spinningTeacups.addVisitorToHistory(new Visitor("Charlie", 30, "P015", "T303", false));
        spinningTeacups.addVisitorToHistory(new Visitor("Adam", 20, "P016", "T304", true));
        spinningTeacups.addVisitorToHistory(new Visitor("Betty", 28, "P017", "T305", false));

        System.out.println("\nRide history BEFORE sorting:");
        spinningTeacups.printRideHistory();

        System.out.println("\nSorting ride history...");
        spinningTeacups.sortRideHistory(new VisitorComparator());

        System.out.println("\nRide history AFTER sorting:");
        spinningTeacups.printRideHistory();
    }

    public void partFive() {
        System.out.println("\n--- Running Part 5: Run a Ride Cycle ---");

        Employee operator = new Employee("Olivia", 32, "P018", "EMP-101", "Ride Operator");
        Ride ghostTrain = new Ride("Ghost Train", 100.0, 3, operator);

        System.out.println("\nAdding visitors to the queue for Ghost Train:");
        ghostTrain.addVisitorToQueue(new Visitor("Paul", 28, "P019", "T401", false));
        ghostTrain.addVisitorToQueue(new Visitor("Quinn", 21, "P020", "T402", true));
        ghostTrain.addVisitorToQueue(new Visitor("Rachel", 19, "P021", "T403", false));
        ghostTrain.addVisitorToQueue(new Visitor("Sam", 35, "P022", "T404", true));
        ghostTrain.addVisitorToQueue(new Visitor("Tina", 27, "P023", "T405", false));
        ghostTrain.addVisitorToQueue(new Visitor("Uma", 24, "P024", "T406", true));
        ghostTrain.addVisitorToQueue(new Visitor("Victor", 31, "P025", "T407", false));
        ghostTrain.addVisitorToQueue(new Visitor("Wendy", 29, "P026", "T408", true));
        ghostTrain.addVisitorToQueue(new Visitor("Xavier", 26, "P027", "T409", false));
        ghostTrain.addVisitorToQueue(new Visitor("Yara", 23, "P028", "T410", true));

        System.out.println("\nInitial Queue for Ghost Train:");
        ghostTrain.printQueue();

        // Test cases for runOneCycle() failures:
        // Ride rideWithoutOperator = new Ride("Broken Ride", 100.0, 5, null);
        // rideWithoutOperator.addVisitorToQueue(new Visitor("Test", 20, "Ptest", "Ttest", false));
        // rideWithoutOperator.runOneCycle(); // Should fail due to no operator

        // Ride rideWithEmptyQueue = new Ride("Empty Ride", 100.0, 5, operator);
        // rideWithEmptyQueue.runOneCycle(); // Should fail due to empty queue

        System.out.println("\nRunning the first cycle for Ghost Train:");
        ghostTrain.runOneCycle();

        System.out.println("\nQueue for Ghost Train after first cycle:");
        ghostTrain.printQueue();
        System.out.println("\nRide History for Ghost Train after first cycle:");
        ghostTrain.printRideHistory();

        System.out.println("\nRunning the second cycle for Ghost Train:");
        ghostTrain.runOneCycle();
        System.out.println("\nQueue for Ghost Train after second cycle:");
        ghostTrain.printQueue();
        System.out.println("\nRide History for Ghost Train after second cycle:");
        ghostTrain.printRideHistory();
        System.out.println("Total cycles run: " + ghostTrain.getNumOfCycles());
    }

    public void partSix() {
        System.out.println("\n--- Running Part 6: Writing to a File ---");

        Ride waterSlide = new Ride("Water Slide", 110.0, 1, null);

        System.out.println("Adding visitors to Water Slide history for export:");
        waterSlide.addVisitorToHistory(new Visitor("Zara", 16, "P029", "T501", true));
        waterSlide.addVisitorToHistory(new Visitor("Alex", 17, "P030", "T502", false));
        waterSlide.addVisitorToHistory(new Visitor("Beth", 15, "P031", "T503", true));
        waterSlide.addVisitorToHistory(new Visitor("Caleb", 18, "P032", "T504", false));
        waterSlide.addVisitorToHistory(new Visitor("Daisy", 14, "P033", "T505", true));
        waterSlide.addVisitorToHistory(new Visitor("Ethan", 19, "P034", "T506", false));

        String filename = "waterslide_history.csv";
        waterSlide.exportRideHistory(filename);

        System.out.println("Please check your project directory for '" + filename + "' file.");
    }

    public void partSeven() {
        System.out.println("\n--- Running Part 7: Reading from a File ---");

        Ride newlyImportedRide = new Ride("Imported Ride History", 95.0, 2, null);

        System.out.println("Initial state of 'Imported Ride History':");
        newlyImportedRide.numberOfVisitors();
        newlyImportedRide.printRideHistory();

        String filename = "waterslide_history.csv";
        newlyImportedRide.importRideHistory(filename);

        System.out.println("\nAfter import, 'Imported Ride History' now has:");
        newlyImportedRide.numberOfVisitors();
        newlyImportedRide.printRideHistory();
    }
}