package StudentElectionPanels;

import CustomizedComponents.roundedBorder;
import CustomizedComponents.roundedButton;
import CustomizedComponents.roundedPanel;
import CustomizedComponents.roundedTextArea;
import CustomizedComponents.roundedTextField;
import MainFrames.DBConnection;
import Functions.FetchData;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.LayoutStyle;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicComboBoxEditor;
import javax.swing.plaf.basic.BasicComboBoxUI;

public class StudentNominationPanel extends roundedPanel {

    Connection conn = null;
    private String id;
    private String fname;
    private String lname;
    private String fullname = fname + " " + lname;
    private String age;
    private String address;
    private String phone;
    private String email;
    private String campus;
    private String faculity;
    private String major;
    private String year;
    private String credits;
    private String gpa;
    private String club;
    private String slogan;
    private String program;
    private String leadership;
    private String achieve;
    private String adminResponse = "N/A";
    private String[] club2;
    
    

    public static String getAge(String dobString) {
        // Define the format of the DOB string
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Parse the DOB string to LocalDate
        LocalDate dob = LocalDate.parse(dobString, formatter);

        // Get the current date
        LocalDate today = LocalDate.now();

        // Calculate the age
        Period period = Period.between(dob, today);
        return String.valueOf(period.getYears());
    }

    public static String getAcademicYear(String enrollmentYear) {
        LocalDate today = LocalDate.now();
        LocalDate enrollmentDate = LocalDate.of(Integer.parseInt(enrollmentYear), 10, 1);

        // Determine the start of the current academic year
        LocalDate academicYearStart = LocalDate.of(today.getYear(), 10, 1);
        if (today.isBefore(academicYearStart)) {
            // If today is before October 1st, use the previous academic yearstart date
            academicYearStart = LocalDate.of(today.getYear() - 1, 10, 1);
        }

        // Calculate the number of full academic years since enrollment
        int academicYear = today.getYear() - Integer.parseInt(enrollmentYear);

        // Ensure the academic year does not exceed the maximum of 5 years
        if (academicYear > 5) {
            academicYear = 5;
        }

        // Return the academic year as a string
        switch (academicYear) {
            case 1:
                return "1st";
            case 2:
                return "2nd";
            case 3:
                return "3rd";
            case 4:
                return "4th";
            case 5:
                return "5th";
            default:
                return "Unknown";
        }
    }
    
