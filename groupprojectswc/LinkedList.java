
public class LinkedList
{
    // Head reference - stores address of first node (as per lecture)
    private Node head;
    
    // Additional reference for last node (for efficient add at end)
    private Node tail;
    
    // Counter for number of nodes (for rubric)
    private int size;
    private int addCounter;      // Counter for add operations
    private int removeCounter;   // Counter for remove operations
    
    // Constructor - empty list
    public LinkedList()
    {
        head = null;
        tail = null;
        size = 0;
        addCounter = 0;
        removeCounter = 0;
    }
    
    // Check if list is empty
    public boolean isEmpty()
    {
        return head == null;
    }
    
    // Get size
    public int getSize() { return size; }
    public int getAddCounter() { return addCounter; }
    public int getRemoveCounter() { return removeCounter; }
    
    /**
     * Add a new node at the beginning (addFirst as in lecture)
     * As shown in slide: Insert as first element
     */
    public void addFirst(AnalystInfo data)
    {
        // Create new node
        Node newNode = new Node(data);
        
        // Case 1: If list is empty
        if(isEmpty())
        {
            head = newNode;
            tail = newNode;
        }
        else
        {
            // New node points to current head
            newNode.setNext(head);
            // Head now points to new node
            head = newNode;
        }
        
        size++;
        addCounter++;
    }
    
    /**
     * Add a new node at the end (addLast as in lecture)
     * As shown in slide: Building a linked list forward
     */
    public void addLast(AnalystInfo data)
    {
        Node newNode = new Node(data);
        
        // If list is empty
        if(isEmpty())
        {
            head = newNode;
            tail = newNode;
        }
        else
        {
            // Make last node point to new node
            tail.setNext(newNode);
            // Update tail to new node
            tail = newNode;
        }
        
        size++;
        addCounter++;
    }
    
    /**
     * Remove first node (as shown in lecture)
     * As per slide: q = p.link; p.link = q.link;
     */
    public AnalystInfo removeFirst()
    {
        if(isEmpty())
        {
            return null;
        }
        
        AnalystInfo data = head.getData();
        
        // Move head to next node
        head = head.getNext();
        
        // If list becomes empty, tail should also be null
        if(head == null)
        {
            tail = null;
        }
        
        size--;
        removeCounter++;
        
        return data;
    }
    
    /**
     * Get data at specific index
     * Requires traversal as shown in lecture
     */
    public AnalystInfo get(int index)
    {
        if(index < 0 || index >= size)
        {
            return null;
        }
        
        // Traverse the list (as per lecture)
        Node current = head;
        int position = 0;
        
        while(current != null && position < index)
        {
            current = current.getNext();
            position++;
        }
        
        if(current != null)
        {
            return current.getData();
        }
        
        return null;
    }
    
    /**
     * Display all items in the list (traversal)
     * As shown in lecture: traverse using reference variable
     */
    public void displayAll()
    {
        if(isEmpty())
        {
            System.out.println("List is empty.");
            return;
        }
        
        System.out.println("\n=== LINKED LIST CONTENTS (Head to Tail) ===");
        System.out.println("Total nodes: " + size);
        System.out.println("Add counter: " + addCounter);
        System.out.println("Remove counter: " + removeCounter);
        System.out.println("\n+------------+------------------+------------------------+------------+");
        System.out.println("| Analyst ID | Name             | Expertise Area         | Incidents  |");
        System.out.println("+------------+------------------+------------------------+------------+");
        
        // Traversal using reference variable current (as per lecture)
        Node current = head;
        int nodeNum = 1;
        
        while(current != null)
        {
            AnalystInfo analyst = current.getData();
            System.out.printf("| %-10s | %-16s | %-22s | %-10d |\n",
                analyst.getAnalystId(),
                analyst.getAnalystName(),
                analyst.getExpertiseArea(),
                analyst.getIncidentCount());
            
            current = current.getNext();
            nodeNum++;
        }
        System.out.println("+------------+------------------+------------------------+------------+");
        
        // Show tail reference
        if(tail != null)
        {
            System.out.println("\nTail points to: " + tail.getData().getAnalystName());
        }
    }
    
    // Get head (for queue implementation)
    public Node getHead() { return head; }
}