package MainFrames;

// Libraries Imports

import StudentPanels.*;
import CustomizedComponents.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.SwingConstants;

public class StudentDashboard extends JFrame{ 
        
    String id;
    
    public StudentDashboard(String id) {
        
        this.id = id;
        
        // Define colors
        Color darkBlue = new Color(19, 26, 74);
        Color lightGray = new Color(237, 238, 255);
        Color Gray = new Color(83, 88, 123);
        Color lightBlue = new Color(23, 33, 99);
        Color originalBg = darkBlue;
        Color selectedBg = lightGray;
        Color originalFg = lightGray;
        Color selectedFg = darkBlue;
        
        // Load SF Pro Rounded Font
        new loadCustomFonts("/assets/SF-Pro-Rounded-Regular.otf");
        new loadCustomFonts("/assets/ROBOTECH GP.ttf"); 
                
        // Define Dimensions
        Dimension defaultSize = new Dimension(1920,1080);
               
        // Create the frame and its main properties
        JFrame frame = new JFrame("University Election System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setPreferredSize(defaultSize); // JFrame Size
        frame.setLayout(new BorderLayout()); // Setting Layout Border to Border
        frame.getContentPane().setBackground(Color.WHITE); // Setting Frame background
        frame.setResizable(false);
        frame.setMinimumSize(defaultSize);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH); 
        frame.setUndecorated(false);
        
        JPanel container = new JPanel(new BorderLayout(20, 20));
        container.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        container.setBackground(Color.WHITE);
        
        StudentDashboardPanel dashboardPanel = new StudentDashboardPanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE, id); // Creating Right Panel
        StudentCoursePanel coursePanel = new StudentCoursePanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE, id); // Creating Right Panel
        StudentGradePanel gradePanel = new StudentGradePanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE, id); // Creating Right Panel
        StudentFinancePanel financePanel = new StudentFinancePanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE, id); // Creating Right Panel
        StudentElectionPanel electionPanel = new StudentElectionPanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE, id, "1111"); // Creating Right Panel
        StudentAnnouncPanel announcPanel = new StudentAnnouncPanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE, id); // Creating Right Panel
        StudentProfilePanel profilePanel = new StudentProfilePanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE, id); // Creating Right Panel
        
        // Create a rounded panel for the left side with the logo
        roundedPanel leftPanel = new roundedPanel(new GridBagLayout(), 30, darkBlue, darkBlue); // Creating Blue Left Panel
        leftPanel.setPreferredSize(new Dimension(300, 800)); // Left Panel Size
        leftPanel.setOpaque(false); // Make it transparent so only the rounded panel shows
        
        // Create Grid Bag Layout
        GridBagConstraints gbc = new GridBagConstraints(); // Creating Constraints
        gbc.weighty = 0.1;
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
    
        // Vote Label
        JLabel voteLabel = new JLabel("VOTE",SwingConstants.CENTER); // Set Text
        voteLabel.setFont(new Font("ROBOTECH GP", Font.PLAIN, 120)); // Set Font
        voteLabel.setForeground(Color.WHITE); // Set text color to dark blue
        gbc.gridy = 0;
        gbc.ipady = 50;
        gbc.insets = new Insets(10,0,50,0); // Set Outer Padding
        leftPanel.add(voteLabel, gbc); // Adding Image label to Left Panel
    
        // Dashboard button
        roundedRadioButton dashboardButton = new roundedRadioButton("    Dashboard", 20, darkBlue, true); // Set text
        dashboardButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        dashboardButton.setForeground(selectedFg); // Set button text color to white
        dashboardButton.setPreferredSize(new Dimension(160 , 50)); // Set button size with preferred dimensions
        dashboardButton.setHorizontalAlignment(SwingConstants.LEFT);
        dashboardButton.setSelected(true);
        dashboardButton.setBackground(selectedBg);
        dashboardButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            container.remove(coursePanel);
            container.remove(gradePanel);
            container.remove(financePanel);
            container.remove(electionPanel);
            container.remove(announcPanel);
            container.remove(profilePanel);
            container.add(dashboardPanel);
            container.revalidate();
            container.repaint();
        }
        });
        /*ImageIcon dashboardIcon = new ImageIcon(getClass().getResource("/assets/dashboard.png"));
        Image dashboardImage = dashboardIcon.getImage();
        Image resizedDashboardImage = dashboardImage.getScaledInstance(24, 24,  java.awt.Image.SCALE_SMOOTH);
        dashboardIcon = new ImageIcon(resizedDashboardImage);
        dashboardButton.setIcon(dashboardIcon);*/
        gbc.ipady = 110;
        gbc.ipadx = 130;
        gbc.gridy = 1; // Set Y Grid Number
        gbc.insets = new Insets(7,0,1,0); // Set Outer Padding
        leftPanel.add(dashboardButton, gbc); // Add to Left Panel
    
        // Courses button
        roundedRadioButton coursesButton = new roundedRadioButton("    Courses", 20, darkBlue, false); // Set text
        coursesButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        coursesButton.setForeground(originalFg); // Set button text color to white
        coursesButton.setBackground(originalBg);
        coursesButton.setPreferredSize(new Dimension(160, 50)); // Set button size with preferred dimensions
        coursesButton.setHorizontalAlignment(SwingConstants.LEFT);
        coursesButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            container.remove(dashboardPanel);
            container.remove(gradePanel);
            container.remove(financePanel);
            container.remove(electionPanel);
            container.remove(announcPanel);
            container.remove(profilePanel);
            container.add(coursePanel);
            container.revalidate();
            container.repaint();
        }
        });
        /*ImageIcon courseIcon = new ImageIcon(getClass().getResource("/assets/course.png"));
        Image courseImage = courseIcon.getImage();
        Image resizedCourseImage = courseImage.getScaledInstance(24, 24,  java.awt.Image.SCALE_SMOOTH);
        courseIcon = new ImageIcon(resizedCourseImage);
        coursesButton.setIcon(courseIcon);*/
        gbc.gridy = 2; // Set Y Grid Number
        gbc.insets = new Insets(7,0,1,0); // Set Outer Padding
        leftPanel.add(coursesButton, gbc); // Add to Left Panel
    
        // Grades button
        roundedRadioButton gradesButton = new roundedRadioButton("    Grades", 20, darkBlue, false); // Set text
        gradesButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        gradesButton.setForeground(originalFg); // Set button text color to white
        gradesButton.setBackground(originalBg);
        gradesButton.setPreferredSize(new Dimension(160, 50)); // Set button size with preferred dimensions
        gradesButton.setHorizontalAlignment(SwingConstants.LEFT);
        gradesButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            container.remove(dashboardPanel);
            container.remove(coursePanel);
            container.remove(financePanel);
            container.remove(electionPanel);
            container.remove(announcPanel);
            container.remove(profilePanel);
            container.add(gradePanel);
            container.revalidate();
            container.repaint();
        }
        });
        gbc.gridy = 3; // Set Y Grid Number
        gbc.insets = new Insets(7,0,1,0); // Set Outer Padding
        leftPanel.add(gradesButton, gbc); // Add to Left Panel
    
        // Statement of Fees button
        roundedRadioButton feesButton = new roundedRadioButton("    Payments", 20, darkBlue, false); // Set text
        feesButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        feesButton.setForeground(originalFg); // Set button text color to white
        feesButton.setBackground(originalBg);
        feesButton.setPreferredSize(new Dimension(160, 50)); // Set button size with preferred dimensions
        feesButton.setHorizontalAlignment(SwingConstants.LEFT);
        feesButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            container.remove(dashboardPanel);
            container.remove(gradePanel);
            container.remove(dashboardPanel);
            container.remove(electionPanel);
            container.remove(announcPanel);
            container.remove(profilePanel);
            container.add(financePanel);
            container.revalidate();
            container.repaint();
        }
        });
        gbc.gridy = 4; // Set Y Grid Number
        gbc.insets = new Insets(7,0,1,0); // Set Outer Padding
        leftPanel.add(feesButton, gbc); // Add to Left Panel
    
        // Elections button
        roundedRadioButton electionButton = new roundedRadioButton("    Elections", 20, darkBlue, false); // Set text
        electionButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        electionButton.setBackground(originalBg);
        electionButton.setForeground(originalFg); // Set button text color to white
        electionButton.setPreferredSize(new Dimension(160, 50)); // Set button size with preferred dimensions
        electionButton.setHorizontalAlignment(SwingConstants.LEFT);
        electionButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            container.remove(dashboardPanel);
            container.remove(gradePanel);
            container.remove(dashboardPanel);
            container.remove(financePanel);
            container.remove(announcPanel);
            container.remove(profilePanel);
            container.add(electionPanel);
            container.revalidate();
            container.repaint();
        }
        });
        gbc.gridy = 5; // Set Y Grid Number
        gbc.insets = new Insets(7,0,1,0); // Set Outer Padding
        leftPanel.add(electionButton, gbc); // Add to Left Panel
    
        // Announcements button
        roundedRadioButton announcButton = new roundedRadioButton("    Events", 20, darkBlue, false); // Set text
        announcButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        announcButton.setForeground(originalFg); // Set button text color to white
        announcButton.setBackground(originalBg);
        announcButton.setPreferredSize(new Dimension(160, 50)); // Set button size with preferred dimensions
        announcButton.setHorizontalAlignment(SwingConstants.LEFT);
        announcButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            container.remove(dashboardPanel);
            container.remove(gradePanel);
            container.remove(dashboardPanel);
            container.remove(electionPanel);
            container.remove(financePanel);
            container.remove(profilePanel);
            container.add(announcPanel);
            container.revalidate();
            container.repaint();
        }
        });
        gbc.gridy = 6; // Set Y Grid Number
        gbc.insets = new Insets(7,0,1,0); // Set Outer Padding
        leftPanel.add(announcButton, gbc); // Add to Left Panel
    
        // Profile button
        roundedRadioButton profileButton = new roundedRadioButton("    Profile", 20, darkBlue, false); // Set text
        profileButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        profileButton.setForeground(originalFg); // Set button text color to white
        profileButton.setBackground(originalBg);
        profileButton.setPreferredSize(new Dimension(160, 50)); // Set button size with preferred dimensions
        profileButton.setHorizontalAlignment(SwingConstants.LEFT);
        profileButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            container.remove(dashboardPanel);
            container.remove(gradePanel);
            container.remove(financePanel);
            container.remove(electionPanel);
            container.remove(announcPanel);
            container.remove(coursePanel);
            container.add(profilePanel);
            container.revalidate();
        container.repaint();
        }
        });
        gbc.gridy = 7; // Set Y Grid Number
        gbc.insets = new Insets(7,0,1,0); // Set Outer Padding
        leftPanel.add(profileButton, gbc); // Add to Left Panel
    
        // Logout button
        roundedButton logoutButton = new roundedButton("  Logout", 20, originalBg, lightGray); // Set text
        logoutButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        logoutButton.setForeground(originalFg); // Set button text color to white
        logoutButton.setPreferredSize(new Dimension(160, 50)); // Set button size with preferred dimensions
        logoutButton.setHorizontalAlignment(SwingConstants.LEFT);
        gbc.gridy = 8; // Set Y Grid Number
        gbc.insets = new Insets(7,0,1,0); // Set Outer Padding
        leftPanel.add(logoutButton, gbc); // Add to Left Panel
        logoutButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            frame.setVisible(false);
            new LoginPage();
        }
        });
        
        StudentInfoPanel studentPanel = new StudentInfoPanel(new FlowLayout(FlowLayout.CENTER), 30, darkBlue, darkBlue, id);
        gbc.gridy = 9; // Set Y Grid Number
        gbc.insets = new Insets(70,0,10,0); // Set Outer Padding
        leftPanel.add(studentPanel, gbc);
        
        
        JRadioButton[] studentPanelButtons = {
            dashboardButton, coursesButton, gradesButton, 
            feesButton, electionButton, announcButton, profileButton
        };
        
        adminRadioHandler studentPanelHandler = new adminRadioHandler(studentPanelButtons, originalBg,selectedBg, originalFg, selectedFg);
        ButtonGroup studentGroup = new ButtonGroup();
        for (JRadioButton studentButton : studentPanelButtons) {
            studentGroup.add(studentButton);
            studentButton.addItemListener(studentPanelHandler);
        }
        
        // ٍSet Dashboard panel the Default Panel Showing
        container.add(dashboardPanel);
        
       
        
        // Add panels to frame
        container.add(leftPanel, BorderLayout.WEST);
        frame.add(container);
        
        // Set frame visibility
        frame.setVisible(true);
    }
    
    public static void main(String[] args)
    {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new StudentDashboard("10001");
            }
        });
    }
    
    
}
