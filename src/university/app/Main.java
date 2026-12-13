package university.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import university.capability.Billable;
import university.capability.Clearable;
import university.capability.Enrollable;
import university.capability.Recordable;
import university.capability.SpecialUpdatable;
import university.model.ExchangeStudent;
import university.model.ExternalAuditor;
import university.model.GraduateStudent;
import university.model.Person;
import university.model.RegularUndergrad;
import university.model.TeachingAssistant;
import university.util.ConsoleInput;

public class Main {
    private static final List<Person> database = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static final ConsoleInput input = new ConsoleInput(scanner);

    public static void main(String[] args) {
        database.add(new RegularUndergrad("2026-001", "Maria Santos", "BS Information Technology"));
        database.add(new GraduateStudent("2026-002", "Juan Dela Cruz", "AI in Distributed Systems"));
        database.add(new ExchangeStudent("2026-003", "Kenji Takahashi", "Tokyo Tech", "ACTIVE"));
        database.add(new TeachingAssistant("2026-004", "Elena Reyes", "CS101 - Intro to Programming"));
        database.add(new ExternalAuditor("2026-005", "Carlos Mendoza", "Department of Science and Tech"));

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": listRecords(); break;
                case "2": registerPerson(); break;
                case "3": enrollCourse(); break;
                case "4": assessTuition(); break;
                case "5": processPayment(); break;
                case "6": viewRecordAndClearance(); break;
                case "7": specialUpdate(); break;
                case "0":
                    running = false;
                    System.out.println("Shutting down University Legacy System...");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=======================================================");
        System.out.println("   UNIVERSITY ENROLLMENT & BILLING SYSTEM (LEGACY v1)  ");
        System.out.println("=======================================================");
        System.out.println("1. List All Registered Records");
        System.out.println("2. Register New Person");
        System.out.println("3. Enroll Course");
        System.out.println("4. Assess Tuition / Billing & Apply Grant");
        System.out.println("5. Process Payment");
        System.out.println("6. View Official Record & Check Clearance");
        System.out.println("7. Special Administrative Update");
        System.out.println("0. Exit System");
        System.out.print("Select option: ");
    }

    // ----- option 1 -----
    private static void listRecords() {
        for (int i = 0; i < database.size(); i++) {
            System.out.println(i + ": " + database.get(i).toListingLine());
        }
    }

    // ----- option 2 -----
    private static void registerPerson() {
        System.out.print("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor): ");
        String type = scanner.nextLine();
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();

        Person newPerson;
        switch (type) {
            case "1":
                System.out.print("Enter Degree Program: ");
                newPerson = new RegularUndergrad(id, name, scanner.nextLine());
                break;
            case "2":
                System.out.print("Enter Thesis Topic: ");
                newPerson = new GraduateStudent(id, name, scanner.nextLine());
                break;
            case "3":
                System.out.print("Enter Home University: ");
                String uni = scanner.nextLine();
                System.out.print("Enter Visa Status (ACTIVE/EXPIRED): ");
                newPerson = new ExchangeStudent(id, name, uni, scanner.nextLine());
                break;
            case "4":
                System.out.print("Enter Assigned Course to Assist: ");
                newPerson = new TeachingAssistant(id, name, scanner.nextLine());
                break;
            case "5":
                System.out.print("Enter External Organization: ");
                newPerson = new ExternalAuditor(id, name, scanner.nextLine());
                break;
            default:
                System.out.println("[ERROR] Unknown type.");
                return;
        }
        newPerson.registerToSystem();
        database.add(newPerson);
    }

    // ----- option 3 -----
    private static void enrollCourse() {
        Person person = selectPerson();
        if (person instanceof Enrollable enrollable) {
            System.out.print("Course Code (e.g., IT202): ");
            String code = scanner.nextLine();
            System.out.print("Units: ");
            int units = input.readInt();
            if (units <= 0) {
                System.out.println("[ERROR] Units must be greater than 0.");
                return;
            }
            enrollable.enrollCourse(code, units);
        }
    }

    // ----- option 4 -----
    private static void assessTuition() {
        Person person = selectPerson();
        if (person instanceof Billable billable) {
            double initialDue = billable.calculateTuitionOrStipend();
            System.out.println("[ASSESSMENT] Initial Computed Amount: PHP " + initialDue);
            System.out.print("Apply Grant/Discount? (y/n): ");
            if (scanner.nextLine().equalsIgnoreCase("y")) {
                System.out.print(billable.getGrantPrompt());
                double val = input.readDouble();
                if (val < 0) {
                    System.out.println("[ERROR] Grant/discount cannot be negative.");
                    return;
                }
                billable.applyScholarshipOrGrant(val);
                System.out.println("[ASSESSMENT] Updated Amount: PHP " + billable.calculateTuitionOrStipend());
            }
        }
    }

    // ----- option 5 -----
    private static void processPayment() {
        Person person = selectPerson();
        if (person instanceof Billable billable) {
            System.out.print("Enter Payment Amount (PHP): ");
            double amt = input.readDouble();
            billable.processPayment(amt);
        }
    }

    // ----- option 6 -----
    private static void viewRecordAndClearance() {
        Person person = selectPerson();
        if (person instanceof Recordable recordable) {
            recordable.issueTranscriptOrRecord();
        }
        if (person instanceof Clearable clearable) {
            clearable.approveClearance();
        }
    }

    // ----- option 7 -----
    private static void specialUpdate() {
        System.out.print("Enter Record Index to modify special attribute: ");
        int idx = input.readInt();
        if (idx < 0 || idx >= database.size()) {
            System.out.println("[ERROR] Invalid index.");
            return;
        }
        Person target = database.get(idx);

        System.out.println("1. Update Thesis Topic (Grad Only)");
        System.out.println("2. Update Visa Status (Exchange Only)");
        System.out.println("3. Update Stipend Amount (TA Only)");
        String sub = scanner.nextLine();

        if (target instanceof SpecialUpdatable updatable && updatable.getSpecialOption().equals(sub)) {
            System.out.print(updatable.getSpecialPrompt());
            try {
                updatable.applySpecialUpdate(scanner.nextLine());
                System.out.println("Updated successfully.");
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        } else {
            System.out.println("[ERROR] Option " + sub + " does not apply to " + target.getFullName() + ".");
        }
    }

    /** Asks for a record number. Returns null (and prints an error) if it is out of range. */
    private static Person selectPerson() {
        System.out.print("Enter Record Index (0 to " + (database.size() - 1) + "): ");
        int idx = input.readInt();
        if (idx < 0 || idx >= database.size()) {
            System.out.println("[ERROR] Invalid index.");
            return null;
        }
        return database.get(idx);
    }

}