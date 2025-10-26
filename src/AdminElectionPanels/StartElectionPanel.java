package AdminElectionPanels;

import CustomizedComponents.loadCustomFonts;
import CustomizedComponents.roundedBorder;
import CustomizedComponents.roundedButton;
import CustomizedComponents.roundedPanel;
import CustomizedComponents.roundedTextField;
import Functions.FetchData;
import MainFrames.DBConnection;
import java.awt.BorderLayout;
import java.sql.Connection;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.GroupLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.SwingConstants;
import javax.swing.border.Border;


public class StartElectionPanel extends roundedPanel{
    
    String election_id;
    String admin_id;
    String admin_name;
    String election_name;
    String title;
    String year = getCurrentYear();
    String nom_start_date;
    String nom_end_date;
    String vote_start_date;
    String vote_end_date;
    String exp_date;
    String published = "0";
    Connection conn = null;
    
    public static String getCurrentYear() {
        // Get the current date
        LocalDate currentDate = LocalDate.now();
        // Extract the year and convert it to a string
        return String.valueOf(currentDate.getYear());
    }
    
    public boolean isFieldsEmpty(JTextField[] fields) {
        for (JTextField field : fields) {
            if (field.getText().trim().isEmpty()) {
                return true;  // Return true if any JTextField is empty
            }
        }
        return false;  // Return false if none are empty
    }
    
    public String getAdminId(){
        return admin_id;
    }
    
     public void removeAllComponents(){
        removeAll();
    }

