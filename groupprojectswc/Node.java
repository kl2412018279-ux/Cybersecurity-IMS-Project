//Node class - Represents a node in a linked list
public class Node
{
    // Data component - stores the information
    private AnalystInfo data;
    
    // Link component - stores address of next node
    private Node next;
    
    // Constructor
    public Node(AnalystInfo data)
    {
        this.data = data;
        this.next = null;
    }
    
    // Constructor with next reference
    public Node(AnalystInfo data, Node next)
    {
        this.data = data;
        this.next = next;
    }
    
    // Getter and Setter methods
    public AnalystInfo getData() { return data; }
    public void setData(AnalystInfo data) { this.data = data; }
    
    public Node getNext() { return next; }
    public void setNext(Node next) { this.next = next; }
}