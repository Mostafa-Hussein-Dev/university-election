package StudentElectionPanels;

import javax.swing.*;
import java.awt.*;

public class DialogWithPanelExample {
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Create a frame for the example
            JFrame frame = new JFrame("JOptionPane Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);
            
            // Create a custom JPanel to be used in the dialog
            panel12 customPanel = new panel12(new FlowLayout(), 30, Color.WHITE, Color.WHITE, "10002");
            
            // Show the dialog with the custom panel
            int option = JOptionPane.showOptionDialog(
                null,                   // Parent frame
                customPanel,            // Custom panel
                "Custom OptionPane",    // Dialog title
                JOptionPane.DEFAULT_OPTION, // Option type
                JOptionPane.PLAIN_MESSAGE,  // Message type (no default icon)
                null,                   // No icon
                new Object[] { "OK" }, // Custom buttons (optional)
                "OK"                    // Default button
            );
        });
    }
}

class CustomPanel extends JPanel {
    public CustomPanel(LayoutManager layout, int width, Color backgroundColor, Color borderColor, String id) {
        // Initialize and customize your panel here
        setLayout(layout);
        setPreferredSize(new Dimension(width, width));
        setBackground(backgroundColor);
        // Add other components or settings to the panel as needed
    }
}
