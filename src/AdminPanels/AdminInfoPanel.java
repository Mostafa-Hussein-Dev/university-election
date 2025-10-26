
package AdminPanels;

import CustomizedComponents.roundedPanel;
import CustomizedComponents.roundedRadioButton;
import Functions.FetchData;
import com.sun.jdi.connect.spi.Connection;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.Image;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingConstants;


public class AdminInfoPanel  extends roundedPanel{
    Connection conn = null;
    String id;
    
    public AdminInfoPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor, String id)
    {
        super(layout, radius, bgColor, fgColor);
        
        Color darkBlue = new Color(19, 26, 74);
        Color lightGray = new Color(237, 238, 255);
        Color Gray = new Color(83, 88, 123);
        Color lightBlue = new Color(115, 194, 251);
        Color originalBg = darkBlue;
        Color selectedBg = lightGray;
        Color originalFg = lightGray;
        Color selectedFg = darkBlue;
        Color darkGreen = new Color(15, 77, 15);
        Color red = new Color(198,19,27);
        Color darkRed = new Color(204,0,0);
        Color teal = new Color(0,128,128);
        Color darkTeal = new Color(10,92,92);
        Color orange = new Color(255, 165, 0);
        Color darkOrange = new Color(220, 120, 20);
        Color gold = new Color(218,165,32);
        Color darkGold = new Color(200, 145, 48);
        
        setMaximumSize(new Dimension(250, 90)); // Left Panel Size
        setBorder(BorderFactory.createEmptyBorder(0,0,0,0));
        setOpaque(false); // Make it transparent so only the rounded panel shows
        
        this.id = id;

        FetchData data = new FetchData();
        String fname = data.getNameById("ADMINISTRATOR", "admin_id", "first_name", id);
        String lname = data.getNameById("ADMINISTRATOR", "admin_id", "last_name", id);
        String full_name = fname + " " +lname;
        
        GridBagConstraints gbc = new GridBagConstraints(); // Creating Constraints
        gbc.weighty = 0.1;
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        System.out.println(full_name);
        JLabel voteLabel = new JLabel("<html><center> "+ full_name +"<br>Admin | "+ id +"</html>",SwingConstants.CENTER); // Set Text
        voteLabel.setFont(new Font("ROBOTECH GP", Font.PLAIN, 35)); // Set Font
        voteLabel.setForeground(lightBlue); // Set text color to dark blue
        voteLabel.setHorizontalAlignment(SwingConstants.CENTER);
        voteLabel.setAlignmentX(CENTER_ALIGNMENT);

        gbc.gridy = 0;
        gbc.ipady = 50;
        gbc.insets = new Insets(10,0,50,0); // Set Outer Padding


        // Remove inner padding by setting empty border and margin
        voteLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));  // Remove border (which may add padding)

        gbc.gridy = 0;
        gbc.ipady = 0;
        gbc.insets = new Insets(0, 0, 0, 0); // Set Outer Padding
        add(voteLabel);
    } 
    
    
}
