package AdminPanels;

import CustomizedComponents.roundedPanel;
import CustomizedComponents.roundedRadioButton;
import CustomizedComponents.adminRadioHandler;
import AdminElectionPanels.AdminNominationPanel;
import AdminElectionPanels.AdminElectionsPanel;
import AdminElectionPanels.AdminResultsPanel;
import AdminPanels.AdminInfoPanel;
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
import javax.swing.JRadioButton;
import javax.swing.SwingConstants;

public class AdminElectionPanel extends roundedPanel {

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

    public AdminElectionPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor, String id) {
        super(layout, radius, bgColor, fgColor);
        setOpaque(false);
        this.id = id;

        // Create Grid Bag Layout
        GridBagConstraints gbc = new GridBagConstraints(); // Creating Constraints
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.NONE; // Do not resize component
        gbc.anchor = GridBagConstraints.NORTHWEST;

        //Create the Top panel
        roundedPanel topPanel = new roundedPanel(new GridBagLayout(), 30, lightGray, lightGray);
        topPanel.setPreferredSize(new Dimension(1180, 100)); // Left Panel Size
        topPanel.setBorder(BorderFactory.createEmptyBorder());
        topPanel.setOpaque(false); // Make it transparent so only the rounded panel shows

        //Create the Buttons Panel
        AdminElectionsPanel electionPanel = new AdminElectionsPanel(new FlowLayout(FlowLayout.CENTER, 30, 10), 30, Color.WHITE, Color.WHITE, id);
        AdminNominationPanel nominationPanel = new AdminNominationPanel(new FlowLayout(FlowLayout.CENTER, 10, 10), 30, Color.WHITE, Color.WHITE, id);
        AdminResultsPanel resultPanel = new AdminResultsPanel(new FlowLayout(), 30, Color.WHITE, Color.WHITE, id);

        //Create The Buttons
        // Election button
        roundedRadioButton electionButton = new roundedRadioButton("Elections", 30, darkBlue); // Set text
        electionButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 28)); // Set Font 
        electionButton.setBackground(originalBg);
        electionButton.setForeground(originalFg); // Set button text color to white
        electionButton.setPreferredSize(new Dimension(360, 70)); // Set button size with preferred dimensions
        electionButton.setHorizontalAlignment(SwingConstants.CENTER);
        electionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                remove(nominationPanel);
                remove(resultPanel);
                add(electionPanel);
                revalidate();
                repaint();
            }
        });
        gbc.gridy = 0; // Set Y Grid Number
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 10, 10, 10); // Set Outer Padding
        topPanel.add(electionButton, gbc); // Add to Left Panel

        // Nomination button
        roundedRadioButton nominationButton = new roundedRadioButton("Nominations", 30, darkBlue); // Set text
        nominationButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 28)); // Set Font 
        nominationButton.setBackground(originalBg);
        nominationButton.setForeground(originalFg); // Set button text color to white
        nominationButton.setPreferredSize(new Dimension(360, 70)); // Set button size with preferred dimensions
        nominationButton.setHorizontalAlignment(SwingConstants.CENTER);
        nominationButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                remove(electionPanel);
                remove(resultPanel);
                add(nominationPanel);
                revalidate();
                repaint();
            }
        });
        gbc.gridy = 0; // Set Y Grid Number
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 10, 10, 10); // Set Outer Padding
        topPanel.add(nominationButton, gbc); // Add to Left Panel

        // Results button
        roundedRadioButton resultButton = new roundedRadioButton("Results", 30, darkBlue); // Set text
        resultButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 28)); // Set Font 
        resultButton.setBackground(originalBg);
        resultButton.setForeground(originalFg); // Set button text color to white
        resultButton.setPreferredSize(new Dimension(360, 70)); // Set button size with preferred dimensions
        resultButton.setHorizontalAlignment(SwingConstants.CENTER);
        resultButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                remove(electionPanel);
                remove(nominationPanel);
                add(resultPanel);
                revalidate();
                repaint();
            }
        });
        gbc.gridy = 0; // Set Y Grid Number
        gbc.gridx = 2;
        gbc.insets = new Insets(10, 10, 10, 10); // Set Outer Padding
        topPanel.add(resultButton, gbc); // Add to Left Panel

        JRadioButton[] topAdminPanelButtons = {
            electionButton ,nominationButton, resultButton
        };

        adminRadioHandler topAdminPanelHandler = new adminRadioHandler(topAdminPanelButtons, originalBg, selectedBg, originalFg, selectedFg);
        ButtonGroup topadminGroup = new ButtonGroup();
        for (JRadioButton topStudentButton : topAdminPanelButtons) {
            topadminGroup.add(topStudentButton);
            topStudentButton.addItemListener(topAdminPanelHandler);

        }

        add(topPanel);
     

    }
}
