package MainFrames;

//Libraries Imports
import AdminPanels.*;
import AdminElectionPanels.*;
import CustomizedComponents.*;
import StudentPanels.StudentInfoPanel;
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
import javax.swing.ImageIcon;
import java.awt.Image;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.SwingConstants;

public class AdminDashboard extends JFrame {

    public AdminDashboard(String id) {

        // Define colors
        Color darkBlue = new Color(19, 26, 74);
        Color lightGray = new Color(237, 238, 255);
        Color Gray = new Color(83, 88, 123);
        Color lightBlue = new Color(23, 33, 99);
        Color originalBg = darkBlue;
        Color selectedBg = lightGray;
        Color originalFg = lightGray;
        Color selectedFg = darkBlue;

        // Define Dimensions
        Dimension defaultSize = new Dimension(1920,1080);

        // Load SF Pro Rounded Font
        new loadCustomFonts("/assets/SF-Pro-Rounded-Regular.otf");
        new loadCustomFonts("/assets/ROBOTECH GP.ttf");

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

        // Add panels to frame
        JPanel container = new JPanel(new BorderLayout(20, 20));
        container.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        container.setBackground(Color.WHITE);

        AdminDashboardPanel dashboardPanel = new AdminDashboardPanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE); // Creating Right Panel
        AdminCoursePanel coursePanel = new AdminCoursePanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE); // Creating Right Panel
        AdminAnalyticsPanel analyticPanel = new AdminAnalyticsPanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE); // Creating Right Panel
        AdminEventPanel eventPanel = new AdminEventPanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE); // Creating Right Panel
        AdminElectionPanel electionPanel = new AdminElectionPanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE, id); // Creating Right Panel
        AdminInstructorPanel instructorPanel = new AdminInstructorPanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE); // Creating Right Panel
        AdminProfilePanel profilePanel = new AdminProfilePanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE); // Creating Right Panel
        AdminStudentPanel studentPanel = new AdminStudentPanel(new FlowLayout(), 30, Color.PINK, Color.WHITE);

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
        JLabel voteLabel = new JLabel("VOTE", SwingConstants.CENTER); // Set Text
        voteLabel.setFont(new Font("ROBOTECH GP", Font.PLAIN, 120)); // Set Font
        voteLabel.setForeground(Color.WHITE); // Set text color to dark blue
        gbc.gridy = 0;
        gbc.ipady = 50;
        gbc.insets = new Insets(10, 0, 50, 0); // Set Outer Padding
        leftPanel.add(voteLabel, gbc); // Adding Image label to Left Panel

        // Dashboard button
        roundedRadioButton dashboardButton = new roundedRadioButton("    Dashboard", 20, darkBlue, true); // Set text
        dashboardButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        dashboardButton.setForeground(selectedFg); // Set button text color to white
        dashboardButton.setPreferredSize(new Dimension(260, 50)); // Set button size with preferred dimensions
        dashboardButton.setHorizontalAlignment(SwingConstants.LEFT);
        dashboardButton.setSelected(true);
        dashboardButton.setBackground(selectedBg);
        dashboardButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                container.remove(coursePanel);
                container.remove(analyticPanel);
                container.remove(eventPanel);
                container.remove(electionPanel);
                container.remove(studentPanel);
                container.remove(profilePanel);
                container.remove(instructorPanel);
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
        gbc.insets = new Insets(7, 0, 1, 0); // Set Outer Padding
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
                container.remove(analyticPanel);
                container.remove(eventPanel);
                container.remove(electionPanel);
                container.remove(instructorPanel);
                container.remove(studentPanel);
                container.remove(profilePanel);
                container.add(coursePanel);
                container.revalidate();
                container.repaint();
            }
        });
        /*ImageIcon courseIcon = new ImageIcon(getClass().getResource("/assets/course.png"));
    Image courseImage = courseIcon.getImage();
    Image resizedCourseImage = courseImage.getScaledInstance(240, 240,  java.awt.Image.SCALE_SMOOTH);
    courseIcon = new ImageIcon(resizedCourseImage);
    coursesButton.setIcon(courseIcon);*/
        gbc.gridy = 2; // Set Y Grid Number
        gbc.insets = new Insets(7, 0, 1, 0); // Set Outer Padding
        leftPanel.add(coursesButton, gbc); // Add to Left Panel

        // Students button
        roundedRadioButton studentButton = new roundedRadioButton("    Students", 22, darkBlue, false); // Set text
        studentButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 24)); // Set Font 
        studentButton.setForeground(originalFg); // Set button text color to white
        studentButton.setBackground(originalBg);
        studentButton.setPreferredSize(new Dimension(160, 50)); // Set button size with preferred dimensions
        studentButton.setHorizontalAlignment(SwingConstants.LEFT);
        studentButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                container.remove(dashboardPanel);
                container.remove(coursePanel);
                container.remove(analyticPanel);
                container.remove(electionPanel);
                container.remove(instructorPanel);
                container.remove(eventPanel);
                container.remove(profilePanel);
                container.add(studentPanel);
                container.revalidate();
                container.repaint();
            }
        });
        gbc.gridy = 3; // Set Y Grid Number
        gbc.insets = new Insets(7, 0, 1, 0); // Set Outer Padding
        leftPanel.add(studentButton, gbc); // Add to Left Panel

        // Instructors button 
        roundedRadioButton instructorsButton = new roundedRadioButton("    Instructors", 20, darkBlue, false); // Set text
        instructorsButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        instructorsButton.setForeground(originalFg); // Set button text color to white
        instructorsButton.setBackground(originalBg);
        instructorsButton.setPreferredSize(new Dimension(160, 50)); // Set button size with preferred dimensions
        instructorsButton.setHorizontalAlignment(SwingConstants.LEFT);
        instructorsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                container.remove(dashboardPanel);
                container.remove(coursePanel);
                container.remove(studentPanel);
                container.remove(electionPanel);
                container.remove(eventPanel);
                container.remove(analyticPanel);
                container.remove(profilePanel);
                container.add(instructorPanel);
                container.revalidate();
                container.repaint();
            }
        });
        gbc.gridy = 4; // Set Y Grid Number
        gbc.insets = new Insets(7, 0, 1, 0); // Set Outer Padding
        leftPanel.add(instructorsButton, gbc); // Add to Left Panel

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
                container.remove(coursePanel);
                container.remove(analyticPanel);
                container.remove(studentPanel);
                container.remove(eventPanel);
                container.remove(instructorPanel);
                container.remove(profilePanel);
                container.add(electionPanel);
                container.revalidate();
                container.repaint();
            }
        });
        gbc.gridy = 5; // Set Y Grid Number
        gbc.insets = new Insets(7, 0, 1, 0); // Set Outer Padding
        leftPanel.add(electionButton, gbc); // Add to Left Panel

        
        
        // Events button
        roundedRadioButton eventButton = new roundedRadioButton("    Events", 20, darkBlue, false); // Set text
        eventButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        eventButton.setForeground(originalFg); // Set button text color to white
        eventButton.setBackground(originalBg);
        eventButton.setPreferredSize(new Dimension(160, 50)); // Set button size with preferred dimensions
        eventButton.setHorizontalAlignment(SwingConstants.LEFT);
        eventButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                container.remove(dashboardPanel);
                container.remove(coursePanel);
                container.remove(studentPanel);
                container.remove(instructorPanel);
                container.remove(electionPanel);
                container.remove(profilePanel);
                container.remove(analyticPanel);
                container.add(eventPanel);
                container.revalidate();
                container.repaint();
            }
        });
        gbc.gridy = 6; // Set Y Grid Number
        gbc.insets = new Insets(7, 0, 1, 0); // Set Outer Padding
        leftPanel.add(eventButton, gbc); // Add to Left Panel

        // Announcements button
        roundedRadioButton analyticsButton = new roundedRadioButton("    Analytics", 20, darkBlue, false); // Set text
        analyticsButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        analyticsButton.setForeground(originalFg); // Set button text color to white
        analyticsButton.setBackground(originalBg);
        analyticsButton.setPreferredSize(new Dimension(160, 50)); // Set button size with preferred dimensions
        analyticsButton.setHorizontalAlignment(SwingConstants.LEFT);
        analyticsButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            container.remove(dashboardPanel);
            container.remove(coursePanel);
            container.remove(studentPanel);
            container.remove(electionPanel);
            container.remove(instructorPanel);
            container.remove(profilePanel);
            container.remove(eventPanel);
            container.add(analyticPanel);
            container.revalidate();
            container.repaint();
        }
        });
        gbc.gridy = 7; // Set Y Grid Number
        gbc.insets = new Insets(7, 0, 1, 0); // Set Outer Padding
        leftPanel.add(analyticsButton, gbc); // Add to Left Panel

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
            container.remove(coursePanel);
            container.remove(studentPanel);
            container.remove(electionPanel);
            container.remove(instructorPanel);
            container.remove(eventPanel);
            container.remove(analyticPanel);
            container.add(profilePanel);
            container.revalidate();
            container.repaint();
        }
        });
        gbc.gridy = 8; // Set Y Grid Number
        gbc.insets = new Insets(7, 0, 1, 0); // Set Outer Padding
        leftPanel.add(profileButton, gbc); // Add to Left Panel

        // Logout button
        roundedButton logoutButton = new roundedButton("  Logout", 20, originalBg, lightGray); // Set text
        logoutButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 22)); // Set Font 
        logoutButton.setForeground(originalFg); // Set button text color to white
        logoutButton.setPreferredSize(new Dimension(160, 50)); // Set button size with preferred dimensions
        logoutButton.setHorizontalAlignment(SwingConstants.LEFT);
        gbc.gridy = 9; // Set Y Grid Number
        gbc.insets = new Insets(7, 0, 1, 0); // Set Outer Padding
        leftPanel.add(logoutButton, gbc); // Add to Left Panel
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                new LoginPage();
            }
        });
        
        AdminInfoPanel adminPanel = new AdminInfoPanel(new FlowLayout(FlowLayout.CENTER), 30, darkBlue, darkBlue, id);
        gbc.gridy = 10; // Set Y Grid Number
        gbc.insets = new Insets(70,0,10,0); // Set Outer Padding
        leftPanel.add(adminPanel, gbc);

        JRadioButton[] adminPanelButtons = {
            dashboardButton, coursesButton, instructorsButton, instructorsButton,
            electionButton, eventButton, profileButton, analyticsButton, studentButton
        };

        adminRadioHandler adminPanelHandler = new adminRadioHandler(adminPanelButtons, originalBg, selectedBg, originalFg, selectedFg);
        ButtonGroup adminGroup = new ButtonGroup();
        for (JRadioButton adminButton : adminPanelButtons) {
            adminGroup.add(adminButton);
            adminButton.addItemListener(adminPanelHandler);
        }
        
        // ٍSet Dashboard panel the Default Panel Showing
        container.add(dashboardPanel);
        
        // Add panels to frame
        container.add(leftPanel, BorderLayout.WEST);
        frame.add(container);

        // Set frame visibility
        frame.setVisible(true);

    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new AdminDashboard("1001");
            }
        });
    }

}
