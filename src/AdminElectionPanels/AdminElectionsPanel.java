package AdminElectionPanels;

import CustomizedComponents.adminRadioHandler;
import CustomizedComponents.loadCustomFonts;
import CustomizedComponents.roundedBorder;
import CustomizedComponents.roundedPanel;
import CustomizedComponents.roundedRadioButton;
import Functions.FetchData;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicComboBoxEditor;
import javax.swing.plaf.basic.BasicComboBoxUI;


public class AdminElectionsPanel extends roundedPanel{
    
    String id;
    String election;
    Connection conn = null;
    
    public void removeAllComponents(){
        removeAll();
    }
    
    
    public AdminElectionsPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor,String id)
    {
        super(layout, radius, bgColor, fgColor);
        setPreferredSize(new Dimension(1180, 695)); // Left Panel Size
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        setOpaque(false); // Make it transparent so only the rounded panel shows 
        
        this.id = id;
        
        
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
        Color originalBg = darkBlue;
        Color selectedBg = lightGray;
        Color originalFg = lightGray;
        Color selectedFg = darkBlue;
        Color gold = new Color(218,165,32);
        Color darkGold = new Color(200, 145, 48);
        
        Dimension dimension = new Dimension(1180, 80);
    
        Border emptyBorder = BorderFactory.createEmptyBorder(0, 20, 0, 20);
        roundedBorder blueBorder = new roundedBorder(20,darkBlue, new Insets(17,17,17,17));
        roundedBorder redBorder = new roundedBorder(20,Color.RED);
        roundedBorder blueInsetsBorder = new roundedBorder(20, darkBlue, new Insets(15, 15, 15, 15));
        
        // Start button
        roundedRadioButton startButton = new roundedRadioButton("Start Election", 20, darkBlue); // Set text
        startButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 19)); // Set Font 
        startButton.setBackground(originalBg);
        startButton.setForeground(originalFg); // Set button text color to white
        startButton.setMaximumSize(new Dimension(205, 55)); // Set button size with preferred dimensions
        startButton.setHorizontalAlignment(SwingConstants.CENTER);

        // Live status button
        roundedRadioButton liveButton = new roundedRadioButton("Election Live Status", 20, darkBlue); // Set text
        liveButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 19)); // Set Font 
        liveButton.setBackground(originalBg);
        liveButton.setForeground(originalFg); // Set button text color to white
        liveButton.setMaximumSize(new Dimension(205, 55));// Set button size with preferred dimensions
        liveButton.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Voting status button
        roundedRadioButton voteButton = new roundedRadioButton("Student Voting Status", 20, darkBlue); // Set text
        voteButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 19)); // Set Font 
        voteButton.setBackground(originalBg);
        voteButton.setForeground(originalFg); // Set button text color to white
        voteButton.setMaximumSize(new Dimension(205, 55)); // Set button size with preferred dimensions
        voteButton.setHorizontalAlignment(SwingConstants.CENTER);

        // Candidate list button
        roundedRadioButton candidateButton = new roundedRadioButton("Live Candidate List", 20, darkBlue); // Set text
        candidateButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 19)); // Set Font 
        candidateButton.setBackground(originalBg);
        candidateButton.setForeground(originalFg); // Set button text color to white
        candidateButton.setMaximumSize(new Dimension(205, 55)); // Set button size with preferred dimensions
        candidateButton.setHorizontalAlignment(SwingConstants.CENTER);

        // publish results button
        roundedRadioButton publishButton = new roundedRadioButton("Live Results", 20, darkBlue); // Set text
        publishButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 19)); // Set Font 
        publishButton.setBackground(originalBg);
        publishButton.setForeground(originalFg); // Set button text color to white
        publishButton.setMaximumSize(new Dimension(205, 55)); // Set button size with preferred dimensions
        publishButton.setHorizontalAlignment(SwingConstants.CENTER);

        // Election dropdown
        String[] election1 = {"Select Election"};
        String[] election2 = data.getElectionByAdminID(this.id);
        ArrayList<String> list = new ArrayList<>(Arrays.asList(election1));
        list.addAll(Arrays.asList(election2));
        String[] elections = list.toArray(new String[0]);
        JComboBox<String> electionComboBox = new JComboBox<>(elections);  //Set Text
        electionComboBox.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 19)); // Set Font
        electionComboBox.setMaximumSize(new Dimension(200, 55)); // Set Size
        electionComboBox.setBackground(Color.WHITE); // Set Background Color
        electionComboBox.setForeground(darkBlue); // Set Foreground Color
        electionComboBox.setBorder(blueInsetsBorder); // Set Outer Border Color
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
        
        //Election Error Label
        JLabel comboErrorLabel = new JLabel("<html>*Please Enter a Valid Election</html>",SwingConstants.CENTER); // Set Text
        comboErrorLabel.setForeground(Color.RED); // Set Foreground Color
        comboErrorLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 18)); // Set Font
        comboErrorLabel.setVisible(false); // Set Visibility At First to False
        comboErrorLabel.setPreferredSize(new Dimension(500,40));

        
        JRadioButton[] topAdminPanelButtons = {
            startButton, liveButton, voteButton, candidateButton, publishButton
        };

        adminRadioHandler electionAdminPanelHandler = new adminRadioHandler(topAdminPanelButtons, originalBg, lightGray, originalFg, darkBlue);
        ButtonGroup electionadminGroup = new ButtonGroup();
        for (JRadioButton topStudentButton : topAdminPanelButtons) {
            electionadminGroup.add(topStudentButton);
            topStudentButton.addItemListener(electionAdminPanelHandler);

        }
        
   
        
        roundedPanel mainPanel = new roundedPanel(30, lightGray, lightGray);
        mainPanel.setPreferredSize(dimension);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.X_AXIS));
        mainPanel.setBackground(lightGray);
        mainPanel.setOpaque(false);
        
        mainPanel.add(Box.createHorizontalStrut(25));
        mainPanel.add(startButton);
        mainPanel.add(Box.createHorizontalStrut(25));
        mainPanel.add(liveButton);
        mainPanel.add(Box.createHorizontalStrut(25));
        mainPanel.add(voteButton);
        mainPanel.add(Box.createHorizontalStrut(25));
        mainPanel.add(candidateButton);
        mainPanel.add(Box.createHorizontalStrut(25));
        mainPanel.add(publishButton);
        
        
        startButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeAllComponents();
                add(mainPanel);
                comboErrorLabel.setVisible(false);
                add(new StartElectionPanel(new FlowLayout(FlowLayout.CENTER, 0, 0), 30, Color.WHITE, Color.WHITE, id));
                revalidate();
                repaint();
            }
        });        
        liveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeAllComponents();
                add(mainPanel);
                comboErrorLabel.setVisible(false);
                add(new LiveStatusPanel(new FlowLayout(FlowLayout.CENTER, 0, 0), 30, Color.WHITE, Color.WHITE, id));
                revalidate();
                repaint();
               
            }
        });        
        voteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                
                removeAllComponents();
                add(mainPanel);
                comboErrorLabel.setVisible(false);
                add(new StudentStatusPanel(new FlowLayout(FlowLayout.CENTER, 0, 0), 30, Color.WHITE, Color.WHITE, id));
                revalidate();
                repaint();
            }
        });               
        candidateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeAllComponents();
                add(mainPanel);
                comboErrorLabel.setVisible(false);
                add(new LiveCandidatePanel(new FlowLayout(FlowLayout.CENTER, 0, 0), 30, Color.WHITE, Color.WHITE, id));
                revalidate();
                repaint();
            }
        });       
        publishButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeAllComponents();
                add(mainPanel);
                comboErrorLabel.setVisible(false);
                LiveResultPanel result = new LiveResultPanel(new FlowLayout(FlowLayout.CENTER, 0, 0), 30, Color.WHITE, Color.WHITE, id);
                add(result);
                revalidate();
                repaint();
            }
        });
        
        
        add(mainPanel);
        add(comboErrorLabel);
        
    }
}