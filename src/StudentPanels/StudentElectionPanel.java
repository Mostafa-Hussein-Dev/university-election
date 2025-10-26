
package StudentPanels;

import StudentElectionPanels.StudentResultPanel;
import CustomizedComponents.roundedPanel;
import CustomizedComponents.roundedRadioButton;
import CustomizedComponents.adminRadioHandler;
import StudentElectionPanels.*;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.SwingConstants;

public class StudentElectionPanel extends roundedPanel{
    // Define colors
    Color darkBlue = new Color(19, 26, 74);
    Color lightGray = new Color(237, 238, 255);
    Color Gray = new Color(83, 88, 123);
    Color lightBlue = new Color(23, 33, 99);
    Color originalBg = darkBlue;
    Color selectedBg = lightGray;
    Color originalFg = lightGray;
    Color selectedFg = darkBlue;
    
    String id;
    String election_id;
        
    public StudentElectionPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor, String id, String election_id)
    {
        super(layout, radius, bgColor, fgColor);
        setOpaque(false);
        
        this.id = id;
        this.election_id = election_id;
      
        // Create Grid Bag Layout
        GridBagConstraints gbc = new GridBagConstraints(); // Creating Constraints
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.NONE; // Do not resize component
        gbc.anchor = GridBagConstraints.NORTHWEST;
        
        //Create The Student panel

       
        //Create the Top panel
        roundedPanel topPanel = new roundedPanel(new GridBagLayout(), 30, lightGray, lightGray);
        topPanel.setPreferredSize(new Dimension(1180, 100)); // Left Panel Size
        topPanel.setBorder(BorderFactory.createEmptyBorder());
        topPanel.setOpaque(false); // Make it transparent so only the rounded panel shows
        
        //Create the Buttons Panel
        StudentNominationPanel nominationButtonPanel = new StudentNominationPanel(new FlowLayout(FlowLayout.CENTER, 30, 20), 30, Color.WHITE, Color.WHITE, id); 
        StudentVotingPanel electionButtonPanel = new StudentVotingPanel(new FlowLayout(FlowLayout.CENTER), 30, Color.WHITE, Color.WHITE, id);     
        StudentResultPanel resultButtonPanel = new StudentResultPanel(new FlowLayout(FlowLayout.CENTER), 30, Color.WHITE, Color.WHITE, id);

        //Create The Buttons
        // Nomination button
        roundedRadioButton nominationButton = new roundedRadioButton("Nomination", 30, darkBlue, false); // Set text
        nominationButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 28)); // Set Font 
        nominationButton.setBackground(originalBg);
        nominationButton.setForeground(originalFg); // Set button text color to white
        nominationButton.setPreferredSize(new Dimension(360, 70)); // Set button size with preferred dimensions
        nominationButton.setHorizontalAlignment(SwingConstants.CENTER);
        nominationButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            remove(electionButtonPanel);
            remove(resultButtonPanel);
            add(nominationButtonPanel);
            revalidate();
            repaint();
        }
        });
        gbc.insets = new Insets(10,10,10,10); // Set Outer Padding
        topPanel.add(nominationButton, gbc); // Add to Left Panel
        
        // Elections button
        roundedRadioButton elecButton = new roundedRadioButton("Election", 30, darkBlue, false); // Set text
        elecButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 28)); // Set Font 
        elecButton.setBackground(originalBg);
        elecButton.setForeground(originalFg); // Set button text color to white
        elecButton.setPreferredSize(new Dimension(360, 70)); // Set button size with preferred dimensions
        elecButton.setHorizontalAlignment(SwingConstants.CENTER);
        elecButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            remove(nominationButtonPanel);
            remove(resultButtonPanel);
            add(electionButtonPanel);
            revalidate();
            repaint();
        }
        });
        gbc.gridy = 0; // Set Y Grid Number
        gbc.gridx = 1;
        gbc.insets = new Insets(10,10,10,10); // Set Outer Padding
        topPanel.add(elecButton, gbc); // Add to Left Panel
        
        // Results button
        roundedRadioButton resultButton = new roundedRadioButton("Results", 30, darkBlue, false); // Set text
        resultButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 28)); // Set Font 
        resultButton.setBackground(originalBg);
        resultButton.setForeground(originalFg); // Set button text color to white
        resultButton.setPreferredSize(new Dimension(360, 70)); // Set button size with preferred dimensions
        resultButton.setHorizontalAlignment(SwingConstants.CENTER);
        resultButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            remove(electionButtonPanel);
            remove(nominationButtonPanel);
            add(resultButtonPanel);
            revalidate();
            repaint();
        }
        });
        gbc.gridy = 0; // Set Y Grid Number
        gbc.gridx = 2;
        gbc.insets = new Insets(10,10,10,10); // Set Outer Padding
        topPanel.add(resultButton, gbc); // Add to Left Panel
        
        JRadioButton[] topStudentPanelButtons ={
        nominationButton, elecButton,resultButton
        };
        
        adminRadioHandler topStudentPanelHandler = new adminRadioHandler(topStudentPanelButtons, originalBg,selectedBg, originalFg, selectedFg);
        ButtonGroup topstudentGroup = new ButtonGroup();
        for (JRadioButton topStudentButton : topStudentPanelButtons) {
            topstudentGroup.add(topStudentButton);
            topStudentButton.addItemListener(topStudentPanelHandler);
         
        }
       

        add(topPanel);

           
    }    
    
}
