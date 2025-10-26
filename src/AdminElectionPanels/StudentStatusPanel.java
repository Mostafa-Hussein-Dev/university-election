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
import static java.awt.Component.BOTTOM_ALIGNMENT;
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
import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicComboBoxEditor;
import javax.swing.plaf.basic.BasicComboBoxUI;


public class StudentStatusPanel extends roundedPanel{
    

    String admin_id;
    String election;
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

    public StudentStatusPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor, String admin_id)
    {
       
        super(layout, radius, bgColor, fgColor);
        setPreferredSize(new Dimension(1125, 595)); // Left Panel Size
        setOpaque(false); // Make it transparent so only the rounded panel shows   
        
        this.admin_id = admin_id;     
  
        FetchData data = new FetchData();
        
        // Load SF Pro Rounded Font
        new loadCustomFonts("/assets/SF-Pro-Rounded-Regular.otf");
        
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
        Color gold = new Color(218,165,32);
        Color darkGold = new Color(200, 145, 48);
        Color lightRed = new Color(244, 179, 180);
        Color lightGreen = new Color(198, 238, 174);
        Color marine = new Color(0, 71, 171);
        
        Dimension dimension = new Dimension(1125, 80);
        
        
    
        Border emptyBorder = BorderFactory.createEmptyBorder(0, 0, 0, 0);
        Border emptyBorder2 = BorderFactory.createEmptyBorder(0, 50, 0, 50);
        roundedBorder blueBorder = new roundedBorder(20,darkBlue, new Insets(0,0,0,0));
        roundedBorder blueInsetsBorder = new roundedBorder(20, darkBlue, new Insets(20, 20, 20, 20));
        
        //Loading Rounded Borders with Specific Colors
        roundedBorder grayBorder = new roundedBorder(20,Color.GRAY, new Insets(21,21,22,20));
        
        JLabel successLabel = new JLabel("", SwingConstants.CENTER); //Set Text
        successLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 26)); // Set Font
        successLabel.setForeground(darkGreen); // Set text color to dark blue
        successLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        successLabel.setBorder(null);
        successLabel.setVisible(true);
        
        JLabel failLabel = new JLabel("There Is No Vote Under This Student ID", SwingConstants.CENTER); //Set Text
        failLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 26)); // Set Font
        failLabel.setForeground(darkRed); // Set text color to dark blue
        failLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        failLabel.setBorder(null);
        failLabel.setVisible(true);

        JLabel formMainLabel = new JLabel("<html><center>Check Student Vote Status<html> ", SwingConstants.CENTER); //Set Text
        formMainLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 35)); // Set Font
        formMainLabel.setForeground(marine); // Set text color to dark blue
        formMainLabel.setVisible(true);      
        
        // Student ID field
        roundedTextField studentIdField = new roundedTextField("ID", Color.GRAY, darkBlue, grayBorder, blueBorder); //Set Text
        studentIdField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 18)); //Set Font
        studentIdField.setMaximumSize(new Dimension(300,70)); // Set Size
        studentIdField.setForeground(Color.WHITE); //Set Background Color
        studentIdField.setBorder(BorderFactory.createLineBorder(darkBlue,2));

        // Election dropdown
        String[] election1 = {"Select Election"};
        String[] election2 = data.getElectionByAdminID(this.admin_id);
        ArrayList<String> list = new ArrayList<>(Arrays.asList(election1));
        list.addAll(Arrays.asList(election2));
        String[] elections = list.toArray(new String[0]);
        JComboBox<String> electionComboBox = new JComboBox<>(elections);  //Set Text
        electionComboBox.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); // Set Font
        electionComboBox.setBackground(Color.WHITE); // Set Background Color
        electionComboBox.setForeground(darkBlue); // Set Foreground Color
        electionComboBox.setMaximumSize(new Dimension(300, 70));
        electionComboBox.setBorder(BorderFactory.createLineBorder(darkBlue,2));
        electionComboBox.setUI(new BasicComboBoxUI() { // Removing Inner Borders
            @Override
            protected JButton createArrowButton() {
                JButton button = super.createArrowButton();
                button.setBorder(BorderFactory.createEmptyBorder());
                button.setContentAreaFilled(false);
                return button;
            }
        });
        if (electionComboBox.isEditable()) {
            electionComboBox.setEditor(new BasicComboBoxEditor() {
                @Override
                protected JTextField createEditorComponent() {
                    JTextField editor = super.createEditorComponent();
                    editor.setBorder(BorderFactory.createEmptyBorder());
                    return editor;
                }
            });
        }
        electionComboBox.addActionListener(new ActionListener() { // Combo Box Action Listener
            @Override
            public void actionPerformed(ActionEvent e) {

                //Deleting "Role" Option after first Selection
                if (electionComboBox.getSelectedIndex() != 0 && electionComboBox.getItemAt(0) == "Select Election")
                { electionComboBox.removeItemAt(0);}
                
                election = data.getIdbyName(conn, "ELECTION", "title", "election_id", (String) electionComboBox.getSelectedItem());
            }
        });
        electionComboBox.requestFocus(); // giving Focus to Combo Box

        //Check Button
        roundedButton checkButton = new roundedButton("Check Student Vote Status", 20, marine, Color.WHITE); // Set text
        checkButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        checkButton.setForeground(Color.WHITE); // Set button text color to white
        checkButton.setMaximumSize(new Dimension(300, 70)); // Set button size with 30 pixels height
        
        //Back Button
        roundedButton backFailButton = new roundedButton("Back", 20, marine, marine); // Set text
        backFailButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        backFailButton.setForeground(Color.WHITE); // Set button text color to white
        backFailButton.setMaximumSize(new Dimension(300, 70)); // Set button size with 30 pixels height
        
                //Back Button
        roundedButton backSuccessButton = new roundedButton("Back", 20, marine, marine); // Set text
        backSuccessButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        backSuccessButton.setForeground(Color.WHITE); // Set button text color to white
        backSuccessButton.setMaximumSize(new Dimension(300, 70)); // Set button size with 30 pixels height
        
        JPanel emptyPanel = new JPanel();
        emptyPanel.setPreferredSize(new Dimension(1125, 200));
        emptyPanel.setBackground(Color.WHITE);
        emptyPanel.setBorder(blueBorder);
        emptyPanel.setVisible(true);
              
        JPanel topPanel = new JPanel();
        topPanel.setPreferredSize(new Dimension(1125, 50));
        topPanel.setLayout(new FlowLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.setVisible(true);
        topPanel.setAlignmentY(Component.CENTER_ALIGNMENT);
        topPanel.add(formMainLabel);

        add(topPanel);

        roundedPanel mainPanel = new roundedPanel(30, Color.WHITE, Color.WHITE);
        mainPanel.setPreferredSize(new Dimension(700, 400));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setOpaque(false);
        mainPanel.setVisible(true);
        mainPanel.setAlignmentY(Component.CENTER_ALIGNMENT);
    
        
        roundedPanel successPanel = new roundedPanel(30, lightGreen, lightGreen);
        successPanel.setPreferredSize(new Dimension(600, 200));
        successPanel.setLayout(new BoxLayout(successPanel, BoxLayout.Y_AXIS));
        successPanel.setBackground(lightGray);
        successPanel.setVisible(true);
        successPanel.setOpaque(false);
        
        successLabel.setText("The Student Has Voted Successfully");
        successPanel.add(Box.createVerticalStrut(40));
        successLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        successPanel.add(successLabel);
        
        successPanel.add(Box.createVerticalStrut(20));
        backSuccessButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        successPanel.add(backSuccessButton);
        
        
        
        
        
        roundedPanel failPanel = new roundedPanel(30, lightRed, lightRed);
        failPanel.setPreferredSize(new Dimension(600, 200));
        failPanel.setLayout(new BoxLayout(failPanel, BoxLayout.Y_AXIS));
        failPanel.setBackground(lightGray);
        failPanel.setVisible(true);
        failPanel.setOpaque(false);

        failPanel.add(Box.createVerticalStrut(40));
        failLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        failPanel.add(failLabel);
        
        failPanel.add(Box.createVerticalStrut(20));
        backFailButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        failPanel.add(backFailButton);

        
        mainPanel.add(Box.createVerticalStrut(115));
        studentIdField.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(studentIdField);

        mainPanel.add(Box.createVerticalStrut(20));

        electionComboBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(electionComboBox);

        mainPanel.add(Box.createVerticalStrut(20));

        checkButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(checkButton);
  
        add(Box.createHorizontalStrut(40));
        add(mainPanel);
        
        

        //Empty credenials Label
        JLabel credsEmptyLabel = new JLabel("*Please Enter a Student ID", SwingConstants.CENTER);  // Set Text
        credsEmptyLabel.setForeground(Color.RED); // Set Foreground Color
        credsEmptyLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 16));  // Set Font
        credsEmptyLabel.setVisible(true); // Set Visibility At First to False
        credsEmptyLabel.setAlignmentX(BOTTOM_ALIGNMENT);

        //Role Error Label
        JLabel comboErrorLabel = new JLabel("*Please Enter a Valid Election",SwingConstants.CENTER); // Set Text
        comboErrorLabel.setForeground(Color.RED); // Set Foreground Color
        comboErrorLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 16)); // Set Font
        comboErrorLabel.setVisible(true); // Set Visibility At First to False
        comboErrorLabel.setPreferredSize(new Dimension(500,40));

            
        checkButton.addActionListener(new ActionListener() { // Add Action Lsitener
            public void actionPerformed(ActionEvent e) {


                credsEmptyLabel.setVisible(false);
                comboErrorLabel.setVisible(false);

                if ("ID".equals((String) studentIdField.getText()) || studentIdField.getText().isEmpty() ){
                    credsEmptyLabel.setVisible(true);
                    remove(mainPanel);
                    add(emptyPanel);
                    add(mainPanel);
                    mainPanel.removeAll();
                    
                    mainPanel.add(Box.createVerticalStrut(115));
                    studentIdField.setAlignmentX(Component.CENTER_ALIGNMENT);
                    mainPanel.add(studentIdField);

                    mainPanel.add(Box.createVerticalStrut(20));

                    electionComboBox.setAlignmentX(Component.CENTER_ALIGNMENT);
                    mainPanel.add(electionComboBox);

                    mainPanel.add(Box.createVerticalStrut(20));

                    checkButton.setAlignmentX(Component.CENTER_ALIGNMENT);
                    mainPanel.add(checkButton);
                    
                    mainPanel.add(Box.createVerticalStrut(10));
                    
                    credsEmptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                    mainPanel.add(credsEmptyLabel);

                    revalidate();
                    repaint();
                                                
                        return; // Exit early to prevent further processing
                    }
                    
                    if ("Select Election".equals((String) electionComboBox.getSelectedItem()) && !credsEmptyLabel.isVisible()) {
                        comboErrorLabel.setVisible(true);
                        remove(mainPanel);
                        add(emptyPanel);
                        add(mainPanel);
                        mainPanel.removeAll();
                        
                        mainPanel.add(Box.createVerticalStrut(115));
                        studentIdField.setAlignmentX(Component.CENTER_ALIGNMENT);
                        mainPanel.add(studentIdField);

                        mainPanel.add(Box.createVerticalStrut(20));

                        electionComboBox.setAlignmentX(Component.CENTER_ALIGNMENT);
                        mainPanel.add(electionComboBox);

                        mainPanel.add(Box.createVerticalStrut(20));

                        checkButton.setAlignmentX(Component.CENTER_ALIGNMENT);
                        mainPanel.add(checkButton);

                        mainPanel.add(Box.createVerticalStrut(10));

                        comboErrorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                        mainPanel.add(comboErrorLabel);

                        revalidate();
                        repaint();
                        
                        return; // Exit early to prevent further processing
                    }

                conn = DBConnection.getConnection();
                String stud_id = studentIdField.getText();
                String elec_id =  data.getIdbyName(conn, "ELECTION", "title", "election_id",(String) electionComboBox.getSelectedItem());
                System.out.println(stud_id);
                System.out.println(elec_id);
                boolean success = data.checkStudentVote(stud_id,elec_id);
                if (success) {
                    remove(mainPanel);
                    add(successPanel);
                    revalidate();
                    repaint();
                } else {
                    remove(mainPanel);
                    add(failPanel);
                    revalidate();
                    repaint();
                }
                    
            }
        });
        backFailButton.addActionListener(new ActionListener() { // Add Action Lsitener
            public void actionPerformed(ActionEvent e) {

                credsEmptyLabel.setVisible(false);
                comboErrorLabel.setVisible(false);
                
                removeAll();
                add(topPanel);
                add(mainPanel);
         
                revalidate();
                repaint();

            }
        });
        backSuccessButton.addActionListener(new ActionListener() { // Add Action Lsitener
            public void actionPerformed(ActionEvent e) {

                credsEmptyLabel.setVisible(false);
                comboErrorLabel.setVisible(false);
                
                removeAll();
                add(topPanel);
                add(mainPanel);
         
                revalidate();
                repaint();

            }
        });


    }
}