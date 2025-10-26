package AdminElectionPanels;

import CustomizedComponents.loadCustomFonts;
import CustomizedComponents.roundedBorder;
import CustomizedComponents.roundedButton;
import CustomizedComponents.roundedPanel;
import Functions.FetchData;
import MainFrames.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;

public class StartClubPanel extends roundedPanel {
    private DefaultTableModel model;
    private JTable table;
    private String admin_id;
    
        // Connection to the database
    private Connection conn = null;

    int totalWidth = 1100;

    // Define colors
    Color darkBlue = new Color(19, 26, 74);
    Color lightGray = new Color(237, 238, 255);
    Color gray = new Color(83, 88, 123);
    Color lightBlue = new Color(24, 34, 105);
    Color green = new Color(0, 128, 0);
    Color darkGreen = new Color(15, 77, 15);
    Color red = new Color(198,19,27);
    Color darkRed = new Color(204,0,0);
    Color teal = new Color(0,128,128);
    Color darkTeal = new Color(10,92,92);
    Color orange = new Color(255, 165, 0);
    Color darkOrange = new Color(220, 120, 20);
    Color marine = new Color(0, 71, 171);
    Color sky = new Color(167, 187, 203);
    
    Border emptyBorder = BorderFactory.createEmptyBorder(0, 20, 0,20);
    roundedBorder blueBorder = new roundedBorder(20,darkBlue, new Insets(17,17,17,17));
    roundedBorder grayBorder = new roundedBorder(20,Color.GRAY, new Insets(21,21,22,20));
    

    public StartClubPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor, String admin_id) {
        
        super(layout, radius, bgColor, fgColor);
        this.admin_id = admin_id;
        this.conn = DBConnection.getConnection();
        setBackground(Color.WHITE);
        
        new loadCustomFonts("/assets/SF-Pro-Rounded-Regular.otf");
        
        // Define the table model with the necessary columns
        model = new DefaultTableModel(new String[]{"Club ID", "Name", "Club Type", "Number of Members", "Campus Name"}, 0);

        // Create the JTable with the custom model
        table = new JTable(model) {
            // Make sure cells are not editable directly except the comboBox column
            @Override
            public boolean isCellEditable(int row, int column) {
                return column != model.getColumnCount(); // Only last column editable if needed
            }
        };

        // Set table properties for style
        table.setOpaque(true);
        table.setRowHeight(50);
        table.setShowGrid(true);
        table.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
        table.setTableHeader(null);
        table.setShowHorizontalLines(true);
        table.setAlignmentX(CENTER_ALIGNMENT);
        table.setShowVerticalLines(false);
        table.setBackground(lightGray);
        table.setSelectionBackground(gray);
        table.setSelectionBackground(Color.WHITE);
        table.setFont(new Font("SF Pro Rounded", Font.PLAIN, 18));
        
                // Center-align text for all cells
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        centerRenderer.setVerticalAlignment(SwingConstants.CENTER);       
        
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);

        }
        
 
        // Add the table to a scroll pane for scrolling
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setPreferredSize(new Dimension(1110,370));
        scrollPane.setBackground(Color.WHITE);
        scrollPane.setBorder(emptyBorder);

        // Create a panel for the buttons and add them
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 10));

        // Add the scroll pane and button panel to the main panel
        add(scrollPane, BorderLayout.CENTER);

    }

    // Method to validate that no cells are empty in the table
    public boolean validateTableData() {
        for (int row = 0; row < model.getRowCount(); row++) {
            for (int col = 0; col < model.getColumnCount(); col++) {
                if (model.getValueAt(row, col).toString().trim().isEmpty()) {
                    return false; // Return false if any cell is empty
                }
            }
        }
        return true; // Return true if all cells are filled
    }

    // Dummy method to demonstrate data saving
    public void saveDataToDatabase() {
        // Collect data from the table and perform database operations
        // You can replace this with actual SQL operations using your database connection
        for (int row = 0; row < model.getRowCount(); row++) {
            String clubId = model.getValueAt(row, 0).toString();
            String name = model.getValueAt(row, 1).toString();
            String description = model.getValueAt(row, 2).toString();
            String numberOfMembers = model.getValueAt(row, 3).toString();
            String campusName = model.getValueAt(row, 4).toString();
            // Use this data to build your SQL queries and interact with the database
        }
        JOptionPane.showMessageDialog(this, "Data saved successfully!");
    }
    
    public boolean isTableEmpty() {
    if (model.getRowCount() == 0) {
        return true;
    }
    return false;
}
    
    public void removeRow (){
        // Remove the selected row from the table
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            model.removeRow(selectedRow);
        }
    }
    
    public void addRow(){
        // Add an empty row to the table
        model.addRow(new Object[]{"", "", "", "", ""});
    }
    
    public boolean submitClubs(){
        // Validate input and perform submission
        if (validateTableData() && !isTableEmpty()) {
            
            return true;
        } else {
            JOptionPane.showMessageDialog(StartClubPanel.this, "<html>The table has no rows inserted or some fields are empty."
            + "<br>Please add rows and fill all fields before submitting.</html>", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}
