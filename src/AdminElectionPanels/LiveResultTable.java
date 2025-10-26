package AdminElectionPanels;

import CustomizedComponents.roundedBorder;
import CustomizedComponents.roundedButton;
import CustomizedComponents.roundedPanel;
import Functions.FetchData;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;
import java.util.Comparator;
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

public class LiveResultTable extends roundedPanel {

    private Connection conn = null;
    FetchData data = new FetchData();
    String club_id;
    int totalWidth = 1125;
    Dimension toolButtonDimension = new Dimension(100, 40);

    // Define colors
    Color darkBlue = new Color(19, 26, 74);
    Color lightGray = new Color(237, 238, 255);
    Color Gray = new Color(83, 88, 123);
    Color lightBlue = new Color(115, 194, 251);
    Color green = new Color(0, 128, 0);
    Color darkGreen = new Color(15, 77, 15);
    Color red = new Color(198, 19, 27);
    Color darkRed = new Color(204, 0, 0);
    Color teal = new Color(0, 128, 128);
    Color darkTeal = new Color(10, 92, 92);
    Color orange = new Color(255, 165, 0);
    Color darkOrange = new Color(220, 120, 20);
    Color gold = new Color(218, 165, 32);
    Color darkGold = new Color(200, 145, 48);
    Color marine = new Color(0, 71, 171);
    Color sky = new Color(167, 187, 203);
    Color lightGreen = new Color(198, 238, 174);
    Color lightRed = new Color(244, 179, 180);
    
    private ButtonGroup buttonGroup = new ButtonGroup(); // To allow only one checkbox selection

  // Renderer for the "Vote" and "Details" buttons
    class ButtonRenderer extends JPanel implements TableCellRenderer {
        private roundedButton detailsButton = new roundedButton("Details", 20, marine, darkBlue);

        public ButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 4));
            setBackground(Color.WHITE);
            
          
            detailsButton.setForeground(Color.WHITE);
            detailsButton.setPreferredSize(toolButtonDimension);
            detailsButton.setFont(new Font("SF Pro Rounded", Font.PLAIN, 18));
            
          
            add(detailsButton);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }

    // Editor for handling button actions
    class ButtonEditor extends DefaultCellEditor {
        private JPanel panel = new JPanel();
        private roundedButton detailsButton = new roundedButton("Details", 20, marine, darkBlue);
        
        private String candidateId;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            panel.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 4));
            panel.setOpaque(false);
            panel.setBackground(Color.WHITE);
            panel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
            
            detailsButton.setForeground(Color.WHITE);
            detailsButton.setPreferredSize(toolButtonDimension);
            detailsButton.setFont(new Font("SF Pro Rounded", Font.PLAIN, 18));
            
            panel.add(detailsButton);

            
            // ActionListener for the Details button
            detailsButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    handleDetails(candidateId);
                }
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            candidateId = table.getValueAt(row, 0).toString(); // Candidate ID in the first column
            return panel;
        }

        @Override
        public Object getCellEditorValue() {
            return "";
        }
    }
    // Constructor for the ClubCandidatesPanel class
   public LiveResultTable(int radius, String club_id) {
        
        super(radius);
        this.conn = DBConnection.getConnection();
        this.club_id = club_id;
        setLayout(new BorderLayout());
        setMaximumSize(new Dimension(totalWidth, 400));
        setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, darkBlue));
        setBackground(Color.WHITE);

        // Updated column names for the table, including "Votes"
        String[] columnNames = {"Candidate ID", "Candidate Name", "Votes", "Actions"};

        // Data for the table from the database
        Object[][] candidateData = data.fetchSortedClubCandidates(this.club_id);
        for (int i = 0; i < candidateData.length; i++) {
            candidateData[i][1] = data.getFullNameFromcandidate(String.valueOf(candidateData[i][0]));
            candidateData[i][2] = data.getVotesForCandidate(String.valueOf(candidateData[i][0])); // Fetch votes for the candidate
        }

        // Table model: Defines the structure of the table
        DefaultTableModel model = new DefaultTableModel(candidateData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3; // Only the "Actions" column (Details button) is editable
            }
        };

        // Create the table using the model
        JTable table = new JTable(model);
        table.setOpaque(false);
        table.setRowHeight(50);
        table.setShowGrid(false);
        table.setBorder(BorderFactory.createEmptyBorder());
        table.setTableHeader(null);
        table.setShowHorizontalLines(false);
        table.setAlignmentX(CENTER_ALIGNMENT);
        table.setShowVerticalLines(false);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(Gray);
        table.setSelectionBackground(Color.WHITE);
        table.setFont(new Font("SF Pro Rounded", Font.PLAIN, 18));

        // Set custom renderer and editor for the "Actions" buttons
        table.getColumn("Actions").setCellRenderer(new ButtonRenderer());
        table.getColumn("Actions").setCellEditor(new ButtonEditor(new JCheckBox()));

        // Center-align text for the candidate ID, candidate name, and votes columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer(){
            @Override
                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                    // Get the default rendering component
                    Component cell = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                    // Set alignment for all columns (left for text, centered vertically)
                    setHorizontalAlignment(SwingConstants.CENTER);
                    setVerticalAlignment(SwingConstants.CENTER);
                    

                    if (row == 1 || row == 0) {
                        Object statusValue = table.getValueAt(row, 3);
                        
                        cell.setBackground(lightGreen);  // Set background to green if status is "True"
                    } else {
                        cell.setBackground(lightRed);  // Keep other columns with a default white background
                    }

                    return cell;
                }
            };
      
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        centerRenderer.setVerticalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);  // Candidate ID column
        table.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);  // Candidate Name column
        table.getColumnModel().getColumn(2).setCellRenderer(centerRenderer); 
        

        // Adjust column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(3 * totalWidth / 15); // Candidate ID column
        table.getColumnModel().getColumn(1).setPreferredWidth(5 * totalWidth / 15); // Candidate Name column
        table.getColumnModel().getColumn(2).setPreferredWidth(4 * totalWidth / 15); // Votes column
        table.getColumnModel().getColumn(3).setPreferredWidth(3 * totalWidth / 15); // Details button column



        if (table.getRowCount() == 0) {
            JLabel noCandidatesLabel = new JLabel("No Candidates Available", SwingConstants.CENTER);
            noCandidatesLabel.setForeground(Color.RED);
            noCandidatesLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 32));
            add(noCandidatesLabel);
        } else {
            add(table, BorderLayout.CENTER);
        }
    }

    // Method to handle the Details action
    private void handleDetails(String candidateId) {
        JOptionPane.showMessageDialog(this, "Showing details for candidate with ID: " + candidateId);
        // Add logic to show candidate details here
    }

   
}