    public void fetchStudentData(String id) {
        
        this.conn = DBConnection.getConnection();
        FetchData data = new FetchData();
        String campusName = null;
        String faculityName = null;
        String majorName = null;
        this.id = id;

        String selectQuery = "SELECT student_id, first_name, last_name, DOB, address,"
                + "phone_number, email,campus_id, faculity_id, major_id, enrollment_year,"
                + "nb_credits, gpa FROM STUDENT WHERE student_id = ?";


        try (PreparedStatement stmt = conn.prepareStatement(selectQuery)) {
            stmt.setString(1, id); // Set the student ID parameter
            ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    //this.id = rs.getString(1);
                    this.fname = rs.getString(2);
                    this.lname = rs.getString(3);
                    this.fullname = this.fname + " " + this.lname;
                    this.age = getAge(rs.getString(4));
                    this.address = rs.getString(5);
                    this.phone = rs.getString(6);
                    this.email = rs.getString(7);
                    this.campus = rs.getString(8);
                    this.faculity = rs.getString(9);
                    this.major = rs.getString(10);
                    this.year = rs.getString(11);
                    this.credits = rs.getString(12);
                    this.gpa = rs.getString(13);

                    // Retrieve campus name
                    campusName = data.getNameById("CAMPUS", "campus_id", "campus_name", this.campus);

                    // Retrieve faculity name
                    faculityName = data.getNameById("FACULITY", "faculity_id", "faculity_name", this.faculity);

                    // Retrieve major name
                    majorName = data.getNameById("MAJOR", "major_id", "major_name", this.major);

                    // Update instance variables with fetched names
                    this.campus = campusName;
                    this.faculity = faculityName;
                    this.major = majorName;
                    
                }        
        }
        catch (SQLException ex) {
            ex.printStackTrace();
        }
        finally {
            try {
                // Closing Connection
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }           
        }  
    }
    
    public boolean isFieldsEmpty(JTextField[] fields) {
        for (JTextField field : fields) {
            if (field.getText().trim().isEmpty()) {
                return true;  // Return true if any JTextField is empty
            }
        }
        return false;  // Return false if none are empty
    }
    
    public void removeAllComponents(){
        removeAll();
    }
    
    public StudentNominationPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor, String id) {
        super(layout, radius, bgColor, fgColor);

        this.id = id;
 
        FetchData data = new FetchData();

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
        Color originalBg = darkBlue;
        Color selectedBg = lightGray;
        Color originalFg = lightGray;
        Color selectedFg = darkBlue;

        //Loading Rounded Borders with Specific Colors
        Border emptyBorder = BorderFactory.createEmptyBorder(11, 0, 0, 0);
        Border blueBorder =  BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(darkBlue, 1), BorderFactory.createEmptyBorder(15, 3, 15, 15));
        roundedBorder blueInsetsBorder = new roundedBorder(20, darkBlue, new Insets(20, 20, 20, 20));
        roundedBorder grayBorder = new roundedBorder(20, lightGray, new Insets(0, 0, 0, 0));

        setPreferredSize(new Dimension(1180, 700)); // Left Panel Size
        setBorder(null);
        setOpaque(false); // Make it transparent so only the rounded panel shows
        
        JLabel nominatedLabel = new JLabel("<html><center>Already Nominated! </html>", SwingConstants.CENTER); //Set Text
        nominatedLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 50)); // Set Font
        nominatedLabel.setForeground(darkBlue); // Set text color to dark blue
        nominatedLabel.setPreferredSize(new Dimension(1160,60));
        nominatedLabel.setVisible(false);

        
        JLabel nominatedLabel2 = new JLabel("", SwingConstants.CENTER); //Set Text
        nominatedLabel2.setFont(new Font("SF Pro Rounded", Font.PLAIN, 25)); // Set Font
        nominatedLabel2.setForeground(Gray); // Set text color to dark blue
        nominatedLabel2.setPreferredSize(new Dimension(1160,40));
        nominatedLabel2.setVisible(false);

        
        JLabel successLabel = new JLabel("Your Nomination Has Been Successfully Sent "); //Set Text
        successLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 50)); // Set Font
        successLabel.setForeground(green); // Set text color to dark blue
        successLabel.setVisible(false);
        
        JLabel successLabel2 = new JLabel("Come Later to see the admin response. ", SwingConstants.CENTER); //Set Text
        successLabel2.setFont(new Font("SF Pro Rounded", Font.PLAIN, 25)); // Set Font
        successLabel2.setForeground(darkBlue); // Set text color to dark blue
        successLabel2.setVisible(false);
        
        //Check Button
        roundedButton backButton = new roundedButton("Go Back", 20, darkBlue, lightGray); // Set text
        backButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        backButton.setForeground(Color.WHITE); // Set button text color to white
        backButton.setPreferredSize(new Dimension(300, 70)); // Set button size with 30 pixels height
        backButton.addActionListener(new ActionListener() { // Add Action Lsitener
            public void actionPerformed(ActionEvent e){
            removeAll();
            String status = data.getNominationResponseFromAdmin(id, "501");
            if (status != null && status.equals("1")) {
                adminResponse = "Approval";
                nominatedLabel2.setText("The Admin response is: " + adminResponse);
                System.out.println(nominatedLabel2.getText());
                nominatedLabel2.revalidate();
                nominatedLabel2.repaint();
                
            } else if (status != null && status.equals("0")) {
                adminResponse = "Rejection";
                nominatedLabel2.setText("The Admin response is: " + adminResponse);
                System.out.println(nominatedLabel2.getText());
                nominatedLabel2.revalidate();
                nominatedLabel2.repaint();
            } else if (status == null){
            
                nominatedLabel2.setText("There is no Admin response at the time, Log in later.");
                System.out.println(nominatedLabel2.getText());
                nominatedLabel2.revalidate();
                nominatedLabel2.repaint();
            }
            
            add(nominatedLabel);
            add(nominatedLabel2);
            
            nominatedLabel.setVisible(true);
            nominatedLabel2.setVisible(true);
            revalidate();
            repaint();
            }
        });
        
        fetchStudentData(this.id);
        System.out.println(this.id);
        System.out.println(this.fname);
        System.out.println(this.lname);
        System.out.println(this.age);
        System.out.println(this.address);
        System.out.println(this.phone);
        System.out.println(this.email);
        System.out.println(this.campus);
        System.out.println(this.faculity);
        System.out.println(this.major);
        System.out.println(this.year);
        System.out.println(this.credits);
        System.out.println(this.gpa);
        
        
        if (data.isNominated(this.id)){
           
            String status = data.getNominationResponseFromAdmin(this.id, "501");
            if (status != null && status.equals("1")) {
                this.adminResponse = "Approval";
                nominatedLabel2.setText("The Admin response is: " + this.adminResponse);
                System.out.println(nominatedLabel2.getText());
                nominatedLabel2.revalidate();
                nominatedLabel2.repaint();
                
            } else if (status != null && status.equals("0")) {
                this.adminResponse = "Rejection";
                nominatedLabel2.setText("The Admin response is: " + this.adminResponse);
                System.out.println(nominatedLabel2.getText());
                nominatedLabel2.revalidate();
                nominatedLabel2.repaint();
            } else if (status == null){
            
                nominatedLabel2.setText("There is no Admin response at the time, Log in later.");
                System.out.println(nominatedLabel2.getText());
                nominatedLabel2.revalidate();
                nominatedLabel2.repaint();
            }
            
            add(nominatedLabel);
            add(nominatedLabel2);
            nominatedLabel.setVisible(true);
            nominatedLabel2.setVisible(true);
            revalidate();
            repaint();
            
        }
       
        else {           
            JLabel formMainLabel = new JLabel("<html><center>Nomination Form | General Information</html>", SwingConstants.CENTER); //Set Text
            formMainLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 35)); // Set Font
            formMainLabel.setForeground(green); // Set text color to dark blue
            
            JPanel topPanel = new JPanel();
            topPanel.setPreferredSize(new Dimension(1125, 50));
            topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.X_AXIS));
            topPanel.setBackground(Color.WHITE);
            topPanel.setVisible(true);
            topPanel.add(formMainLabel);
            
            add(topPanel);
            
            
            roundedPanel mainPanel = new roundedPanel(30, lightGray, lightGray);
            mainPanel.setPreferredSize(new Dimension(1125, 500));
            mainPanel.setOpaque(false);
            mainPanel.setVisible(true);
            mainPanel.setBorder(null);
            GroupLayout groupLayout = new GroupLayout(mainPanel);
            mainPanel.setLayout(groupLayout);
            mainPanel.setAlignmentY(CENTER_ALIGNMENT);
            groupLayout.setAutoCreateGaps(true);
            groupLayout.setAutoCreateContainerGaps(true);
           
            roundedPanel leftPanel1 = new roundedPanel(30, lightGray, lightGray);
            leftPanel1.setPreferredSize(new Dimension(250, 350));
            leftPanel1.setOpaque(false);
            leftPanel1.setVisible(true);
            leftPanel1.setAlignmentY(Component.CENTER_ALIGNMENT);
            GroupLayout leftGroupLayout1 = new GroupLayout(leftPanel1);
            leftPanel1.setLayout(leftGroupLayout1);
            leftGroupLayout1.setAutoCreateGaps(true);
            leftGroupLayout1.setAutoCreateContainerGaps(true);
            
            roundedPanel rightPanel1 = new roundedPanel(30, lightGray, lightGray);
            rightPanel1.setPreferredSize(new Dimension(250, 350));
            rightPanel1.setOpaque(false);
            rightPanel1.setVisible(true);
            rightPanel1.setAlignmentY(Component.CENTER_ALIGNMENT);
            GroupLayout rightGroupLayout1 = new GroupLayout(rightPanel1);
            rightPanel1.setLayout(rightGroupLayout1);
            rightGroupLayout1.setAutoCreateGaps(true);
            rightGroupLayout1.setAutoCreateContainerGaps(true);
            
            roundedPanel leftPanel2 = new roundedPanel(30, lightGray, lightGray);
            leftPanel2.setPreferredSize(new Dimension(250, 350));
            leftPanel2.setOpaque(false);
            leftPanel2.setVisible(true);
            leftPanel2.setAlignmentY(Component.CENTER_ALIGNMENT);
            GroupLayout leftGroupLayout2 = new GroupLayout(leftPanel2);
            leftPanel2.setLayout(leftGroupLayout2);
            leftGroupLayout2.setAutoCreateGaps(true);
            leftGroupLayout2.setAutoCreateContainerGaps(true);
            
            roundedPanel rightPanel2 = new roundedPanel(30, lightGray, lightGray);
            rightPanel2.setPreferredSize(new Dimension(250, 350));
            rightPanel2.setOpaque(false);
            rightPanel2.setVisible(true);
            rightPanel2.setAlignmentY(Component.CENTER_ALIGNMENT);
            GroupLayout rightGroupLayout2 = new GroupLayout(rightPanel2);
            rightPanel2.setLayout(rightGroupLayout2);
            rightGroupLayout2.setAutoCreateGaps(true);
            rightGroupLayout2.setAutoCreateContainerGaps(true);
            
            add(mainPanel);
            
            JPanel bottomPanel = new JPanel();
            bottomPanel.setPreferredSize(new Dimension(1125, 60));
            bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.X_AXIS));
            bottomPanel.setBackground(Color.WHITE);
            bottomPanel.setBorder(null);
            bottomPanel.setVisible(true);
            

            JLabel idLabel = new JLabel("Student ID:", SwingConstants.LEFT); //Set Text
            idLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            idLabel.setForeground(darkBlue); // Set text color to dark blue
            idLabel.setBorder(null);
            idLabel.setMaximumSize(new Dimension(150, 50));

            roundedTextField idField = new roundedTextField("", Color.GRAY, darkBlue, blueBorder, blueBorder); //Set Text
            idField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            idField.setMaximumSize(new Dimension(200, 50)); // Set Size
            idField.setBackground(Color.WHITE); //Set Background Color
            idField.setBorder(blueBorder);
            idField.setHorizontalAlignment(SwingConstants.CENTER);
            idField.setText(this.id);
            idField.setEditable(false);
            
            JLabel fullNameLabel = new JLabel("Full Name:", SwingConstants.LEFT); //Set Text
            fullNameLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            fullNameLabel.setForeground(darkBlue); // Set text color to dark blue
            fullNameLabel.setBorder(emptyBorder);
            fullNameLabel.setMaximumSize(new Dimension(150, 50));
            
            roundedTextField fullNameField = new roundedTextField("", Color.GRAY, darkBlue, blueBorder, blueBorder); //Set Text
            fullNameField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            fullNameField.setMaximumSize(new Dimension(200, 50)); // Set Size
            fullNameField.setBackground(Color.WHITE); //Set Background Color
            fullNameField.setBorder(blueBorder);
            fullNameField.setHorizontalAlignment(SwingConstants.CENTER);
            fullNameField.setText(this.fullname);
            fullNameField.setEditable(false);

            JLabel ageLabel = new JLabel("Age:", SwingConstants.LEFT); //Set Text
            ageLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            ageLabel.setForeground(darkBlue); // Set text color to dark blue
            ageLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
            ageLabel.setMaximumSize(new Dimension(150, 50));
            
            roundedTextField AgeField = new roundedTextField("", Color.GRAY, darkBlue, blueBorder, blueBorder); //Set Text
            AgeField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            AgeField.setMaximumSize(new Dimension(200, 50)); // Set Size
            AgeField.setBackground(Color.WHITE); //Set Background Color
            AgeField.setBorder(blueBorder);
            AgeField.setHorizontalAlignment(SwingConstants.CENTER);
            AgeField.setText(this.age);
            AgeField.setEditable(false);
            
            JLabel addressLabel = new JLabel("Address:", SwingConstants.LEFT); //Set Text
            addressLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            addressLabel.setForeground(darkBlue); // Set text color to dark blue
            addressLabel.setMaximumSize(new Dimension(150, 50));
            addressLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
            
            roundedTextField addressField = new roundedTextField("", Color.GRAY, darkBlue, blueBorder, blueBorder); //Set Text
            addressField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            addressField.setMaximumSize(new Dimension(200, 50)); // Set Size
            addressField.setBackground(Color.WHITE); //Set Background Color
            addressField.setBorder(blueBorder);
            addressField.setHorizontalAlignment(SwingConstants.CENTER);
            addressField.setText(this.address);
            addressField.setEditable(false);

            JLabel phoneLabel = new JLabel("Phone Number: ", SwingConstants.LEFT); //Set Text
            phoneLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            phoneLabel.setForeground(darkBlue); // Set text color to dark blue
            phoneLabel.setMaximumSize(new Dimension(150, 50));
            phoneLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
            
            roundedTextField phoneField = new roundedTextField("", Color.GRAY, darkBlue, blueBorder, blueBorder); //Set Text
            phoneField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            phoneField.setMaximumSize(new Dimension(200, 50)); // Set Size
            phoneField.setBackground(Color.WHITE); //Set Background Color
            phoneField.setBorder(blueBorder);
            phoneField.setHorizontalAlignment(SwingConstants.CENTER);
            phoneField.setText(this.phone);
            phoneField.setEditable(false);
            
            
            JLabel emailLabel = new JLabel("Emai:", SwingConstants.LEFT); //Set Text
            emailLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            emailLabel.setForeground(darkBlue); // Set text color to dark blue
            emailLabel.setMaximumSize(new Dimension(150, 50));
            emailLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
            
            roundedTextField emailField = new roundedTextField("", darkBlue, darkBlue, blueBorder, blueBorder); //Set Text
            emailField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            emailField.setMaximumSize(new Dimension(200, 50)); // Set Size
            emailField.setBackground(Color.WHITE); //Set Background Color
            emailField.setBorder(blueBorder);
            emailField.setHorizontalAlignment(SwingConstants.CENTER);
            emailField.setText(this.email);
            emailField.setEditable(false);
            
            JLabel campusLabel = new JLabel("Campus: ", SwingConstants.LEFT); //Set Text
            campusLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            campusLabel.setForeground(darkBlue); // Set text color to dark blue
            campusLabel.setMaximumSize(new Dimension(150, 50));
            campusLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
            
            roundedTextField campusField = new roundedTextField("", darkBlue, darkBlue, blueBorder, blueBorder); //Set Text
            campusField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            campusField.setMaximumSize(new Dimension(200, 50)); // Set Size
            campusField.setBackground(Color.WHITE); //Set Background Color
            campusField.setBorder(blueBorder);
            campusField.setHorizontalAlignment(SwingConstants.CENTER);
            campusField.setText(this.campus);
            campusField.setEditable(false);

            JLabel faculityLabel = new JLabel("Faculity: ", SwingConstants.LEFT); //Set Text
            faculityLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            faculityLabel.setForeground(darkBlue); // Set text color to dark blue
            faculityLabel.setMaximumSize(new Dimension(150, 50));
            faculityLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
            
            roundedTextField faculityField = new roundedTextField("", darkBlue, darkBlue, blueBorder, blueBorder); //Set Text
            faculityField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            faculityField.setMaximumSize(new Dimension(200, 50)); // Set Size
            faculityField.setBackground(Color.WHITE); //Set Background Color
            faculityField.setBorder(blueBorder);
            faculityField.setHorizontalAlignment(SwingConstants.CENTER);
            faculityField.setText(this.faculity);
            faculityField.setEditable(false);

            JLabel majorLabel = new JLabel("Major:", SwingConstants.LEFT); //Set Text
            majorLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            majorLabel.setForeground(darkBlue); // Set text color to dark blue
            majorLabel.setMaximumSize(new Dimension(150, 50));
            majorLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
            
            roundedTextField majorField = new roundedTextField("", darkBlue, darkBlue, blueBorder, blueBorder); //Set Text
            majorField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            majorField.setMaximumSize(new Dimension(200, 50)); // Set Size
            majorField.setBackground(Color.WHITE); //Set Background Color
            majorField.setBorder(blueBorder);
            majorField.setHorizontalAlignment(SwingConstants.CENTER);
            majorField.setText(this.major);
            majorField.setEditable(false);

            JLabel yearLabel = new JLabel("Academic Year: ", SwingConstants.LEFT); //Set Text
            yearLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            yearLabel.setForeground(darkBlue); // Set text color to dark blue
            yearLabel.setMaximumSize(new Dimension(150, 50));
            yearLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
            
            roundedTextField yearField = new roundedTextField("", darkBlue, darkBlue, blueBorder, blueBorder); //Set Text
            yearField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            yearField.setMaximumSize(new Dimension(200, 50)); // Set Size
            yearField.setBackground(Color.WHITE); //Set Background Color
            yearField.setBorder(blueBorder);
            yearField.setHorizontalAlignment(SwingConstants.CENTER);
            yearField.setText(getAcademicYear(this.year));
            yearField.setEditable(false);
            
            JLabel creditsLabel = new JLabel("Credits:", SwingConstants.LEFT); //Set Text
            creditsLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            creditsLabel.setForeground(darkBlue); // Set text color to dark blue
            creditsLabel.setMaximumSize(new Dimension(150, 50));
            creditsLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
            
            roundedTextField creditsField = new roundedTextField("", darkBlue, darkBlue, blueBorder, blueBorder); //Set Text
            creditsField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            creditsField.setMaximumSize(new Dimension(200, 50)); // Set Size
            creditsField.setBackground(Color.WHITE); //Set Background Color
            creditsField.setBorder(blueBorder);
            creditsField.setHorizontalAlignment(SwingConstants.CENTER);
            creditsField.setText(this.credits);
            creditsField.setEditable(false);
            
            JLabel gpaLabel = new JLabel("GPA:", SwingConstants.LEFT); //Set Text
            gpaLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            gpaLabel.setForeground(darkBlue); // Set text color to dark blue
            gpaLabel.setBorder(emptyBorder);
            gpaLabel.setMaximumSize(new Dimension(150, 50));
            gpaLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
            
            roundedTextField gpaField = new roundedTextField("", darkBlue, darkBlue, blueBorder, blueBorder); //Set Text
            gpaField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            gpaField.setMaximumSize(new Dimension(200, 50)); // Set Size
            gpaField.setBackground(Color.WHITE); //Set Background Color
            gpaField.setBorder(blueBorder);
            gpaField.setHorizontalAlignment(SwingConstants.CENTER);
            gpaField.setText(this.gpa);
            gpaField.setEditable(false);
            
            leftGroupLayout1.setHorizontalGroup(leftGroupLayout1.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(leftGroupLayout1.createSequentialGroup()
                    .addGroup(leftGroupLayout1.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(idLabel)
                        .addComponent(fullNameLabel)
                        .addComponent(ageLabel)
                        .addComponent(addressLabel)
                        .addComponent(phoneLabel)
                        .addComponent(emailLabel))
                )
            );

            leftGroupLayout1.setVerticalGroup(leftGroupLayout1.createSequentialGroup()
                .addComponent(idLabel)
                .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(fullNameLabel)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ageLabel)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(addressLabel)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(phoneLabel)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(emailLabel)
                    .addGap(15)

            );


            rightGroupLayout1.setHorizontalGroup(rightGroupLayout1.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(rightGroupLayout1.createSequentialGroup()
                    .addGroup(rightGroupLayout1.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(idField)
                        .addComponent(fullNameField)                            
                        .addComponent(AgeField)
                        .addComponent(addressField)
                        .addComponent(phoneField)
                        .addComponent(emailField))
                )
            );

            rightGroupLayout1.setVerticalGroup(rightGroupLayout1.createSequentialGroup()
                .addComponent(idField)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(fullNameField)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(AgeField)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(addressField)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(phoneField)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(emailField)
                    .addGap(15)
            );
            
            leftGroupLayout2.setHorizontalGroup(leftGroupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(leftGroupLayout2.createSequentialGroup()
                    .addGroup(leftGroupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(campusLabel)
                        .addComponent(faculityLabel)
                        .addComponent(majorLabel)
                        .addComponent(yearLabel)
                        .addComponent(creditsLabel)
                        .addComponent(gpaLabel))
                )
            );

            leftGroupLayout2.setVerticalGroup(leftGroupLayout2.createSequentialGroup()
                .addComponent(campusLabel)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(faculityLabel)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(majorLabel)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(yearLabel)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(creditsLabel)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(gpaLabel)
                    .addGap(15)

            );


            rightGroupLayout2.setHorizontalGroup(rightGroupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(rightGroupLayout2.createSequentialGroup()
                    .addGroup(rightGroupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(campusField)
                        .addComponent(faculityField)                            
                        .addComponent(majorField)
                        .addComponent(yearField)
                        .addComponent(creditsField)
                        .addComponent(gpaField))
                )
            );

            rightGroupLayout2.setVerticalGroup(rightGroupLayout2.createSequentialGroup()
                .addComponent(campusField)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(faculityField)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(majorField)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(yearField)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(creditsField)
                    .addGap(15)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(gpaField)
                    .addGap(15)
            );

            
            groupLayout.setHorizontalGroup(groupLayout.createSequentialGroup()
                .addGap(30)
                .addComponent(leftPanel1)
                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rightPanel1)
                .addGap(150)
                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(leftPanel2)
                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rightPanel2)
                .addGap(30)
            );

            groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(leftPanel1)
                .addComponent(rightPanel1)
                .addComponent(leftPanel2)
                .addComponent(rightPanel2)
            );
            
            add(mainPanel);
            add(bottomPanel);


            //Empty credenials Label
            JLabel credsEmptyLabel = new JLabel("*Please fill all Fields", SwingConstants.CENTER);  // Set Text
            credsEmptyLabel.setForeground(Color.RED); // Set Foreground Color
            credsEmptyLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 16));  // Set Font
            credsEmptyLabel.setVisible(false); // Set Visibility At First to False

            //Role Error Label
            JLabel clubErrorLabel = new JLabel("Please Enter a Valid Club",SwingConstants.CENTER); // Set Text
            clubErrorLabel.setForeground(Color.RED); // Set Foreground Color
            clubErrorLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 16)); // Set Font
            clubErrorLabel.setVisible(false); // Set Visibility At First to False
            



            
            
            
            

            
            JLabel electionLabel = new JLabel("<html> Election  <br> Nominated For:   </html>", SwingConstants.CENTER); //Set Text
            electionLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 22)); // Set Font
            electionLabel.setForeground(darkBlue); // Set text color to dark blue
            electionLabel.setHorizontalAlignment(SwingConstants.LEFT);

            // Election dropdown
            String[] election1 = {"Select Election: "};
            String[] election2 = data.getRunningElections();
            ArrayList<String> list1 = new ArrayList<>(Arrays.asList(election1));
            list1.addAll(Arrays.asList(election2));
            String[] elections = list1.toArray(new String[0]);
            JComboBox<String> electionComboBox = new JComboBox<>(elections);  //Set Text
            electionComboBox.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); // Set Font
            electionComboBox.setPreferredSize(new Dimension(200, 70)); // Set Size
            electionComboBox.setBackground(Color.WHITE); // Set Background Color
            electionComboBox.setForeground(darkBlue); // Set Foreground Color
          
            electionComboBox.setBorder(blueBorder); // Set Outer Border Color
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

                        
                    }
                });

            JLabel clubLabel = new JLabel("<html> Club  <br> Nominated For:   </html>", SwingConstants.CENTER); //Set Text
            clubLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 22)); // Set Font
            clubLabel.setForeground(darkBlue); // Set text color to dark blue
            clubLabel.setHorizontalAlignment(SwingConstants.LEFT);
            
        
            // Role dropdown
            String[] club1 = {"Select Club: "};
            String[] club2 = data.getClubByElectionID(data.getIdbyName(this.conn, "ELECTION", "title", "election_id", "Student Clubs"));
            ArrayList<String> list = new ArrayList<>(Arrays.asList(club1));
            list.addAll(Arrays.asList(club2));
            String[] clubs = list.toArray(new String[0]);
            JComboBox<String> clubComboBox = new JComboBox<>(clubs);  //Set Text
            clubComboBox.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 18)); // Set Font
            clubComboBox.setPreferredSize(new Dimension(200, 70)); // Set Size
            clubComboBox.setBackground(Color.WHITE); // Set Background Color
            clubComboBox.setForeground(darkBlue); // Set Foreground Color
            clubComboBox.setBorder(blueBorder); // Set Outer Border Color
            clubComboBox.setUI(new BasicComboBoxUI() { // Removing Inner Borders
                @Override
                protected JButton createArrowButton() {
                    JButton button = super.createArrowButton();
                    button.setBorder(BorderFactory.createEmptyBorder());
                    button.setContentAreaFilled(false);
                    return button;
                }
            });
            if (clubComboBox.isEditable()) {
                clubComboBox.setEditor(new BasicComboBoxEditor() {
                    @Override
                    protected JTextField createEditorComponent() {
                        JTextField editor = super.createEditorComponent();
                        editor.setBorder(BorderFactory.createEmptyBorder());
                        return editor;
                    }
                });
            }
            clubComboBox.addActionListener(new ActionListener() { // Combo Box Action Listener
                @Override
                public void actionPerformed(ActionEvent e) {

                    //Deleting "Role" Option after first Selection
                    if (clubComboBox.getSelectedIndex() != 0 && clubComboBox.getItemAt(0) == "Club") {
                        clubComboBox.removeItemAt(0);
                    }
                    
                }
            });
            

            JLabel sloganLabel = new JLabel("  Campaign Slogan: ", SwingConstants.CENTER); //Set Text
            sloganLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 22)); // Set Font
            sloganLabel.setForeground(darkBlue); // Set text color to dark blue

            roundedTextField sloganField = new roundedTextField("", darkBlue, darkBlue, blueBorder, blueBorder); //Set Text
            sloganField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            sloganField.setMaximumSize(new Dimension(10, 70)); // Set Size
            sloganField.setBackground(Color.WHITE); //Set Background Color
            sloganField.setBorder(blueBorder);
        
            sloganField.setEditable(true);

            JLabel programLabel = new JLabel("  Campaign Program: ", SwingConstants.CENTER); //Set Text
            programLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 24)); // Set Font
            programLabel.setForeground(darkBlue); // Set text color to dark blue
            programLabel.setPreferredSize(new Dimension(250, 210));
            programLabel.setVerticalAlignment(SwingConstants.NORTH);

            roundedTextArea programField = new roundedTextArea("", darkBlue, darkBlue, blueBorder, blueBorder); //Set Text
            programField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            programField.setPreferredSize(new Dimension(750, 450)); // Set Size
            programField.setBackground(Color.WHITE); //Set Background Color
            programField.setOpaque(false);
            programField.setBorder(null);
            programField.setEditable(true);
            programField.setLineWrap(true);                                    // Enable line wrapping
            programField.setWrapStyleWord(true); 
            JScrollPane scrollPane = new JScrollPane(programField);
            scrollPane.setPreferredSize(new Dimension(750, 220));
            scrollPane.setOpaque(true);
            scrollPane.setBorder(blueBorder);
            scrollPane.setBackground(Color.WHITE);
            scrollPane.getViewport().setBackground(Color.WHITE);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);  // Vertical scrollbar shows when needed
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);  // No horizontal scroll
            

            JLabel leaderLabel = new JLabel("  Previous Leaderships: ", SwingConstants.CENTER); //Set Text
            leaderLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 22)); // Set Font
            leaderLabel.setForeground(darkBlue); // Set text color to dark blue

            roundedTextField leaderField = new roundedTextField("", darkBlue, darkBlue, blueBorder, blueBorder); //Set Text
            leaderField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            leaderField.setPreferredSize(new Dimension(100, 70)); // Set Size
            leaderField.setBackground(Color.WHITE); //Set Background Color
            leaderField.setBorder(blueBorder);
            leaderField.setEditable(true);

            JLabel achieveLabel = new JLabel("  Achievements: ", SwingConstants.CENTER); //Set Text
            achieveLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 22)); // Set Font
            achieveLabel.setForeground(darkBlue); // Set text color to dark blue

            roundedTextField achieveField = new roundedTextField("", darkBlue, darkBlue, blueBorder, blueBorder); //Set Text
            achieveField.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); //Set Font
            achieveField.setPreferredSize(new Dimension(100, 50)); // Set Size
            achieveField.setBackground(Color.WHITE); //Set Background Color
            achieveField.setBorder(blueBorder);

            achieveField.setEditable(true);

            // Create upper panel for the upper half of the form
            roundedPanel upperPanel = new roundedPanel(new GridBagLayout(), 30, lightGray, lightGray);
            upperPanel.setOpaque(false);
            upperPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            upperPanel.setPreferredSize(new Dimension(1050, 250)); // Upper half of the panel
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10,10, 0, 0);
            gbc.fill = GridBagConstraints.BOTH;
            gbc.ipadx = 0;
           

            // Add the combo box to the upperPanel
            gbc.gridx = 0;
            gbc.gridy = 0;
            upperPanel.add(clubLabel, gbc);
            gbc.gridx = 1;
            gbc.gridy = 0;
            upperPanel.add(clubComboBox, gbc);
            
            gbc.gridx = 0;
            gbc.gridy = 1;
            upperPanel.add(electionLabel, gbc);
            gbc.gridx = 1;
            gbc.gridy = 1;
            upperPanel.add(electionComboBox, gbc);

            // Slogan Label and Field
            gbc.gridx = 2;
            gbc.gridy = 0;
            upperPanel.add(sloganLabel, gbc);
            gbc.gridx = 3;
            gbc.gridy = 0;
            sloganField.setPreferredSize(new Dimension(300, 60)); // Increase size for easier writing
            upperPanel.add(sloganField, gbc);

            // Leadership Label and Field
            gbc.gridx = 2;
            gbc.gridy = 1;
            upperPanel.add(leaderLabel, gbc);
            gbc.gridx = 3;
            gbc.gridy = 1;
            leaderField.setPreferredSize(new Dimension(300, 70)); // Increase size for leaderField
            upperPanel.add(leaderField, gbc);

            // Achievements Label and Field
            gbc.gridx = 2;
            gbc.gridy = 2;
            upperPanel.add(achieveLabel, gbc);
            gbc.gridx = 3;
            gbc.gridy = 2;
            achieveField.setPreferredSize(new Dimension(300, 70)); // Increase size for achieveField
            upperPanel.add(achieveField, gbc);

            // Create lower panel for the program label and field (taking up the lower half)
            roundedPanel lowerPanel = new roundedPanel(new FlowLayout(FlowLayout.LEFT), 30, lightGray, lightGray);
            lowerPanel.setOpaque(false);
            lowerPanel.setPreferredSize(new Dimension(1050, 250)); // Lower half of the panel

            // Add Program Label and Field to the lower panel
            lowerPanel.add(programLabel);
            lowerPanel.add(scrollPane);
            
            JPanel mainPanel2 = new roundedPanel(30, lightGray, lightGray);
            mainPanel2.setPreferredSize(new Dimension(1050, 500));
            mainPanel2.setOpaque(false);
            mainPanel.setVisible(true);
            mainPanel2.setLayout(new BoxLayout(mainPanel2, BoxLayout.Y_AXIS));

            mainPanel2.add(upperPanel);
            mainPanel2.add(lowerPanel);
            
            
            

            // Next Button
            roundedButton nextButton = new roundedButton("Next", 20, green, darkGreen); // Set text
            nextButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 24)); // Set Font 
            nextButton.setForeground(Color.WHITE); // Set button text color to white
            nextButton.setMaximumSize(new Dimension(120, 70)); // Set button size with 30 pixels height
            


            // Previous Button
            roundedButton previousButton = new roundedButton("Previous", 20, red, lightBlue); // Set text
            previousButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 24)); // Set Font 
            previousButton.setForeground(Color.WHITE); // Set button text color to white
            previousButton.setMaximumSize(new Dimension(120, 70)); // Set button size with 30 pixels height
           

             // Submit Button
            roundedButton submitButton = new roundedButton("Submit", 20, darkGreen, lightBlue); // Set text
            submitButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 24)); // Set Font 
            submitButton.setForeground(Color.WHITE); // Set button text color to white
            submitButton.setMaximumSize(new Dimension(120, 70)); // Set button size with 30 pixels height
            
            
            bottomPanel.add(Box.createHorizontalStrut(500));     
            bottomPanel.add(nextButton);
            bottomPanel.add(credsEmptyLabel);
            
            nextButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {
                    
                    credsEmptyLabel.setVisible(false);
                    clubErrorLabel.setVisible(false);
                    removeAll();

                    formMainLabel.setText("<html><center>Nomination Form | Election Information</html>");
                    add(formMainLabel);
                    
                    remove(mainPanel);
                    add(mainPanel2);

                    bottomPanel.removeAll();
                    bottomPanel.add(Box.createHorizontalStrut(40));
                    bottomPanel.add(previousButton);
                    bottomPanel.add(Box.createHorizontalStrut(800)); 
                    bottomPanel.add(credsEmptyLabel);
                    bottomPanel.add(clubErrorLabel);
                    bottomPanel.add(submitButton);
                    add(bottomPanel);
                    revalidate();
                    repaint();

                }
            });
            previousButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {

                    credsEmptyLabel.setVisible(false);
                    clubErrorLabel.setVisible(false);
                    removeAll();

                    formMainLabel.setText("<html><center>Nomination Information | General Information</html>");
                    add(formMainLabel);
                    
                    remove(mainPanel2);
                    add(mainPanel);
                    
                    bottomPanel.removeAll();
                    bottomPanel.add(Box.createHorizontalStrut(500));     
                    bottomPanel.add(nextButton);
                    bottomPanel.add(credsEmptyLabel);
                    add(bottomPanel);
                    revalidate();
                    repaint();

                }
            });
            submitButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {
                    
                    clubErrorLabel.setVisible(false);
                    credsEmptyLabel.setVisible(false);
                    
                    
                    JTextField[] fields = {sloganField, leaderField, achieveField};
                                        
                    if (isFieldsEmpty(fields) && programField.getText() == ""){
                        bottomPanel.removeAll();
                        bottomPanel.add(previousButton);
                        bottomPanel.add(Box.createHorizontalStrut(747)); 
                        bottomPanel.add(credsEmptyLabel);
                        credsEmptyLabel.setVisible(true);
                        bottomPanel.add(Box.createHorizontalStrut(15)); 
                        bottomPanel.add(submitButton);
                        revalidate();
                        repaint();
                                                
                        return; // Exit early to prevent further processing
                    }
                    
                    if ("Select Club".equals((String) clubComboBox.getSelectedItem()) && "Select Election".equals((String) electionComboBox.getSelectedItem()) && !credsEmptyLabel.isVisible()) {
                        bottomPanel.removeAll();
                        bottomPanel.add(previousButton);
                        bottomPanel.add(Box.createHorizontalStrut(709)); 
                        bottomPanel.add(clubErrorLabel);
                        clubErrorLabel.setVisible(true);
                        bottomPanel.add(Box.createHorizontalStrut(15)); 
                        bottomPanel.add(submitButton);
                        revalidate();
                        repaint();
                        
                        return; // Exit early to prevent further processing
                    }
                    
                        conn = DBConnection.getConnection();
                        String id = idField.getText();
                        System.out.println(id);
                        String club = data.getIdbyName(conn, "CLUB", "name", "club_id",(String) clubComboBox.getSelectedItem());
                        System.out.println(club);
                        String election_id = "501";
                        System.out.println(election_id);
                        String admin = "1001";
                        System.out.println(admin);
                        String program = programField.getText();
                        System.out.println(program);
                        String slogan = sloganField.getText();
                        System.out.println(slogan);
                        String leader = leaderField.getText();
                        System.out.println(leader);
                        String achieve = achieveField.getText();
                        System.out.println(achieve);
                        String[] info = {id, club, election_id, admin, program, slogan, leader,achieve};
                        boolean success = data.submitNomination(info);
                        if (success) {
                            removeAllComponents();
                            add(successLabel);
                            add(successLabel2);
                            add(backButton);
                            successLabel.setVisible(true);
                            successLabel2.setVisible(true);
                            revalidate();
                            repaint();
                        }
                    
                }
            });
            
        }
    };
}
