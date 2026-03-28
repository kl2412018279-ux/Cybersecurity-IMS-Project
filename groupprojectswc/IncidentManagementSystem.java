//Main class for Cybersecurity Incident Management System
//LinkedList for storing analysts (Phase 1)
//Queue for incident routing (Phase 2)
//Stack for incident resolution (Phase 3)
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class IncidentManagementSystem
{
    // Data structures as per project
    private LinkedList analystList;      // For Phase 1
    private Queue internalQueue;          // Queue 1: Internal Security Incidents
    private Queue externalQueue;          // Queue 2: External Threat Incidents
    private Queue criticalQueue;          // Queue 3: Critical Incident Response Team
    private Stack resolvedStack;          // For Phase 3
    
    // Counters for rubric (3 counters as requested)
    private int totalAnalysts;
    private int totalIncidents;
    private int totalResolved;
    
    // File name for data
    private final String DATA_FILE = "cyber_incidents.txt";
    
    // Constructor
    public IncidentManagementSystem()
    {
        analystList = new LinkedList();
        internalQueue = new Queue("QUEUE 1: Internal Security Incidents");
        externalQueue = new Queue("QUEUE 2: External Threat Incidents");
        criticalQueue = new Queue("QUEUE 3: Critical Incident Response Team");
        resolvedStack = new Stack();
        
        totalAnalysts = 0;
        totalIncidents = 0;
        totalResolved = 0;
    }
    
    // Main method
    public static void main(String[] args)
    {
        IncidentManagementSystem system = new IncidentManagementSystem();
        system.run();
    }
    
    // Run the system
    public void run()
    {
        printHeader();
        
        // PHASE 1: Data Modeling with LinkedList
        phase1_ReadData();
        
        // PHASE 2: Incident Routing with Queue
        phase2_AssignToQueues();
        
        // PHASE 3: Incident Resolution with Stack
        phase3_ProcessIncidents();
        
        // Display final summary with counters
        displayFinalSummary();
    }
    
    // Print header
    private void printHeader()
    {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("   CYBERSECURITY INCIDENT MANAGEMENT SYSTEM");
        System.out.println("   Data Structures (SWC3684/SWC3344)");
        System.out.println("   " + "=".repeat(70));
        System.out.println("\n📌 Based on Lecture Notes:");
        System.out.println("   • Chapter 4: Linked Lists");
        System.out.println("   • Chapter 5: Stacks (LIFO)");
        System.out.println("   • Chapter 6: Queues (FIFO)");
        System.out.println("=".repeat(70));
    }
    
    // PHASE 1: Read data from file and store in LinkedList
    private void phase1_ReadData()
    {
        System.out.println("\n📁 PHASE 1: DATA MODELING (LinkedList)");
        System.out.println("=".repeat(70));
        
        try
        {
            File file = new File(DATA_FILE);
            
            if(!file.exists())
            {
                System.out.println("⚠️  Data file not found. Creating sample data...");
                createSampleData();
                return;
            }
            
            Scanner scanner = new Scanner(file);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            
            int lineCount = 0;
            
            while(scanner.hasNextLine())
            {
                String line = scanner.nextLine().trim();
                if(line.isEmpty()) continue;
                
                // Parse line (format: analystId|analystName|expertise|incidentId|type|severity|date|hours|cost)
                String[] parts = line.split("\\|");
                
                if(parts.length >= 9)
                {
                    String analystId = parts[0].trim();
                    String analystName = parts[1].trim();
                    String expertise = parts[2].trim();
                    
                    // Find or create analyst
                    AnalystInfo analyst = findAnalyst(analystId);
                    
                    if(analyst == null)
                    {
                        analyst = new AnalystInfo(analystId, analystName, expertise);
                        analystList.addLast(analyst);
                        totalAnalysts++;
                    }
                    
                    // Create and add incident
                    String incidentId = parts[3].trim();
                    String incidentType = parts[4].trim();
                    int severity = Integer.parseInt(parts[5].trim());
                    LocalDate date = LocalDate.parse(parts[6].trim(), formatter);
                    int hours = Integer.parseInt(parts[7].trim());
                    double cost = Double.parseDouble(parts[8].trim());
                    
                    IncidentInfo incident = new IncidentInfo(incidentId, incidentType, 
                                                             severity, date, hours, cost);
                    analyst.addIncident(incident);
                    totalIncidents++;
                    lineCount++;
                }
            }
            
            scanner.close();
            System.out.println("✅ Successfully loaded " + totalIncidents + " incidents from " + lineCount + " lines");
            System.out.println("✅ Total analysts: " + totalAnalysts);
            
        }
        catch(FileNotFoundException e)
        {
            System.out.println("❌ Error: File not found. Creating sample data...");
            createSampleData();
        }
        catch(Exception e)
        {
            System.out.println("❌ Error reading file: " + e.getMessage());
            createSampleData();
        }
        
        // Display LinkedList contents
        analystList.displayAll();
        
        // Display all analysts with their incidents
        displayAllAnalysts();
        
        waitForEnter();
    }
    
    // Find analyst by ID (traversal as per lecture)
    private AnalystInfo findAnalyst(String analystId)
    {
        for(int i = 0; i < analystList.getSize(); i++)
        {
            AnalystInfo analyst = analystList.get(i);
            if(analyst != null && analyst.getAnalystId().equals(analystId))
            {
                return analyst;
            }
        }
        return null;
    }
    
    // Create sample data if file not found
    private void createSampleData()
    {
        System.out.println("\n📝 Creating sample data with 6 analysts and 14 incidents...");
        
        // Create analysts
        AnalystInfo a1 = new AnalystInfo("A001", "Nur Syafiqah", "Network Security");
        AnalystInfo a2 = new AnalystInfo("A002", "Ahmad Faiz", "Malware Analysis");
        AnalystInfo a3 = new AnalystInfo("A003", "Siti Aminah", "Digital Forensics");
        AnalystInfo a4 = new AnalystInfo("A004", "Mohd Rizal", "SIEM Monitoring");
        AnalystInfo a5 = new AnalystInfo("A005", "Lim Wei Jie", "Network Security");
        AnalystInfo a6 = new AnalystInfo("A006", "Sarah Tan", "Malware Analysis");
        
        // Add incidents to a1 (2 incidents - <=3)
        a1.addIncident(new IncidentInfo("INC001", "Phishing", 3, 
                       LocalDate.of(2026, 1, 10), 4, 15000));
        a1.addIncident(new IncidentInfo("INC002", "DDoS", 4, 
                       LocalDate.of(2026, 1, 12), 6, 25000));
        
        // Add incidents to a2 (4 incidents - >3)
        a2.addIncident(new IncidentInfo("INC003", "Ransomware", 5, 
                       LocalDate.of(2026, 1, 11), 8, 50000));
        a2.addIncident(new IncidentInfo("INC004", "Malware", 3, 
                       LocalDate.of(2026, 1, 13), 3, 12000));
        a2.addIncident(new IncidentInfo("INC005", "Ransomware", 4, 
                       LocalDate.of(2026, 1, 14), 7, 35000));
        a2.addIncident(new IncidentInfo("INC006", "Trojan", 3, 
                       LocalDate.of(2026, 1, 15), 5, 18000));
        
        // Add incidents to a3 (2 incidents - <=3)
        a3.addIncident(new IncidentInfo("INC007", "Data Breach", 4, 
                       LocalDate.of(2026, 1, 12), 10, 75000));
        a3.addIncident(new IncidentInfo("INC008", "Phishing", 2, 
                       LocalDate.of(2026, 1, 13), 2, 5000));
        
        // Add incidents to a4 (1 incident - <=3)
        a4.addIncident(new IncidentInfo("INC009", "DDoS", 3, 
                       LocalDate.of(2026, 1, 14), 5, 22000));
        
        // Add incidents to a5 (3 incidents - <=3)
        a5.addIncident(new IncidentInfo("INC010", "Malware", 4, 
                       LocalDate.of(2026, 1, 15), 6, 28000));
        a5.addIncident(new IncidentInfo("INC011", "Phishing", 2, 
                       LocalDate.of(2026, 1, 16), 3, 8000));
        a5.addIncident(new IncidentInfo("INC012", "DDoS", 3, 
                       LocalDate.of(2026, 1, 17), 4, 15000));
        
        // Add incidents to a6 (2 incidents - <=3)
        a6.addIncident(new IncidentInfo("INC013", "Ransomware", 5, 
                       LocalDate.of(2026, 1, 16), 12, 95000));
        a6.addIncident(new IncidentInfo("INC014", "Trojan", 3, 
                       LocalDate.of(2026, 1, 18), 4, 16000));
        
        // Add to linked list
        analystList.addLast(a1);
        analystList.addLast(a2);
        analystList.addLast(a3);
        analystList.addLast(a4);
        analystList.addLast(a5);
        analystList.addLast(a6);
        
        totalAnalysts = 6;
        totalIncidents = 14;
        
        System.out.println("✅ Sample data created successfully!");
    }
    
    // Display all analysts with their incidents
    private void displayAllAnalysts()
    {
        System.out.println("\n📋 DETAILED ANALYST INFORMATION");
        System.out.println("=".repeat(70));
        
        for(int i = 0; i < analystList.getSize(); i++)
        {
            AnalystInfo analyst = analystList.get(i);
            if(analyst != null)
            {
                analyst.displayAnalystInfo();
                analyst.displayIncidents();
            }
        }
    }
    
    // PHASE 2: Assign analysts to queues based on incident count
    private void phase2_AssignToQueues()
    {
        System.out.println("\n📊 PHASE 2: INCIDENT ROUTING (Queues - FIFO)");
        System.out.println("=".repeat(70));
        System.out.println("\nAssigning analysts based on incident count:");
        System.out.println("• ≤3 incidents → Alternate between Queue 1 & Queue 2");
        System.out.println("• >3 incidents → Queue 3 (Critical Response Team)");
        System.out.println("-".repeat(50));
        
        int queueSwitch = 0; // 0 for internal, 1 for external
        
        for(int i = 0; i < analystList.getSize(); i++)
        {
            AnalystInfo analyst = analystList.get(i);
            if(analyst == null) continue;
            
            int incidentCount = analyst.getIncidentCount();
            
            System.out.printf("Analyst: %-15s | Incidents: %d | ", 
                            analyst.getAnalystName(), incidentCount);
            
            if(incidentCount > 3)
            {
                criticalQueue.enqueue(analyst);
                System.out.println("→ QUEUE 3 (Critical)");
            }
            else
            {
                if(queueSwitch == 0)
                {
                    internalQueue.enqueue(analyst);
                    System.out.println("→ QUEUE 1 (Internal Security)");
                    queueSwitch = 1;
                }
                else
                {
                    externalQueue.enqueue(analyst);
                    System.out.println("→ QUEUE 2 (External Threat)");
                    queueSwitch = 0;
                }
            }
        }
        
        // Display queue status
        System.out.println("\n📊 QUEUE STATUS AFTER ASSIGNMENT:");
        internalQueue.displayQueue();
        externalQueue.displayQueue();
        criticalQueue.displayQueue();
        
        // Show 3 counters (as requested by madam)
        System.out.println("\n🔢 COUNTERS (as requested):");
        System.out.println("   Counter 1 (Internal Queue Enqueues): " + internalQueue.getEnqueueCounter());
        System.out.println("   Counter 2 (External Queue Enqueues): " + externalQueue.getEnqueueCounter());
        System.out.println("   Counter 3 (Critical Queue Enqueues): " + criticalQueue.getEnqueueCounter());
        
        waitForEnter();
    }
    
    // PHASE 3: Process incidents using Stack (LIFO)
    private void phase3_ProcessIncidents()
    {
        System.out.println("\n⚡ PHASE 3: INCIDENT RESOLUTION (Stack - LIFO)");
        System.out.println("=".repeat(70));
        System.out.println("\nProcessing in batches of 5 from each queue:");
        System.out.println("• First 5 from Internal Queue");
        System.out.println("• Then 5 from External Queue");
        System.out.println("• Then 5 from Critical Queue");
        System.out.println("• Repeat until all queues empty");
        System.out.println("-".repeat(50));
        
        int batchNumber = 1;
        
        while(!internalQueue.isEmpty() || !externalQueue.isEmpty() || !criticalQueue.isEmpty())
        {
            System.out.println("\n📦 BATCH #" + batchNumber);
            System.out.println("  " + "=".repeat(40));
            
            // Process 5 from internal
            internalQueue.processBatch(5, resolvedStack, batchNumber);
            
            // Process 5 from external
            externalQueue.processBatch(5, resolvedStack, batchNumber);
            
            // Process 5 from critical
            criticalQueue.processBatch(5, resolvedStack, batchNumber);
            
            batchNumber++;
            
            // Show stack after each batch
            System.out.println("\n  📍 Stack after batch " + (batchNumber-1) + ":");
            System.out.println("     Size: " + resolvedStack.getSize() + 
                             " | Pushes: " + resolvedStack.getPushCounter());
        }
        
        totalResolved = resolvedStack.getSize();
        
        System.out.println("\n✅ All incidents processed!");
        System.out.println("   Total resolved: " + totalResolved);
        
        // Display resolved stack
        resolvedStack.displayStack();
        resolvedStack.displayResolvedDetails();
        
        waitForEnter();
    }
    
    // Display final summary with all counters
    // Display final summary with all counters
private void displayFinalSummary()
{
    System.out.println("\n" + "=".repeat(70));
    System.out.println("              FINAL SUMMARY REPORT");
    System.out.println("=".repeat(70));
    
    System.out.println("\n📊 DATA STRUCTURES USED (Based on Lecture Notes):");
    System.out.println("   1. LINKED LIST (Chapter 4) - Store analysts");
    System.out.println("      • Head points to: " + 
                      (analystList.getSize() > 0 ? analystList.get(0).getAnalystName() : "null"));
    System.out.println("      • Size: " + analystList.getSize());
    System.out.println("      • Add counter: " + analystList.getAddCounter());
    System.out.println("      • Remove counter: " + analystList.getRemoveCounter());
    
    System.out.println("\n   2. QUEUES (Chapter 6) - FIFO Routing");
    System.out.println("      • Internal Queue: " + internalQueue.getSize() + 
                      " (Enqueues: " + internalQueue.getEnqueueCounter() + 
                      ", Dequeues: " + internalQueue.getDequeueCounter() + ")");
    System.out.println("      • External Queue: " + externalQueue.getSize() + 
                      " (Enqueues: " + externalQueue.getEnqueueCounter() + 
                      ", Dequeues: " + externalQueue.getDequeueCounter() + ")");
    System.out.println("      • Critical Queue: " + criticalQueue.getSize() + 
                      " (Enqueues: " + criticalQueue.getEnqueueCounter() + 
                      ", Dequeues: " + criticalQueue.getDequeueCounter() + ")");
    
    System.out.println("\n   3. STACK (Chapter 5) - LIFO Resolution Tracking");
    System.out.println("      • Size: " + resolvedStack.getSize());
    System.out.println("      • Pushes: " + resolvedStack.getPushCounter());
    System.out.println("      • Pops: " + resolvedStack.getPopCounter());
    
    System.out.println("\n📋 MASTER COUNTER TABLE (As Requested):");
    System.out.println("+--------------------------------------+------------+");
    System.out.println("| Counter Description                  | Value      |");
    System.out.println("+--------------------------------------+------------+");
    System.out.printf("| %-36s | %10d |\n", "Total Analysts", totalAnalysts);
    System.out.printf("| %-36s | %10d |\n", "Total Incidents", totalIncidents);
    System.out.printf("| %-36s | %10d |\n", "Total Resolved", totalResolved);
    System.out.printf("| %-36s | %10d |\n", "LinkedList Add Counter", analystList.getAddCounter());
    System.out.printf("| %-36s | %10d |\n", "LinkedList Remove Counter", analystList.getRemoveCounter());
    System.out.printf("| %-36s | %10d |\n", "Internal Queue Enqueue Counter", internalQueue.getEnqueueCounter());
    System.out.printf("| %-36s | %10d |\n", "Internal Queue Dequeue Counter", internalQueue.getDequeueCounter());
    System.out.printf("| %-36s | %10d |\n", "External Queue Enqueue Counter", externalQueue.getEnqueueCounter());
    System.out.printf("| %-36s | %10d |\n", "External Queue Dequeue Counter", externalQueue.getDequeueCounter());
    System.out.printf("| %-36s | %10d |\n", "Critical Queue Enqueue Counter", criticalQueue.getEnqueueCounter());
    System.out.printf("| %-36s | %10d |\n", "Critical Queue Dequeue Counter", criticalQueue.getDequeueCounter());
    System.out.printf("| %-36s | %10d |\n", "Stack Push Counter", resolvedStack.getPushCounter());
    System.out.printf("| %-36s | %10d |\n", "Stack Pop Counter", resolvedStack.getPopCounter());
    System.out.println("+--------------------------------------+------------+");
    
    System.out.println("\n" + "=".repeat(70));
    System.out.println("   PROGRAM COMPLETED SUCCESSFULLY!");
    System.out.println("=".repeat(70));
}
    
    // Helper to wait for Enter key
    private void waitForEnter()
    {
        System.out.println("\nPress Enter to continue...");
        try
        {
            System.in.read();
        }
        catch(IOException e)
        {
            // Ignore
        }
    }
}
