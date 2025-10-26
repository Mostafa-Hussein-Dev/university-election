
package StudentElectionPanels;

import AdminElectionPanels.ClubVotingTablePanel;
import CustomizedComponents.loadCustomFonts;
import CustomizedComponents.roundedBorder;
import CustomizedComponents.roundedButton;
import CustomizedComponents.roundedPanel;
import Functions.FetchData;
import MainFrames.DBConnection;
import StudentPanels.ViewElectionPanel;
import static StudentPanels.ViewElectionPanel.getCurrentYear;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.GroupLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;


public class StudentVotingPanel extends roundedPanel{
    
    String id;    
    String election_id;
    String[] clubs_id;
    
    private JScrollPane scrollPane;
    private JPanel clubTablesPanel;
    private ClubVotingTablePanel[] clubTables;
    
    public StudentVotingPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor, String id) {
        super(layout, radius, bgColor, fgColor);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.id = id;
        
        FetchData data = new FetchData();
        String[] election_id = data.getRunningElectionsID();
        this.election_id = election_id[0];
        this.clubs_id = data.getClubsIdByElection(this.election_id);
        
        // Load SF Pro Rounded Font
        new loadCustomFonts("/assets/SF-Pro-Rounded-Regular.otf");
        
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
        
        Dimension dimension = new Dimension(1125, 80);
    
        Border emptyBorder = BorderFactory.createEmptyBorder(0, 0, 0, 0);
        Border emptyBorder2 = BorderFactory.createEmptyBorder(11, 0, 0, 0);
        roundedBorder blueBorder = new roundedBorder(20,darkBlue, new Insets(0,0,0,0));
        roundedBorder blueInsetsBorder = new roundedBorder(20, darkBlue, new Insets(5, 5, 5, 5));
        
        
        setPreferredSize(new Dimension(1180, 690));// Left Panel Size
        setBorder(null);
        setOpaque(false); // Make it transparent so only the rounded panel shows
       
       
      
        
        
        
        ViewElectionPanel view = new ViewElectionPanel(new FlowLayout(FlowLayout.CENTER, 0, 0), 30, Color.WHITE, Color.WHITE, id);

        clubTablesPanel = new JPanel();
        clubTablesPanel.setBackground(Color.WHITE);
        clubTablesPanel.setBorder(null);
        clubTablesPanel.setMaximumSize(new Dimension(1110,200));
        clubTablesPanel.setLayout(new BoxLayout(clubTablesPanel, BoxLayout.Y_AXIS));
        System.out.println(clubs_id.length);
        clubTables = new ClubVotingTablePanel[clubs_id.length];
        
        for (int i = 0; i < clubs_id.length; i++) {
        String club_id = clubs_id[i];
        String club_name = data.getNameById("CLUB", "club_id", "name", club_id);

        // Create a new formMainLabel for each club
        JLabel formMainLabel = new JLabel(club_name + " Club Candidates", SwingConstants.CENTER);
        formMainLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 40));
        formMainLabel.setForeground(marine);
        formMainLabel.setBackground(Color.WHITE);
        formMainLabel.setVisible(true);

        // Wrap formMainLabel in a panel with horizontal glue for centering
        JPanel labelPanel = new JPanel();
        labelPanel.setLayout(new BoxLayout(labelPanel, BoxLayout.X_AXIS));
        labelPanel.setBackground(Color.WHITE);
        labelPanel.add(Box.createHorizontalGlue());  // Add space on the left
        labelPanel.add(formMainLabel);  // Add the label
        labelPanel.add(Box.createHorizontalGlue());  // Add space on the right

        // Create a new headerPanel for each club
        JPanel headerPanel = new JPanel();
        headerPanel.setMaximumSize(new Dimension(1090, 80));
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.X_AXIS));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(null);
        headerPanel.setVisible(true);

        // Add candidate ID and Name labels to headerPanel
        JLabel idLabel = new JLabel("Candidate ID", SwingConstants.LEFT);
        idLabel.setForeground(marine);
        idLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 25));

        JLabel nameLabel = new JLabel("Candidate Name", SwingConstants.LEFT);
        nameLabel.setForeground(marine);
        nameLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 25));

        headerPanel.add(Box.createHorizontalStrut(90));
        headerPanel.add(idLabel);
        headerPanel.add(Box.createHorizontalStrut(240));
        headerPanel.add(nameLabel);

        // Initialize each ClubVotingTable with club_id
        clubTables[i] = new ClubVotingTablePanel(30, club_id);

        // Add the centered formMainLabel, headerPanel, and table to the clubTablesPanel
        clubTablesPanel.add(Box.createVerticalStrut(40));
        clubTablesPanel.add(labelPanel);
        clubTablesPanel.add(Box.createVerticalStrut(40));
        clubTablesPanel.add(headerPanel);
        clubTablesPanel.add(clubTables[i]);
    }
        
        scrollPane = new JScrollPane(clubTablesPanel);
        scrollPane.setBackground(Color.WHITE);
        scrollPane.setBorder(null);
        scrollPane.setPreferredSize(new Dimension(1110, 2000));
        
        
        
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setPreferredSize(new Dimension(1110, 80));
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.X_AXIS));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(null);
        bottomPanel.setVisible(true);
                
        add(view);
        
        add(bottomPanel);
        
        
        // Next Button
        roundedButton nextButton = new roundedButton("Vote", 20, gold, Color.WHITE); // Set text
        nextButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        nextButton.setForeground(Color.WHITE); // Set button text color to white
        nextButton.setMaximumSize(new Dimension(250, 60)); // Set button size with 30 pixels height

        // Previous Button
        roundedButton previousButton = new roundedButton("Previous", 20, red, darkRed); // Set text
        previousButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        previousButton.setForeground(Color.WHITE); // Set button text color to white
        previousButton.setMaximumSize(new Dimension(250, 60)); // Set button size with 30 pixels height

         // Submit Button
        roundedButton submitButton = new roundedButton("Cast Vote", 20,gold, darkGold); // Set text
        submitButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        submitButton.setForeground(Color.WHITE); // Set button text color to white
        submitButton.setMaximumSize(new Dimension(250, 60)); // Set button size with 30 pixels height

             
        bottomPanel.add(nextButton);
        
                    
            
            nextButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {
                    
  
                    removeAll();
             

                    bottomPanel.removeAll();
                    bottomPanel.add(previousButton);
                    bottomPanel.add(Box.createHorizontalStrut(650)); 
                    bottomPanel.add(submitButton);
                    
                    add(scrollPane);
                    add(Box.createVerticalStrut(30));
                    add(bottomPanel);
                    add(Box.createVerticalStrut(30));
                    revalidate();
                    repaint();

                }
            });
            previousButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {

                    removeAll();

                    bottomPanel.removeAll();     
                    bottomPanel.add(nextButton);

                    
                    add(view);
                    add(bottomPanel);
                    
                    revalidate();
                    repaint();

                }
            });

            submitButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {
   
  JLabel nominatedLabel = new JLabel("<html><center>Vote Sent Successfully</html>", SwingConstants.CENTER); //Set Text
        nominatedLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 50)); // Set Font
        nominatedLabel.setForeground(gold); // Set text color to dark blue
        nominatedLabel.setPreferredSize(new Dimension(1160,60));
        nominatedLabel.setVisible(false);
         
            removeAll();
            add(nominatedLabel);
            
            nominatedLabel.setVisible(true);
            
            revalidate();
            repaint();
            
    
                   
                    
                    
                    
                    
                }
            });


    }
}
