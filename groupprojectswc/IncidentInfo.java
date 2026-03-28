
import java.time.LocalDate;

public class IncidentInfo
{
    // Attributes as per project requirement
    private String incidentId;        // e.g., INC001
    private String incidentType;       // e.g., Phishing, Ransomware, DDoS
    private int severityLevel;         // 1-5
    private LocalDate reportDate;      // e.g., 2026-05-10
    private int estimatedResolutionTime; // in hours
    private double impactCost;         // e.g., RM 15,000
    
    // Constructor
    public IncidentInfo(String incidentId, String incidentType, int severityLevel, 
                       LocalDate reportDate, int estimatedResolutionTime, double impactCost)
    {
        this.incidentId = incidentId;
        this.incidentType = incidentType;
        this.severityLevel = severityLevel;
        this.reportDate = reportDate;
        this.estimatedResolutionTime = estimatedResolutionTime;
        this.impactCost = impactCost;
    }
    
    // Getter methods (as shown in lecture)
    public String getIncidentId() { return incidentId; }
    public String getIncidentType() { return incidentType; }
    public int getSeverityLevel() { return severityLevel; }
    public LocalDate getReportDate() { return reportDate; }
    public int getEstimatedResolutionTime() { return estimatedResolutionTime; }
    public double getImpactCost() { return impactCost; }
    
    // Display method in table format (as requested by madam)
    public void display()
    {
        System.out.printf("| %-10s | %-15s | %-6d | %-12s | %-8d | RM%-10.2f |\n",
            incidentId, incidentType, severityLevel, reportDate, 
            estimatedResolutionTime, impactCost);
    }
    
    // toString method for easy printing
    public String toString()
    {
        return incidentId + " - " + incidentType + " (Severity: " + severityLevel + ")";
    }
}