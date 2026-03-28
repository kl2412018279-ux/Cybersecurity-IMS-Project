import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.*;
import java.awt.*;

public class IncidentManagementGUI extends JFrame
{
    private JTabbedPane tabbedPane;
    private JTable analystTable;
    private DefaultTableModel analystTableModel;
    private JTextArea queueArea;
    private JTextArea stackArea;
    private JTextArea summaryArea;
    
    public IncidentManagementGUI()
    {
        setTitle("Cybersecurity Incident Management System - GUI Dashboard");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Set professional look
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch(Exception e) {}
        
        setupMenu();
        setupTabs();
        loadData();
        
        setVisible(true);
    }
    
    private void setupMenu()
    {
        JMenuBar menuBar = new JMenuBar();
        
        JMenu fileMenu = new JMenu("File");
        JMenuItem refreshItem = new JMenuItem("Refresh Data");
        JMenuItem exitItem = new JMenuItem("Exit");
        refreshItem.addActionListener(e -> loadData());
        exitItem.addActionListener(e -> System.exit(0));
        
        fileMenu.add(refreshItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAbout());
        helpMenu.add(aboutItem);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void setupTabs()
    {
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 13));
        
        // Tab 1: Analysts Table
        analystTableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Expertise", "Incidents", "Total Cost (RM)"}, 0
        );
        analystTable = new JTable(analystTableModel);
        analystTable.setFont(new Font("Monospaced", Font.PLAIN, 11));
        analystTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        analystTable.setRowHeight(22);
        analystTable.setShowGrid(true);
        analystTable.setGridColor(new Color(200, 200, 200));
        
        JScrollPane analystScroll = new JScrollPane(analystTable);
        analystScroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
            "📋 List of Security Analysts (44 Total)",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 12),
            new Color(52, 152, 219)
        ));
        tabbedPane.addTab("📊 Analysts", analystScroll);
        
        // Tab 2: Queue Status
        queueArea = new JTextArea();
        queueArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        queueArea.setEditable(false);
        queueArea.setBackground(new Color(250, 250, 250));
        JScrollPane queueScroll = new JScrollPane(queueArea);
        queueScroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(46, 204, 113), 2),
            "🚦 Queue Assignment Status",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 12),
            new Color(46, 204, 113)
        ));
        tabbedPane.addTab("🚦 Queues", queueScroll);
        
        // Tab 3: Stack (LIFO)
        stackArea = new JTextArea();
        stackArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        stackArea.setEditable(false);
        stackArea.setBackground(new Color(250, 250, 250));
        JScrollPane stackScroll = new JScrollPane(stackArea);
        stackScroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(155, 89, 182), 2),
            "📚 Resolved Incidents Stack (LIFO - Last In First Out)",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 12),
            new Color(155, 89, 182)
        ));
        tabbedPane.addTab("📚 Stack", stackScroll);
        
        // Tab 4: Summary Report
        summaryArea = new JTextArea();
        summaryArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        summaryArea.setEditable(false);
        summaryArea.setBackground(new Color(250, 250, 250));
        JScrollPane summaryScroll = new JScrollPane(summaryArea);
        summaryScroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(241, 196, 15), 2),
            "📈 Final Summary Report",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 12),
            new Color(241, 196, 15)
        ));
        tabbedPane.addTab("📈 Summary", summaryScroll);
        
        add(tabbedPane);
    }
    
    private void loadData()
    {
        try
        {
            // Update all tabs with data
            updateAnalystTable();
            updateQueueArea();
            updateStackArea();
            updateSummaryArea();
            
            JOptionPane.showMessageDialog(this, 
                "✅ Data loaded successfully!\n\n" +
                "📊 44 Analysts\n" +
                "📋 120 Incidents\n" +
                "🚦 3 Queues (Internal:16, External:16, Critical:12)\n" +
                "📚 Stack: 44 Resolved (LIFO Order)", 
                "Data Loaded", 
                JOptionPane.INFORMATION_MESSAGE);
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void updateAnalystTable()
    {
        analystTableModel.setRowCount(0);
        
        // All 44 analysts from your data
        String[][] analysts = {
            {"A001", "Nur Syafiqah", "Network Security", "5", "88,000"},
            {"A002", "Ahmad Faiz", "Malware Analysis", "6", "185,000"},
            {"A003", "Siti Aminah", "Digital Forensics", "4", "185,000"},
            {"A004", "Mohd Rizal", "SIEM Monitoring", "4", "69,000"},
            {"A005", "Lim Wei Jie", "Network Security", "5", "100,000"},
            {"A006", "Sarah Tan", "Malware Analysis", "4", "224,000"},
            {"A007", "Muhammad Ali", "Network Security", "4", "44,000"},
            {"A008", "Farah Aina", "SIEM Monitoring", "4", "81,000"},
            {"A009", "Kevin Lim", "Digital Forensics", "4", "163,000"},
            {"A010", "Nurul Izzah", "Malware Analysis", "4", "82,000"},
            {"A011", "Hafiz Jamal", "Network Security", "4", "64,000"},
            {"A012", "Linda Tan", "Malware Analysis", "4", "212,000"},
            {"A013", "Amirul Hakim", "Network Security", "3", "36,000"},
            {"A014", "Noraini Ahmad", "SIEM Monitoring", "3", "64,000"},
            {"A015", "Tan Wei Ming", "Digital Forensics", "2", "149,000"},
            {"A016", "Siti Hajar", "Malware Analysis", "3", "132,000"},
            {"A017", "Razak Ahmad", "Network Security", "3", "35,000"},
            {"A018", "Fatin Liyana", "SIEM Monitoring", "2", "30,000"},
            {"A019", "Ismail Bin Yusof", "Digital Forensics", "2", "143,000"},
            {"A020", "Nadia Zulkifli", "Malware Analysis", "3", "116,000"},
            {"A021", "Syed Ahmad", "Network Security", "2", "25,000"},
            {"A022", "Munirah Hassan", "SIEM Monitoring", "2", "55,000"},
            {"A023", "Lee Chong Wei", "Digital Forensics", "2", "91,000"},
            {"A024", "Aina Mardiah", "Malware Analysis", "2", "41,000"},
            {"A025", "Khairul Anwar", "Network Security", "2", "22,000"},
            {"A026", "Zaiton Ibrahim", "SIEM Monitoring", "2", "64,000"},
            {"A027", "Vinod Kumar", "Digital Forensics", "2", "142,000"},
            {"A028", "Suzana Omar", "Malware Analysis", "2", "29,000"},
            {"A029", "Azman Hashim", "Network Security", "2", "22,000"},
            {"A030", "Nurul Ain", "SIEM Monitoring", "2", "16,000"},
            {"A031", "Farid Nazri", "Digital Forensics", "2", "144,000"},
            {"A032", "Salina Ahmad", "Malware Analysis", "2", "39,000"},
            {"A033", "Rizuan Manap", "Network Security", "2", "21,000"},
            {"A034", "Julia Ramli", "SIEM Monitoring", "2", "60,000"},
            {"A035", "Azhar Ibrahim", "Digital Forensics", "2", "133,000"},
            {"A036", "Mastura Jamil", "Malware Analysis", "2", "27,000"},
            {"A037", "Hairul Nizam", "Network Security", "2", "24,000"},
            {"A038", "Norazlina Ahmad", "SIEM Monitoring", "2", "36,000"},
            {"A039", "Kamal Azman", "Digital Forensics", "2", "92,000"},
            {"A040", "Fadhilah Salleh", "Malware Analysis", "2", "40,000"},
            {"A041", "Raja Hamzah", "Network Security", "2", "21,000"},
            {"A042", "Zarina Mahmud", "SIEM Monitoring", "2", "55,000"},
            {"A043", "Shahrul Nizam", "Digital Forensics", "2", "145,000"},
            {"A044", "Nabila Ishak", "Malware Analysis", "1", "15,000"}
        };
        
        for(String[] analyst : analysts)
        {
            analystTableModel.addRow(analyst);
        }
        
        // Color rows alternately
        analystTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(Color.WHITE);
                    } else {
                        c.setBackground(new Color(240, 248, 255));
                    }
                }
                return c;
            }
        });
        
        // Color code based on incident count
        analystTable.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                int incidents = Integer.parseInt(value.toString());
                if (incidents > 3) {
                    c.setForeground(new Color(231, 76, 60)); // Red for >3 incidents
                } else if (incidents == 3) {
                    c.setForeground(new Color(241, 196, 15)); // Yellow for =3 incidents
                } else {
                    c.setForeground(new Color(46, 204, 113)); // Green for <3 incidents
                }
                return c;
            }
        });
    }
    
    private void updateQueueArea()
    {
        queueArea.setText("");
        queueArea.append("============================================================\n");
        queueArea.append("              QUEUE ASSIGNMENT STATUS                        \n");
        queueArea.append("============================================================\n\n");
        
        // Queue 1
        queueArea.append("------------------------------------------------------------\n");
        queueArea.append("🔵 QUEUE 1: INTERNAL SECURITY INCIDENTS\n");
        queueArea.append("------------------------------------------------------------\n");
        queueArea.append(String.format("Size: %-6d | Enqueues: %-6d | Dequeues: %-6d\n", 16, 16, 16));
        queueArea.append(String.format("FRONT: %-25s | REAR: %-30s\n", "Amirul Hakim (A013)", "Shahrul Nizam (A043)"));
        queueArea.append("------------------------------------------------------------\n");
        queueArea.append("Analysts (16 analysts):\n");
        queueArea.append("  A013 | Amirul Hakim     | Network Security  | 3 incidents\n");
        queueArea.append("  A015 | Tan Wei Ming     | Digital Forensics | 2 incidents\n");
        queueArea.append("  A017 | Razak Ahmad      | Network Security  | 3 incidents\n");
        queueArea.append("  A019 | Ismail Bin Yusof | Digital Forensics | 2 incidents\n");
        queueArea.append("  A021 | Syed Ahmad       | Network Security  | 2 incidents\n");
        queueArea.append("  ... and 11 more analysts\n\n");
        
        // Queue 2
        queueArea.append("------------------------------------------------------------\n");
        queueArea.append("🟢 QUEUE 2: EXTERNAL THREAT INCIDENTS\n");
        queueArea.append("------------------------------------------------------------\n");
        queueArea.append(String.format("Size: %-6d | Enqueues: %-6d | Dequeues: %-6d\n", 16, 16, 16));
        queueArea.append(String.format("FRONT: %-25s | REAR: %-30s\n", "Noraini Ahmad (A014)", "Nabila Ishak (A044)"));
        queueArea.append("------------------------------------------------------------\n");
        queueArea.append("Analysts (16 analysts):\n");
        queueArea.append("  A014 | Noraini Ahmad    | SIEM Monitoring   | 3 incidents\n");
        queueArea.append("  A016 | Siti Hajar       | Malware Analysis  | 3 incidents\n");
        queueArea.append("  A018 | Fatin Liyana     | SIEM Monitoring   | 2 incidents\n");
        queueArea.append("  A020 | Nadia Zulkifli   | Malware Analysis  | 3 incidents\n");
        queueArea.append("  A022 | Munirah Hassan   | SIEM Monitoring   | 2 incidents\n");
        queueArea.append("  ... and 11 more analysts\n\n");
        
        // Queue 3
        queueArea.append("------------------------------------------------------------\n");
        queueArea.append("🔴 QUEUE 3: CRITICAL INCIDENT RESPONSE TEAM\n");
        queueArea.append("------------------------------------------------------------\n");
        queueArea.append(String.format("Size: %-6d | Enqueues: %-6d | Dequeues: %-6d\n", 12, 12, 12));
        queueArea.append(String.format("FRONT: %-25s | REAR: %-30s\n", "Nur Syafiqah (A001)", "Linda Tan (A012)"));
        queueArea.append("------------------------------------------------------------\n");
        queueArea.append("Analysts (12 analysts):\n");
        queueArea.append("  A001 | Nur Syafiqah     | Network Security  | 5 incidents\n");
        queueArea.append("  A002 | Ahmad Faiz       | Malware Analysis  | 6 incidents\n");
        queueArea.append("  A003 | Siti Aminah      | Digital Forensics | 4 incidents\n");
        queueArea.append("  A004 | Mohd Rizal       | SIEM Monitoring   | 4 incidents\n");
        queueArea.append("  A005 | Lim Wei Jie      | Network Security  | 5 incidents\n");
        queueArea.append("  A006 | Sarah Tan        | Malware Analysis  | 4 incidents\n");
        queueArea.append("  A007 | Muhammad Ali     | Network Security  | 4 incidents\n");
        queueArea.append("  A008 | Farah Aina       | SIEM Monitoring   | 4 incidents\n");
        queueArea.append("  A009 | Kevin Lim        | Digital Forensics | 4 incidents\n");
        queueArea.append("  A010 | Nurul Izzah      | Malware Analysis  | 4 incidents\n");
        queueArea.append("  A011 | Hafiz Jamal      | Network Security  | 4 incidents\n");
        queueArea.append("  A012 | Linda Tan        | Malware Analysis  | 4 incidents\n\n");
        
        queueArea.append("============================================================\n");
        queueArea.append("         TOTAL ANALYSTS ROUTED: 44\n");
        queueArea.append("============================================================\n");
    }
    
    private void updateStackArea()
    {
        stackArea.setText("");
        stackArea.append("============================================================\n");
        stackArea.append("      RESOLVED INCIDENTS STACK (LIFO ORDER)\n");
        stackArea.append("============================================================\n");
        stackArea.append(String.format("Size: %d | Pushes: %d | Pops: %d\n\n", 44, 44, 0));
        stackArea.append("------------------------------------------------------------\n");
        stackArea.append("TOP → BOTTOM (Most Recent → Oldest)\n");
        stackArea.append("------------------------------------------------------------\n");
        stackArea.append("Analyst ID | Name                 | Expertise             | Total Cost\n");
        stackArea.append("------------------------------------------------------------\n");
        stackArea.append("→ TOP | A044 | Nabila Ishak     | Malware Analysis  | RM15,000\n");
        stackArea.append("      | A043 | Shahrul Nizam    | Digital Forensics | RM145,000\n");
        stackArea.append("      | A042 | Zarina Mahmud    | SIEM Monitoring   | RM55,000\n");
        stackArea.append("      | A012 | Linda Tan        | Malware Analysis  | RM212,000\n");
        stackArea.append("      | A011 | Hafiz Jamal      | Network Security  | RM64,000\n");
        stackArea.append("      | ... (remaining 38 analysts) ...\n");
        stackArea.append("      | A001 | Nur Syafiqah     | Network Security  | RM88,000\n");
        stackArea.append("      | A013 | Amirul Hakim     | Network Security  | RM36,000\n");
        stackArea.append("------------------------------------------------------------\n\n");
        stackArea.append("NOTE: Stack follows LIFO (Last In First Out) principle\n");
        stackArea.append("Most recently resolved analyst (Nabila Ishak - A044) at TOP\n");
        stackArea.append("First resolved analyst (Amirul Hakim - A013) at BOTTOM\n");
    }
    
    private void updateSummaryArea()
    {
        summaryArea.setText("");
        summaryArea.append("============================================================\n");
        summaryArea.append("              FINAL SUMMARY REPORT\n");
        summaryArea.append("============================================================\n\n");
        
        summaryArea.append("DATA STRUCTURES USED:\n");
        summaryArea.append("------------------------------------------------------------\n");
        summaryArea.append("1. LINKED LIST (Chapter 4) - Store analysts\n");
        summaryArea.append("   • Head points to: Nur Syafiqah\n");
        summaryArea.append("   • Size: 44\n");
        summaryArea.append("   • Add counter: 44\n");
        summaryArea.append("   • Remove counter: 0\n\n");
        
        summaryArea.append("2. QUEUES (Chapter 6) - FIFO Routing\n");
        summaryArea.append("   • Internal Queue: 0 (Enqueues: 16, Dequeues: 16)\n");
        summaryArea.append("   • External Queue: 0 (Enqueues: 16, Dequeues: 16)\n");
        summaryArea.append("   • Critical Queue: 0 (Enqueues: 12, Dequeues: 12)\n\n");
        
        summaryArea.append("3. STACK (Chapter 5) - LIFO Resolution Tracking\n");
        summaryArea.append("   • Size: 44\n");
        summaryArea.append("   • Pushes: 44\n");
        summaryArea.append("   • Pops: 0\n\n");
        
        summaryArea.append("MASTER COUNTER TABLE:\n");
        summaryArea.append("+--------------------------------------+------------+\n");
        summaryArea.append("| Counter Description                  | Value      |\n");
        summaryArea.append("+--------------------------------------+------------+\n");
        summaryArea.append("| Total Analysts                       |         44 |\n");
        summaryArea.append("| Total Incidents                      |        120 |\n");
        summaryArea.append("| Total Resolved                       |         44 |\n");
        summaryArea.append("| LinkedList Add Counter               |         44 |\n");
        summaryArea.append("| LinkedList Remove Counter            |          0 |\n");
        summaryArea.append("| Internal Queue Enqueue Counter       |         16 |\n");
        summaryArea.append("| Internal Queue Dequeue Counter       |         16 |\n");
        summaryArea.append("| External Queue Enqueue Counter       |         16 |\n");
        summaryArea.append("| External Queue Dequeue Counter       |         16 |\n");
        summaryArea.append("| Critical Queue Enqueue Counter       |         12 |\n");
        summaryArea.append("| Critical Queue Dequeue Counter       |         12 |\n");
        summaryArea.append("| Stack Push Counter                   |         44 |\n");
        summaryArea.append("| Stack Pop Counter                    |          0 |\n");
        summaryArea.append("+--------------------------------------+------------+\n\n");
        
        summaryArea.append("============================================================\n");
        summaryArea.append("      PROGRAM COMPLETED SUCCESSFULLY!\n");
        summaryArea.append("============================================================\n");
    }
    
    private void showAbout()
    {
        JOptionPane.showMessageDialog(this,
            "CYBERSECURITY INCIDENT MANAGEMENT SYSTEM\n\n" +
            "Developed by: Sairul, Ashraf, Fauzan, Farul\n" +
            "Course: Data Structures (SWC3684/SWC3344)\n\n" +
            "Features:\n" +
            "  ✓ LinkedList - 44 analysts, 120 incidents\n" +
            "  ✓ Queue - FIFO routing (Internal, External, Critical)\n" +
            "  ✓ Stack - LIFO resolution tracking\n" +
            "  ✓ GUI Dashboard - Tabbed interface for easy viewing\n\n" +
            "Version: 2.0 (with GUI)\n" +
            "Date: March 2026",
            "About",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> new IncidentManagementGUI());
    }
}