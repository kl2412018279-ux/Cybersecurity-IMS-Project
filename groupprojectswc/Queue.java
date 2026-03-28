
public class Queue
{
    // Using linked list as underlying structure (as per lecture)
    private Node front;   // Front of queue (for dequeue)
    private Node rear;    // Rear of queue (for enqueue)
    private int size;
    private String queueName;
    
    // Counters for rubric
    private int enqueueCounter;
    private int dequeueCounter;
    
    // Constructor
    public Queue(String queueName)
    {
        this.front = null;
        this.rear = null;
        this.size = 0;
        this.queueName = queueName;
        this.enqueueCounter = 0;
        this.dequeueCounter = 0;
    }
    
    // Check if empty
    public boolean isEmpty()
    {
        return size == 0;
    }
    
    // Get size
    public int getSize() { return size; }
    public int getEnqueueCounter() { return enqueueCounter; }
    public int getDequeueCounter() { return dequeueCounter; }
    public String getQueueName() { return queueName; }
    
    /**
     * Enqueue operation - add to rear
     * As per lecture: Insertion only at the back (tail)
     */
    public void enqueue(AnalystInfo data)
    {
        Node newNode = new Node(data);
        
        // If queue is empty, new node is both front and rear
        if(isEmpty())
        {
            front = newNode;
            rear = newNode;
        }
        else
        {
            // Add at rear
            rear.setNext(newNode);
            rear = newNode;
        }
        
        size++;
        enqueueCounter++;
    }
    
    /**
     * Dequeue operation - remove from front
     * As per lecture: Removal only at the front
     */
    public AnalystInfo dequeue()
    {
        if(isEmpty())
        {
            return null;
        }
        
        AnalystInfo data = front.getData();
        
        // Move front to next node
        front = front.getNext();
        
        // If queue becomes empty, rear should also be null
        if(front == null)
        {
            rear = null;
        }
        
        size--;
        dequeueCounter++;
        
        return data;
    }
    
    /**
     * Front operation - view front element without removing
     * As per lecture: object front() returns element at front
     */
    public AnalystInfo front()
    {
        if(isEmpty())
        {
            return null;
        }
        
        return front.getData();
    }
    
    /**
     * Display queue contents
     * Following lecture example of showing queue state
     */
    public void displayQueue()
    {
        System.out.println("\n" + queueName);
        System.out.println("Size: " + size + " | Enqueues: " + enqueueCounter + 
                          " | Dequeues: " + dequeueCounter);
        
        if(isEmpty())
        {
            System.out.println("Queue is empty.");
            return;
        }
        
        System.out.println("+------------+------------------+------------------------+------------+");
        System.out.println("| Analyst ID | Name             | Expertise Area         | Incidents  |");
        System.out.println("+------------+------------------+------------------------+------------+");
        
        // Traverse from front to rear
        Node current = front;
        while(current != null)
        {
            AnalystInfo analyst = current.getData();
            System.out.printf("| %-10s | %-16s | %-22s | %-10d |\n",
                analyst.getAnalystId(),
                analyst.getAnalystName(),
                analyst.getExpertiseArea(),
                analyst.getIncidentCount());
            
            current = current.getNext();
        }
        System.out.println("+------------+------------------+------------------------+------------+");
        
        // Show front and rear (as per lecture)
        if(front != null)
            System.out.println("FRONT: " + front.getData().getAnalystName());
        if(rear != null)
            System.out.println("REAR : " + rear.getData().getAnalystName());
    }
    
    /**
     * Process a batch of analysts from this queue
     * Following the round robin concept from lecture
     */
    public void processBatch(int batchSize, Stack resolvedStack, int batchNum)
    {
        int processed = 0;
        
        System.out.println("\n  Processing batch " + batchNum + " from " + queueName);
        System.out.println("  " + "-".repeat(50));
        
        while(!isEmpty() && processed < batchSize)
        {
            AnalystInfo analyst = dequeue();
            
            System.out.println("    " + (processed+1) + ". " + analyst.getAnalystName() + 
                             " (" + analyst.getIncidentCount() + " incidents) - Resolving...");
            
            // Push to resolved stack (LIFO as per lecture)
            resolvedStack.push(analyst);
            
            processed++;
        }
        
        System.out.println("  ✅ " + processed + " analysts processed and pushed to stack");
    }
}
