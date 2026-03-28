
import java.util.ArrayList;

public class AnalystInfo
{
    // Attributes
    private String analystId;           // e.g., A001
    private String analystName;          // e.g., Nur Syafiqah
    private String expertiseArea;        // e.g., Network Security
    private ArrayList<IncidentInfo> incidents;  // Using ArrayList for simplicity
    
    // Counters for this analyst
    private int incidentCounter;
    
    // Constructor
    public AnalystInfo(String analystId, String analystName, String expertiseArea)
    {
        this.analystId = analystId;
        this.analystName = analystName;
        this.expertiseArea = expertiseArea;
        this.incidents = new ArrayList<>();
        this.incidentCounter = 0;
    }
    
    // Getter methods
    public String getAnalystId() { return analystId; }
    public String getAnalystName() { return analystName; }
    public String getExpertiseArea() { return expertiseArea; }
    public ArrayList<IncidentInfo> getIncidents() { return incidents; }
    public int getIncidentCounter() { return incidentCounter; }
    
    // Add incident to this analyst
    public void addIncident(IncidentInfo incident)
    {
        incidents.add(incident);
        incidentCounter++;
    }
    
    // Get number of incidents
    public int getIncidentCount()
    {
        return incidents.size();
    }
    
    // Get total impact cost
    public double getTotalImpactCost()
    {
        double total = 0;
        for(int i = 0; i < incidents.size(); i++)
        {
            total = total + incidents.get(i).getImpactCost();
        }
        return total;
    }
    
    // Display analyst info (as per lecture notes - table format)
    public void displayAnalystInfo()
    {
        System.out.println("\n+--------------------------------------------------+");
        System.out.println("Analyst ID    : " + analystId);
        System.out.println("Name          : " + analystName);
        System.out.println("Expertise     : " + expertiseArea);
        System.out.println("Incidents     : " + getIncidentCount());
        System.out.println("Total Cost    : RM" + getTotalImpactCost());
        System.out.println("+--------------------------------------------------+");
    }
    
    // Display all incidents for this analyst
    public void displayIncidents()
    {
        if(incidents.isEmpty())
        {
            System.out.println("  No incidents assigned.");
            return;
        }
        
        System.out.println("\n  Incidents handled by " + analystName + ":");
        System.out.println("  +------------+-----------------+--------+--------------+----------+--------------+");
        System.out.println("  | IncidentID | Incident Type   | Severity| Report Date | Est Hours| Impact Cost  |");
        System.out.println("  +------------+-----------------+--------+--------------+----------+--------------+");
        
        for(int i = 0; i < incidents.size(); i++)
        {
            System.out.print("  ");
            incidents.get(i).display();
        }
        System.out.println("  +------------+-----------------+--------+--------------+----------+--------------+");
    }
    
    // toString method
    public String toString()
    {
        return analystId + " - " + analystName + " (" + expertiseArea + ")";
    }
}