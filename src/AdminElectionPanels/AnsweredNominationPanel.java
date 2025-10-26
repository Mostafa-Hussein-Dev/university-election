package AdminElectionPanels;

import CustomizedComponents.roundedBorder;
import CustomizedComponents.roundedButton;
import CustomizedComponents.roundedPanel;
import Functions.FetchData;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import MainFrames.DBConnection;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;


public class AnsweredNominationPanel extends roundedPanel {
    
    // Connection to the database
    private Connection conn = null;
    FetchData data = new FetchData();
    int totalWidth = 1125;
    
    Dimension toolButtonDimension = new Dimension(100, 40);
    
    // Define colors
    Color darkBlue = new Color(19, 26, 74);
    Color lightGray = new Color(237, 238, 255);
    Color Gray = new Color(83, 88, 123);
    Color lightBlue = new Color(24, 34, 105);
    Color green = new Color(0, 128, 0);
    Color darkGreen = new Color(15, 77, 15);
    Color red = new Color(198,19,27);
    Color darkRed = new Color(204,0,0);
    Color teal = new Color(0,128,128);
    Color darkTeal = new Color(10,92,92);
    Color orange = new Color(255, 165, 0);
    Color darkOrange = new Color(220, 120, 20);
    Color lightGreen = new Color(198, 238, 174);
    Color lightRed = new Color(244, 179, 180);
    
    Border emptyBorder = BorderFactory.createEmptyBorder(0, 20, 0, 20);
    roundedBorder blueBorder = new roundedBorder(20,darkBlue, new Insets(17,17,17,17));
    roundedBorder grayBorder = new roundedBorder(20,Color.GRAY, new Insets(21,21,22,20));
    
    // Renderer class to display buttons in the Tools column of the table
    class ButtonRenderer extends JPanel implements TableCellRenderer {
        // Create buttons for the actions
        private roundedButton detailsButton = new roundedButton("Details", 20, darkBlue, lightBlue);
        private roundedButton cancelButton = new roundedButton("Delete", 20, teal, darkTeal);

        // Constructor to set up the button panel
        public ButtonRenderer() {
            // Set the layout for the panel to FlowLayout (center alignment, small gaps)
            setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 4));
            setBackground(Color.WHITE);
            // Add buttons to the panel
            detailsButton.setForeground(Color.WHITE);
            detailsButton.setPreferredSize(toolButtonDimension);
            detailsButton.setFont(new Font("SF Pro Rounded", Font.PLAIN, 18));
            
            cancelButton.setForeground(Color.WHITE);
            cancelButton.setPreferredSize(toolButtonDimension);
            cancelButton.setFont(new Font("SF Pro Rounded", Font.PLAIN, 18));
            
