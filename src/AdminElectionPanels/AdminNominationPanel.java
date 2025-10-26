package AdminElectionPanels;

import CustomizedComponents.loadCustomFonts;
import CustomizedComponents.roundedBorder;
import CustomizedComponents.roundedButton;
import CustomizedComponents.roundedPanel;
import Functions.FetchData;
import MainFrames.AdminDashboard;
import MainFrames.DBConnection;
import MainFrames.StudentDashboard;
import java.sql.Connection;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.reflect.Array;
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


public class AdminNominationPanel extends roundedPanel{
    
    String id;
    String election;
    Connection conn = null;
    
    public AdminNominationPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor, String id)
    {
       
        super(layout, radius, bgColor, fgColor);
        setPreferredSize(new Dimension(1180, 695)); // Left Panel Size
        setOpaque(false); // Make it transparent so only the rounded panel shows   
        this.id = id;     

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
        Dimension dimension = new Dimension(1125, 80);
    
        Border emptyBorder = BorderFactory.createEmptyBorder(0, 20, 0, 20);
        Border emptyBorder2 = BorderFactory.createEmptyBorder(0, 50, 0, 50);
        roundedBorder blueBorder = new roundedBorder(20,darkBlue, new Insets(17,17,17,17));
        roundedBorder blueInsetsBorder = new roundedBorder(20, darkBlue, new Insets(10, 10, 10, 10));
        
        JLabel nomLabel = new JLabel("Nomination ID",SwingConstants.LEFT); //Set Text
        nomLabel.setForeground(darkTeal); // Set Foreground Color
        nomLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
        
        JLabel nameLabel = new JLabel("Student Name",SwingConstants.LEFT); //Set Text
        nameLabel.setForeground(darkTeal); // Set Foreground Color
        nameLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
        
        JLabel clubLabel = new JLabel("Club Name",SwingConstants.LEFT); //Set Text
        clubLabel.setForeground(darkTeal); // Set Foreground Color
        clubLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
        
        JLabel statusLabel = new JLabel("Admin Response",SwingConstants.LEFT); //Set Text
        statusLabel.setForeground(darkTeal); // Set Foreground Color
        statusLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 20)); // Set Font
        
        JLabel nominationLabel = new JLabel("",SwingConstants.LEFT);
        nominationLabel.setForeground(darkBlue);
        nominationLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 32));
        nominationLabel.setVisible(false);   
                       
        //Role Error Label
        JLabel comboErrorLabel = new JLabel("<html>*Please Enter a Valid Election and Nominations</html>",SwingConstants.CENTER); // Set Text
        comboErrorLabel.setForeground(Color.RED); // Set Foreground Color
        comboErrorLabel.setFont(new Font("SF Pro Rounded", Font.PLAIN, 18)); // Set Font
        comboErrorLabel.setVisible(false); // Set Visibility At First to False
        comboErrorLabel.setPreferredSize(new Dimension(500,40));
        
        // Type dropdown
        JComboBox<String> typeComboBox = new JComboBox<>(new String[]{"Select Nominations", "Pending Nominations", "Reviewed Nominations"});  //Set Text
        typeComboBox.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); // Set Font
        typeComboBox.setPreferredSize(new Dimension(400, 60)); // Set Size
        typeComboBox.setBackground(Color.WHITE); // Set Background Color
        typeComboBox.setForeground(darkBlue); // Set Foreground Color
        typeComboBox.setBorder(blueBorder); // Set Outer Border Color
        typeComboBox.setMaximumSize(new Dimension(400, 55));
        typeComboBox.setUI(new BasicComboBoxUI() { // Removing Inner Borders
            @Override
            protected JButton createArrowButton() {
                JButton button = super.createArrowButton();
                button.setBorder(BorderFactory.createEmptyBorder());
                button.setContentAreaFilled(false);
                return button;
            }
        });
        if (typeComboBox.isEditable()) {
            typeComboBox.setEditor(new BasicComboBoxEditor() {
                @Override
                protected JTextField createEditorComponent() {
                    JTextField editor = super.createEditorComponent();
                    editor.setBorder(BorderFactory.createEmptyBorder());
                    return editor;
                }
            });
        }
        typeComboBox.addActionListener(new ActionListener() { // Combo Box Action Listener
            @Override
            public void actionPerformed(ActionEvent e) {

                //Deleting "Role" Option after first Selection
                if (typeComboBox.getSelectedIndex() != 0 && typeComboBox.getItemAt(0) == "Select Nominations")
                { typeComboBox.removeItemAt(0);}             
            }
        });
        typeComboBox.requestFocus(); // giving Focus to Combo Box
        
         // Election dropdown
        String[] election1 = {"Select Election"};
        String[] election2 = data.getElectionByAdminID(this.id);
        ArrayList<String> list = new ArrayList<>(Arrays.asList(election1));
        list.addAll(Arrays.asList(election2));
        String[] elections = list.toArray(new String[0]);
        JComboBox<String> electionComboBox = new JComboBox<>(elections);  //Set Text
        electionComboBox.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); // Set Font
        electionComboBox.setPreferredSize(new Dimension(400, 30)); // Set Size
        electionComboBox.setBackground(Color.WHITE); // Set Background Color
        electionComboBox.setForeground(darkBlue); // Set Foreground Color
        electionComboBox.setBorder(blueBorder); // Set Outer Border Color
        electionComboBox.setMaximumSize(new Dimension(400, 55));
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
        
        // Select Button
        roundedButton selectButton = new roundedButton("Show", 20, darkBlue, lightBlue); // Set text
        selectButton.setFont(new Font("SF Pro Rounded Regular", Font.PLAIN, 20)); // Set Font 
        selectButton.setForeground(Color.WHITE); // Set button text color to white
        selectButton.setPreferredSize(new Dimension(300,55));
        selectButton.setBorder(emptyBorder);
        selectButton.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, selectButton.getPreferredSize().height));
 
        
        JPanel mainPanel = new JPanel();
        mainPanel.setPreferredSize(dimension);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.X_AXIS));
        mainPanel.setBackground(Color.WHITE);
        
        mainPanel.add(electionComboBox);
        mainPanel.add(Box.createHorizontalStrut(30));
        mainPanel.add(typeComboBox);
        mainPanel.add(Box.createHorizontalStrut(30));
        mainPanel.add(selectButton);

        
        JPanel secondPanel = new JPanel();
        secondPanel.setPreferredSize(new Dimension(1125,60));
        secondPanel.setLayout(new BoxLayout(secondPanel, BoxLayout.X_AXIS));
        secondPanel.setBackground(Color.WHITE);
        secondPanel.setVisible(false);

        JPanel secondPanel2 = new JPanel();
        secondPanel2.setPreferredSize(new Dimension(1125,60));
        secondPanel2.setLayout(new BoxLayout(secondPanel2, BoxLayout.X_AXIS));
        secondPanel2.setBackground(Color.WHITE);
        secondPanel2.setVisible(false);

        add(mainPanel);
        add(comboErrorLabel);
        



        selectButton.addActionListener(new ActionListener() { // Add Action Lsitener
                public void actionPerformed(ActionEvent e) {
                    
                    RequestedNominationPanel request = new RequestedNominationPanel(30,election); 
                    AnsweredNominationPanel answer = new AnsweredNominationPanel(30,election);
                    
                    removeAll();
                    add(mainPanel);
                    add(comboErrorLabel);
                    comboErrorLabel.setVisible(false);
                    secondPanel.removeAll();
                    secondPanel2.removeAll();
                    
                    
                                            
                    if ("Select Nominations".equals((String) typeComboBox.getSelectedItem()) || "Select Election".equals((String) electionComboBox.getSelectedItem())) {
                        comboErrorLabel.setVisible(true); // If No, Displaying this Message
                        return; // Exit early to prevent further processing
                    }
                    
                    else if ("Pending Nominations".equals((String) typeComboBox.getSelectedItem())){     
                        
                        secondPanel.add(nomLabel);
                        secondPanel.add(Box.createHorizontalStrut(28));
                        secondPanel.add(nameLabel);
                        secondPanel.add(Box.createHorizontalStrut(100));
                        secondPanel.add(clubLabel);      

                        nominationLabel.setText("Pending Nominations");
                        add(nominationLabel);
                        add(secondPanel);
                        add(request);
                        request.setVisible(true);
                        nominationLabel.setVisible(true);
                        secondPanel.setVisible(true);
                        revalidate();
                        repaint();
                    }
                        
                    else if ("Reviewed Nominations".equals((String) typeComboBox.getSelectedItem())){
                         
                        secondPanel2.add(Box.createHorizontalStrut(5));
                        secondPanel2.add(nomLabel);
                        secondPanel2.add(Box.createHorizontalStrut(28));
                        secondPanel2.add(nameLabel);
                        secondPanel2.add(Box.createHorizontalStrut(95));
                        secondPanel2.add(clubLabel);  
                        secondPanel2.add(Box.createHorizontalStrut(120));
                        secondPanel2.add(statusLabel); 
        
                        nominationLabel.setText("Reviewed Nominations");
                        add(nominationLabel);
                        add(secondPanel2);
                        add(answer);
                        answer.setVisible(true);
                        nominationLabel.setVisible(true);
                        secondPanel2.setVisible(true);
                        revalidate();
                        repaint();
                    }
                }
            });
        
       
        
        
    }
}
