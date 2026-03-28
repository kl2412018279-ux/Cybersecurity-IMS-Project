
public class Stack
{
    // Using linked list as underlying structure
    private Node top;      // Top of stack
    private int size;
    
    // Counters for rubric
    private int pushCounter;
    private int popCounter;
    
    // Constructor
    public Stack()
    {
        top = null;
        size = 0;
        pushCounter = 0;
        popCounter = 0;
    }
    
    // Check if empty
    public boolean isEmpty()
    {
        return size == 0;
    }
    
    // Get size
    public int getSize() { return size; }
    public int getPushCounter() { return pushCounter; }
    public int getPopCounter() { return popCounter; }
    
    /**
     * Push operation - add to top
     * As per lecture: push(o) inserts object o at the top
     */
    public void push(AnalystInfo data)
    {
        // New node points to current top
        Node newNode = new Node(data, top);
        
        // Update top to new node
        top = newNode;
        
        size++;
        pushCounter++;
    }
    
    /**
     * Pop operation - remove from top
     * As per lecture: pop() returns and removes top object
     */
    public AnalystInfo pop()
    {
        if(isEmpty())
        {
            return null;
        }
        
        AnalystInfo data = top.getData();
        
        // Move top to next node
        top = top.getNext();
        
        size--;
        popCounter++;
        
        return data;
    }
    
    /**
     * Peek operation - view top without removing
     * As per lecture: peek() returns top element
     */
    public AnalystInfo peek()
    {
        if(isEmpty())
        {
            return null;
        }
        
        return top.getData();
    }
    
    /**
     * Display stack contents (from top to bottom)
     * Following lecture example of stack state
     */
    public void displayStack()
    {
        System.out.println("\n=== RESOLVED INCIDENTS STACK (LIFO) ===");
        System.out.println("Size: " + size + " | Pushes: " + pushCounter + 
                          " | Pops: " + popCounter);
        
        if(isEmpty())
        {
            System.out.println("Stack is empty.");
            return;
        }
        
        System.out.println("\nTOP → Bottom");
        System.out.println("+------------+------------------+------------------------+----------------+");
        System.out.println("| Analyst ID | Name             | Expertise Area         | Total Cost(RM) |");
        System.out.println("+------------+------------------+------------------------+----------------+");
        
        // Need to traverse and store to display in order
        // Create a temporary stack to preserve order
        java.util.ArrayList<AnalystInfo> tempList = new java.util.ArrayList<>();
        
        Node current = top;
        while(current != null)
        {
            tempList.add(current.getData());
            current = current.getNext();
        }
        
        // Display from top to bottom
        for(int i = 0; i < tempList.size(); i++)
        {
            AnalystInfo analyst = tempList.get(i);
            String topMarker = (i == 0) ? "→ TOP " : "      ";
            System.out.printf("%s| %-10s | %-16s | %-22s | RM%-12.2f |\n",
                topMarker,
                analyst.getAnalystId(),
                analyst.getAnalystName(),
                analyst.getExpertiseArea(),
                analyst.getTotalImpactCost());
        }
        System.out.println("+------------+------------------+------------------------+----------------+");
    }
    
    /**
     * Display resolved analysts with their incidents
     */
    public void displayResolvedDetails()
    {
        if(isEmpty())
        {
            System.out.println("\nNo resolved incidents yet.");
            return;
        }
        
        System.out.println("\n📋 DETAILED RESOLVED INCIDENTS (LIFO Order)");
        System.out.println("=".repeat(80));
        
        // Create a temporary stack to traverse without losing data
        java.util.ArrayList<AnalystInfo> tempList = new java.util.ArrayList<>();
        
        Node current = top;
        while(current != null)
        {
            tempList.add(current.getData());
            current = current.getNext();
        }
        
        // Display from top (most recent) to bottom
        for(int i = 0; i < tempList.size(); i++)
        {
            AnalystInfo analyst = tempList.get(i);
            System.out.println("\n🔹 RESOLVED #" + (i+1) + (i==0 ? " (MOST RECENT)" : ""));
            System.out.println("   Analyst: " + analyst.getAnalystName() + " (" + analyst.getAnalystId() + ")");
            System.out.println("   Expertise: " + analyst.getExpertiseArea());
            System.out.println("   Incidents resolved: " + analyst.getIncidentCount());
            System.out.println("   Total impact cost saved: RM" + analyst.getTotalImpactCost());
            
            // Show incidents handled
            analyst.displayIncidents();
            System.out.println("   " + "-".repeat(50));
        }
    }
}