            add(detailsButton);
            add(cancelButton);
        }

        // Method to render the buttons in the table cell
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            return this;  // Return the panel with buttons as the cell component
        }
    }

    // Editor class to handle button actions in the Tools column of the table
    class ButtonEditor extends DefaultCellEditor {
        // Panel to hold the buttons
        private final JPanel panel = new JPanel();
        // Buttons for different actions
        // Create buttons for the actions
        private roundedButton detailsButton = new roundedButton("Details", 20, darkBlue, lightBlue);
        private roundedButton cancelButton = new roundedButton("Cancel", 20, teal, darkTeal);
        
        // Variable to store the nomination ID of the current row
        private String nominationId;

        // Constructor to set up the editor with buttons
        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);  // Call the parent constructor
            // Set layout for the panel to FlowLayout (center alignment, small gaps)
            panel.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 4));
            panel.setBackground(Color.WHITE);
            panel.setBorder(emptyBorder);
            
            // Add buttons to the panel
            detailsButton.setForeground(Color.WHITE);
            detailsButton.setPreferredSize(toolButtonDimension);
            detailsButton.setFont(new Font("SF Pro Rounded", Font.PLAIN, 18));
            
            cancelButton.setForeground(Color.WHITE);
            cancelButton.setPreferredSize(toolButtonDimension);
            cancelButton.setFont(new Font("SF Pro Rounded", Font.PLAIN, 18));
            
            panel.add(detailsButton);
            panel.add(cancelButton);


            // Add action listener to the Details button
            detailsButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String id = null;
                    handleDetails(nominationId, id);  // Call method to handle the Details action
                }
            });

            // Add action listener to the Cancel button
            cancelButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    handleCancel(nominationId);  // Call method to handle the Cancel action
                }
            });
        }

        // Method to get the component for cell editing (i.e., the panel with buttons)
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            // Get the nomination ID from the current row (first column)
            nominationId = table.getValueAt(row, 0).toString();
            return panel;  // Return the panel with buttons as the cell editor component
        }

        // Method to get the value from the cell editor (not used here)
        @Override
        public Object getCellEditorValue() {
            return "";  // Return empty string as the cell editor value
        }
    }

    // Constructor for the requestedNominationPanel class
    public AnsweredNominationPanel(int radius, String election_id) {
        
        super(radius);
        // Initialize the database connection
        this.conn = DBConnection.getConnection();
        
        // Set the layout for the panel to BorderLayout
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(totalWidth, 370));
        setBackground(Color.WHITE);
        

        // Column names for the table
        String[] columnNames = {"Nomination ID", "Student Name", "Club Name", "Status", ""};

        // Data for the table from the database
        Object[][] nominationData = data.fetchAnsweredNominations(election_id);

        // Table model: Defines the structure of the table (column names and nominationData)
        DefaultTableModel model = new DefaultTableModel(nominationData, columnNames) {
            // Override to make only the Tools column (index 3) editable (for buttons)
            @Override
            public Object getValueAt(int row, int column) {
                // If it's the 4th column (index 3), check the value and return "True" or "False"
                if (column == 3) {
                    Object statusValue = super.getValueAt(row, column);
                    if ("1".equals(statusValue)) {
                        return "Approved";
                    } else if ("0".equals(statusValue)) {
                        return "Rejected";
                    }
                }
                // For other columns, return the value as is
                return super.getValueAt(row, column);
            }
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4;  // Only the Tools column is editable
            }
        };
       

        // Create the table using the model
        JTable table = new JTable(model);
        // Set the row height of the table
        table.setRowHeight(50); // Adjust row height if needed
        table.setBorder(null);
        table.setShowGrid(false);
        table.setTableHeader(null);
        table.setShowHorizontalLines(true);
        table.setSelectionBackground(Color.WHITE);
        table.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20));

        // Set custom renderer to display buttons in the Tools column
        table.getColumn("").setCellRenderer(new ButtonRenderer());
        // Set custom editor to handle button actions in the Tools column
        table.getColumn("").setCellEditor(new ButtonEditor(new JCheckBox()));
        
        // Center-align text for all cells
        DefaultTableCellRenderer customRenderer = new DefaultTableCellRenderer() {
            @Override
                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                    // Get the default rendering component
                    Component cell = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                    // Set alignment for all columns (left for text, centered vertically)
                    setHorizontalAlignment(SwingConstants.CENTER);
                    setVerticalAlignment(SwingConstants.CENTER);
                    

                    if (column == 3) {
                        Object statusValue = table.getValueAt(row, 3);
                        if ("Approved".equals(statusValue)) {
                            cell.setBackground(lightGreen);  // Set background to green if status is "True"
                        } else if ("Rejected".equals(statusValue)) {
                            cell.setBackground(lightRed);  // Set background to red if status is "False"
                        } else {
                            cell.setBackground(Color.WHITE);  // Default background color
                        }
                    } else {
                        cell.setBackground(Color.WHITE);  // Keep other columns with a default white background
                    }

                    return cell;
                }
            };

        // Apply the custom renderer to all columns
        for (int i = 3; i == 3; i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(customRenderer);
            table.setFocusable(false);  
        }
        
        // Center-align text for all cells
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.LEFT);
        centerRenderer.setVerticalAlignment(SwingConstants.CENTER);
                
        for (int i = 0; i < table.getColumnCount() - 1 && i != 3; i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            table.setFocusable(false);
        }
        
        TableColumn firstColumn= table.getColumnModel().getColumn(table.getColumnCount() - 5);
        firstColumn.setPreferredWidth(2*totalWidth/15);
        
        TableColumn secondColumn= table.getColumnModel().getColumn(table.getColumnCount() - 4);
        secondColumn.setPreferredWidth(3*totalWidth/15);
        
        TableColumn thirdColumn= table.getColumnModel().getColumn(table.getColumnCount() - 3);
        thirdColumn.setPreferredWidth(3*totalWidth/15);
        
        // Set the new column width
        TableColumn fourthColumn = table.getColumnModel().getColumn(table.getColumnCount() - 2);
        fourthColumn.setPreferredWidth(2*totalWidth/15);
        
        TableColumn lastColumn= table.getColumnModel().getColumn(table.getColumnCount() - 1);
        lastColumn.setPreferredWidth(5*totalWidth/15);
        

        // Add the table to a scroll pane for scrolling
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBackground(Color.WHITE);
        scrollPane.setBorder(emptyBorder);

        
        if (table.getRowCount() == 0) {
            JLabel nominationLabel = new JLabel("No Recorded Nominations",SwingConstants.CENTER);
            nominationLabel.setForeground(red);
            nominationLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 32));
            nominationLabel.setVisible(true);
            add(nominationLabel);
        } else  {
           // Add the scroll pane to the panel
            add(scrollPane, BorderLayout.CENTER); 
        }
    }

    // Example method to handle the Details action
    private void handleDetails(String nominationId, String id) {
        // Show a message dialog with the details for the nomination ID
        
        JOptionPane.showMessageDialog(this, "Showing details for nomination with ID: " + nominationId);
        // Add your logic to show details here
    }

    // Example method to handle the Cancel action
    private void handleCancel(String nominationId) {
        // Show a message dialog with the cancelled nomination ID
        JOptionPane.showMessageDialog(this, "Cancelled nomination with ID: " + nominationId);
        // Add your database update logic here
    }

   
}