    public StartElectionPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor, String admin_id)
    {
       
        super(layout, radius, bgColor, fgColor);
        setPreferredSize(new Dimension(1125, 595)); // Left Panel Size
        setOpaque(false); // Make it transparent so only the rounded panel shows   
        setBorder(null);
        this.admin_id = admin_id;     
  
        FetchData data = new FetchData();
        
        // Load SF Pro Rounded Font
        new loadCustomFonts("/assets/SF-Pro-Rounded-Regular.otf");
        
        // Define colors
        Color darkBlue = new Color(19, 26, 74);
        Color lightGray = new Color(237, 238, 255);
        Color Gray = new Color(83, 88, 123);
        Color lightBlue = new Color(115, 194, 251);
        Color green = new Color(0, 128, 0);
        Color darkGreen = new Color(15, 77, 15);
        Color red = new Color(198,19,27);
        Color darkRed = new Color(204,0,0);
        Color teal = new Color(0,128,128);
        Color darkTeal = new Color(10,92,92);
        Color orange = new Color(255, 165, 0);
        Color darkOrange = new Color(220, 120, 20);
        Color gold = new Color(218,165,32);
        Color darks = new Color(200, 145, 48);
        Color marine = new Color(0, 71, 171);
        Color sky = new Color(167, 187, 203);
        
        Dimension dimension = new Dimension(1125, 80);
    
        Border emptyBorder = BorderFactory.createEmptyBorder(0, 0, 0, 0);
        Border emptyBorder2 = BorderFactory.createEmptyBorder(11, 0, 0, 0);
        roundedBorder blueBorder = new roundedBorder(20,darkBlue, new Insets(0,0,0,0));
        roundedBorder blueInsetsBorder = new roundedBorder(20, darkBlue, new Insets(5, 5, 5, 5));
        
        JLabel existedElectionLabel = new JLabel("",SwingConstants.LEFT);
        existedElectionLabel.setForeground(marine);
        existedElectionLabel.setPreferredSize(new Dimension(1110,450));
        existedElectionLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 28));
        existedElectionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        existedElectionLabel.setBackground(sky);
        existedElectionLabel.setVisible(false); 
        
        JLabel successLabel = new JLabel("Your Election Has Successfully Started "); //Set Text
        successLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 50)); // Set Font
        successLabel.setForeground(darkBlue); // Set text color to dark blue
        successLabel.setBorder(BorderFactory.createEmptyBorder(250, 0, 0, 0));
        successLabel.setVisible(false);
        
        JLabel successLabel2 = new JLabel("You Can Manage it from Other Sections ", SwingConstants.CENTER); //Set Text
        successLabel2.setFont(new Font("SF Pro Rounded", Font.PLAIN, 25)); // Set Font
        successLabel2.setForeground(Gray); // Set text color to dark blue
        successLabel2.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 200));
        successLabel2.setVisible(false);

        JLabel formMainLabel = new JLabel("Election Form | General Information", SwingConstants.CENTER); //Set Text
        formMainLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 35)); // Set Font
        formMainLabel.setForeground(marine); // Set text color to dark blue
        formMainLabel.setVisible(true);

        
        
        /*if (data.isAnyElectionNotPublished()){
            String[] electionInfo = data.getElectionDetailsNotPublished();
            removeAll();
            existedElectionLabel.setText("<html>There is Already a Running Election"
                    + "<br><br>Election ID: "+ electionInfo[0] 
                    +"<br>Election Name: "+ electionInfo[1] 
                    +"<br>Election End Date: "+ electionInfo[2] +"</html>");
            existedElectionLabel.setVisible(true);
            add(existedElectionLabel);
            revalidate();
            repaint();
        }
        else {*/
        
            
          
            JLabel idLabel = new JLabel("Club ID",SwingConstants.LEFT); //Set Text
            idLabel.setForeground(marine); // Set Foreground Color
            idLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font

            JLabel nameLabel = new JLabel("Club Name",SwingConstants.LEFT); //Set Text
            nameLabel.setForeground(marine); // Set Foreground Color
            nameLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font

            JLabel typeLabel = new JLabel("Club Type",SwingConstants.LEFT); //Set Text
            typeLabel.setForeground(marine); // Set Foreground Color
            typeLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font

            JLabel memberLabel = new JLabel("Members Number",SwingConstants.LEFT); //Set Text
            memberLabel.setForeground(marine); // Set Foreground Color
            memberLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            
            JLabel campusLabel = new JLabel("Campus",SwingConstants.LEFT); //Set Text
            campusLabel.setForeground(marine); // Set Foreground Color
            campusLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
        
              
            
            
            
            
            JPanel topPanel = new JPanel();
            topPanel.setPreferredSize(new Dimension(1110, 90));
            topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.X_AXIS));
            topPanel.setBackground(Color.WHITE);
            topPanel.setVisible(true);

            topPanel.add(Box.createHorizontalStrut(300));
            topPanel.add(formMainLabel);

            
            add(topPanel);
            
            roundedPanel mainPanel = new roundedPanel(30, lightGray, lightGray);
            mainPanel.setPreferredSize(new Dimension(850, 410));
            mainPanel.setOpaque(false);
            mainPanel.setVisible(true);
            mainPanel.setBorder(null);
            GroupLayout groupLayout = new GroupLayout(mainPanel);
            mainPanel.setLayout(groupLayout);
            mainPanel.setAlignmentY(Component.CENTER_ALIGNMENT);
            groupLayout.setAutoCreateGaps(true);
            groupLayout.setAutoCreateContainerGaps(true);
            
            roundedPanel leftPanel = new roundedPanel(30, lightGray, lightGray);
            leftPanel.setMaximumSize(new Dimension(450, 350));
            leftPanel.setOpaque(false);
            leftPanel.setVisible(true);
            leftPanel.setAlignmentY(Component.CENTER_ALIGNMENT);
            GroupLayout leftGroupLayout = new GroupLayout(leftPanel);
            leftPanel.setLayout(leftGroupLayout);
            leftGroupLayout.setAutoCreateGaps(true);
            leftGroupLayout.setAutoCreateContainerGaps(true);
            
            roundedPanel rightPanel = new roundedPanel(30, lightGray, lightGray);
            rightPanel.setMaximumSize(new Dimension(450, 350));
            rightPanel.setOpaque(false);
            rightPanel.setVisible(true);
            rightPanel.setAlignmentY(Component.CENTER_ALIGNMENT);
            GroupLayout rightGroupLayout = new GroupLayout(rightPanel);
            rightPanel.setLayout(rightGroupLayout);
            rightGroupLayout.setAutoCreateGaps(true);
            rightGroupLayout.setAutoCreateContainerGaps(true);
                
  
            JPanel headerPanel = new JPanel();
            headerPanel.setPreferredSize(new Dimension(1119,40));
            headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.X_AXIS));
            headerPanel.setBackground(Color.WHITE);
            headerPanel.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, darkBlue));
            headerPanel.setVisible(true);
            headerPanel.add(Box.createHorizontalStrut(105));
            headerPanel.add(idLabel);
            headerPanel.add(Box.createHorizontalStrut(135));
            headerPanel.add(nameLabel);
            headerPanel.add(Box.createHorizontalStrut(120));
            headerPanel.add(typeLabel);  
            headerPanel.add(Box.createHorizontalStrut(95));
            headerPanel.add(memberLabel); 
            headerPanel.add(Box.createHorizontalStrut(100));
            headerPanel.add(campusLabel); 
            
            JPanel clubPanel = new JPanel();
            clubPanel.setPreferredSize(new Dimension(1100, 370));
            clubPanel.setLayout(new FlowLayout());
            clubPanel.setBackground(Color.WHITE);
            clubPanel.setBorder(null);
            clubPanel.setVisible(true);

            JPanel bottomPanel = new JPanel();
            bottomPanel.setPreferredSize(new Dimension(1110, 90));
            bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.X_AXIS));
            bottomPanel.setBackground(Color.WHITE);
            bottomPanel.setBorder(null);
            bottomPanel.setVisible(true);
            
            
            
            
            
            
            
            JLabel adminNameLabel = new JLabel("  Admin Name: ", SwingConstants.CENTER); //Set Text
            adminNameLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            adminNameLabel.setForeground(darkBlue); // Set text color to dark blue
            adminNameLabel.setPreferredSize(new Dimension(120, 80));
            adminNameLabel.setBorder(emptyBorder2);
            adminNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            roundedTextField adminNameField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(Gray, 2)); //Set Text
            adminNameField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            adminNameField.setPreferredSize(new Dimension(120, 80)); // Set Size
            adminNameField.setBackground(Color.WHITE); //Set Background Color
            adminNameField.setHorizontalAlignment(SwingConstants.CENTER);
            adminNameField.setBorder(BorderFactory.createLineBorder(Gray, 1));
            adminNameField.setText(data.getFullNameById("ADMINISTRATOR", "admin_id", "first_name", "last_name", this.admin_id));
            adminNameField.setEditable(false);
            adminNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
     
            
            JLabel elecNameLabel = new JLabel("  Election Title: ", SwingConstants.CENTER); //Set Text
            elecNameLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            elecNameLabel.setForeground(darkBlue); // Set text color to dark blue
            elecNameLabel.setPreferredSize(new Dimension(120, 80));
            elecNameLabel.setBorder(emptyBorder2);
            elecNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
       

            roundedTextField elecNameField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            elecNameField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            elecNameField.setPreferredSize(new Dimension(120, 80)); // Set Size
            elecNameField.setBackground(Color.WHITE); //Set Background Color
            elecNameField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            elecNameField.setHorizontalAlignment(SwingConstants.CENTER);
            elecNameField.setEditable(true);
            elecNameField.setAlignmentX(Component.CENTER_ALIGNMENT);
      
            
            JLabel yearLabel = new JLabel("  Election year: ", SwingConstants.CENTER); //Set Text
            yearLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            yearLabel.setForeground(darkBlue); // Set text color to dark blue
            yearLabel.setPreferredSize(new Dimension(120, 80));
            yearLabel.setBorder(emptyBorder2);
            yearLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
     

            roundedTextField yearField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(Gray, 2)); //Set Text
            yearField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            yearField.setPreferredSize(new Dimension(120, 80)); // Set Size
            yearField.setBackground(Color.WHITE); //Set Background Color
            yearField.setBorder(BorderFactory.createLineBorder(Gray, 1));
            yearField.setHorizontalAlignment(SwingConstants.CENTER);
            yearField.setText(getCurrentYear());
            yearField.setEditable(false);
            yearField.setAlignmentX(Component.CENTER_ALIGNMENT);

            
            JLabel nomStartDateLabel = new JLabel("  Nomination Start Date: ", SwingConstants.CENTER); //Set Text
            nomStartDateLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            nomStartDateLabel.setForeground(darkBlue); // Set text color to dark blue
            nomStartDateLabel.setPreferredSize(new Dimension(120, 80));
            nomStartDateLabel.setBorder(emptyBorder2);
            nomStartDateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            


            roundedTextField nomStartDateField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            nomStartDateField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            nomStartDateField.setPreferredSize(new Dimension(120, 80)); // Set Size
            nomStartDateField.setBackground(Color.WHITE); //Set Background Color
            nomStartDateField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            nomStartDateField.setHorizontalAlignment(SwingConstants.CENTER);
            nomStartDateField.setEditable(true);
            nomStartDateField.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            

            
            JLabel nomEndDateLabel = new JLabel("  Nomination End Date: ", SwingConstants.CENTER); //Set Text
            nomEndDateLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            nomEndDateLabel.setForeground(darkBlue); // Set text color to dark blue
            nomEndDateLabel.setPreferredSize(new Dimension(120, 80));
            nomEndDateLabel.setBorder(emptyBorder2);
            nomEndDateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);


            roundedTextField nomEndDateField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            nomEndDateField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            nomEndDateField.setPreferredSize(new Dimension(120, 80)); // Set Size
            nomEndDateField.setBackground(Color.WHITE); //Set Background Color
            nomEndDateField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            nomEndDateField.setHorizontalAlignment(SwingConstants.CENTER);
            nomEndDateField.setEditable(true);
            nomEndDateField.setAlignmentX(Component.CENTER_ALIGNMENT);
            

            
            
            JLabel voteStartDateLabel = new JLabel("  Voting Start Date: ", SwingConstants.CENTER); //Set Text
            voteStartDateLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            voteStartDateLabel.setForeground(darkBlue); // Set text color to dark blue
            voteStartDateLabel.setPreferredSize(new Dimension(120, 80));
            voteStartDateLabel.setBorder(emptyBorder2);
            voteStartDateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);


            roundedTextField voteStartDateField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            voteStartDateField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            voteStartDateField.setPreferredSize(new Dimension(120, 80)); // Set Size
            voteStartDateField.setBackground(Color.WHITE); //Set Background Color
            voteStartDateField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            voteStartDateField.setHorizontalAlignment(SwingConstants.CENTER);
            voteStartDateField.setEditable(true);
            voteStartDateField.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            JLabel voteEndDateLabel = new JLabel("  Voting End Date: ", SwingConstants.CENTER); //Set Text
            voteEndDateLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            voteEndDateLabel.setForeground(darkBlue); // Set text color to dark blue
            voteEndDateLabel.setPreferredSize(new Dimension(120, 80));
            voteEndDateLabel.setBorder(emptyBorder2);
            voteEndDateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            

            roundedTextField voteEndDateField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            voteEndDateField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            voteEndDateField.setPreferredSize(new Dimension(120, 80)); // Set Size
            voteEndDateField.setBackground(Color.WHITE); //Set Background Color
            voteEndDateField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            voteEndDateField.setHorizontalAlignment(SwingConstants.CENTER);
            voteEndDateField.setEditable(true);
            voteEndDateField.setAlignmentX(Component.CENTER_ALIGNMENT);

            
            JLabel expDateLabel = new JLabel("  Expiration Date: ", SwingConstants.CENTER); //Set Text
            expDateLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
            expDateLabel.setForeground(darkBlue); // Set text color to dark blue
            expDateLabel.setPreferredSize(new Dimension(120, 80));
            expDateLabel.setBorder(emptyBorder2);
            expDateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);


            roundedTextField expDateField = new roundedTextField("", Color.GRAY, darkBlue, BorderFactory.createLineBorder(darkBlue, 2), BorderFactory.createLineBorder(darkBlue, 2)); //Set Text
            expDateField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            expDateField.setPreferredSize(new Dimension(120, 80)); // Set Size
            expDateField.setBackground(Color.WHITE); //Set Background Color
            expDateField.setBorder(BorderFactory.createLineBorder(darkBlue, 2));
            expDateField.setHorizontalAlignment(SwingConstants.CENTER);
            expDateField.setEditable(true);
            expDateField.setAlignmentX(Component.CENTER_ALIGNMENT);


            leftGroupLayout.setHorizontalGroup(leftGroupLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(leftGroupLayout.createSequentialGroup()
                    .addGroup(leftGroupLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(adminNameLabel)
                        .addComponent(elecNameLabel)
                        .addComponent(yearLabel)
                        .addComponent(nomStartDateLabel)
                        .addComponent(nomEndDateLabel)
                        .addComponent(voteStartDateLabel)
                        .addComponent(voteEndDateLabel)
                        .addComponent(expDateLabel))
                )
            );

            leftGroupLayout.setVerticalGroup(leftGroupLayout.createSequentialGroup()
                .addComponent(adminNameLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(elecNameLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(yearLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nomStartDateLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nomEndDateLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(voteStartDateLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(voteEndDateLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(expDateLabel)
            );


            rightGroupLayout.setHorizontalGroup(rightGroupLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(rightGroupLayout.createSequentialGroup()
                    .addGroup(rightGroupLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(adminNameField)
                        .addComponent(elecNameField)                            
                        .addComponent(yearField)
                        .addComponent(nomStartDateField)
                        .addComponent(nomEndDateField)
                        .addComponent(voteStartDateField)
                        .addComponent(voteEndDateField)
                        .addComponent(expDateField))
                )
            );

            rightGroupLayout.setVerticalGroup(rightGroupLayout.createSequentialGroup()
                .addGap(20)
                .addComponent(adminNameField)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(elecNameField)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(yearField)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nomStartDateField)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nomEndDateField)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(voteStartDateField)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(voteEndDateField)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(expDateField)
            );


            groupLayout.setHorizontalGroup(groupLayout.createSequentialGroup()
                .addComponent(leftPanel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rightPanel)
            );

            groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(leftPanel)
                .addComponent(rightPanel)
            );
            
            add(mainPanel);
            add(bottomPanel);
            //Empty credenials Label
            JLabel credsEmptyLabel = new JLabel("      *Please fill all Fields", SwingConstants.CENTER);  // Set Text
            credsEmptyLabel.setForeground(Color.RED); // Set Foreground Color
            credsEmptyLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 16));  // Set Font
            credsEmptyLabel.setVisible(false); // Set Visibility At First to False
            credsEmptyLabel.setAlignmentX(BOTTOM_ALIGNMENT);
            
            // Next Button
            roundedButton nextButton = new roundedButton("Next", 20, marine, Color.WHITE); // Set text
            nextButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
            nextButton.setForeground(Color.WHITE); // Set button text color to white
            nextButton.setMaximumSize(new Dimension(120, 60)); // Set button size with 30 pixels height
            
            
            // Add Button
            roundedButton addButton = new roundedButton("Add", 20, green, green); // Set text
            addButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
            addButton.setForeground(Color.WHITE); // Set button text color to white
            addButton.setMaximumSize(new Dimension(120, 60)); // Set button size with 30 pixels height

            // Remove Button
            roundedButton removeButton = new roundedButton("Remove", 20, red, darkRed); // Set text
            removeButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
            removeButton.setForeground(Color.WHITE); // Set button text color to white
            removeButton.setMaximumSize(new Dimension(120, 60)); // Set button size with 30 pixels height

            // Previous Button
            roundedButton previousButton = new roundedButton("Previous", 20, marine, Color.WHITE); // Set text
            previousButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
            previousButton.setForeground(Color.WHITE); // Set button text color to white
            previousButton.setMaximumSize(new Dimension(120, 60)); // Set button size with 30 pixels height
            
             // Submit Button
            roundedButton submitButton = new roundedButton("Submit", 20, marine, Color.WHITE); // Set text
            submitButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
            submitButton.setForeground(Color.WHITE); // Set button text color to white
            submitButton.setMaximumSize(new Dimension(120, 60)); // Set button size with 30 pixels height
            
            
            StartClubPanel clubs = new StartClubPanel(new FlowLayout(FlowLayout.CENTER, 0, 0), 30, Color.WHITE, Color.WHITE, this.admin_id);
            clubs.setBorder(blueBorder);
            clubPanel.add(clubs);
            
            bottomPanel.add(Box.createHorizontalStrut(500));     
            bottomPanel.add(nextButton);
            bottomPanel.add(credsEmptyLabel);
            
            
            
            
            nextButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {

                    credsEmptyLabel.setVisible(false);

                    JTextField[] electionRemoveFields = {
                        nomEndDateField, nomStartDateField, expDateField, voteEndDateField, voteStartDateField,
                        elecNameField, adminNameField, yearField
                    };

                    if (isFieldsEmpty(electionRemoveFields)){
                        credsEmptyLabel.setVisible(true);
                        return; // Exit early to prevent further processing
                    }
  
                    removeAll();

                    formMainLabel.setText("Election Form | Clubs Information");


                    bottomPanel.removeAll();
                    bottomPanel.add(Box.createHorizontalStrut(10));
                    bottomPanel.add(previousButton);
                    bottomPanel.add(Box.createHorizontalStrut(315)); 
                    bottomPanel.add(addButton);
                    bottomPanel.add(Box.createHorizontalStrut(20));
                    bottomPanel.add(removeButton);
                    bottomPanel.add(Box.createHorizontalStrut(315)); 
                    bottomPanel.add(submitButton);
                    bottomPanel.add(Box.createHorizontalStrut(10));
                    
                    add(topPanel);
                    add(headerPanel);
                    add(clubPanel);
                    add(bottomPanel);
 
                    revalidate();
                    repaint();

                }
            });
            previousButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {

                    credsEmptyLabel.setVisible(false);
                   
                    removeAll();

                    formMainLabel.setText("Election Form | General Information");
                    
                    bottomPanel.removeAll();
                    bottomPanel.add(Box.createHorizontalStrut(500));     
                    bottomPanel.add(nextButton);
                    bottomPanel.add(credsEmptyLabel);
                    
                    add(topPanel);
                    add(mainPanel);
                    add(bottomPanel);
                    
                    revalidate();
                    repaint();

                }
            });
            addButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {
                    clubs.addRow();
                }
            });
            removeButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {
                    clubs.removeRow();
                }
            });
            submitButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {
                    
 
                    credsEmptyLabel.setVisible(false);


                    conn = DBConnection.getConnection();
                    String admin_id = getAdminId();
                    String title = elecNameField.getText();
                    String year = getCurrentYear();
                    String nomStartDate = nomStartDateField.getText();
                    String nomEndDate = nomEndDateField.getText();
                    String voteStartDate = voteStartDateField.getText();
                    String voteEndDate = voteEndDateField.getText();
                    String expDate = expDateField.getText();
                    String published = "0";
                    String isNominating = "0";
                    String isVoting = "0";
                    String isRunning = "0";
                    String isValid = "1";
                    
                    String[] info = {admin_id, title, year, nomStartDate, nomEndDate,
                        voteStartDate,voteEndDate, expDate, published, isNominating, isVoting, isRunning, isValid};
                    boolean success = data.submitElection(info);
                    boolean success2 = clubs.submitClubs();
                    if (success && success2) {
                        System.out.println("Success election");
                        removeAll();
                        revalidate();
                        repaint();
                        add(successLabel);
                        add(successLabel2);
                        successLabel.setVisible(true);
                        successLabel2.setVisible(true);
                        revalidate();
                        repaint();
                    }
                }
            });

        }

    }
//}