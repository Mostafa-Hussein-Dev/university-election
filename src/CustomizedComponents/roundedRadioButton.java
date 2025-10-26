
package CustomizedComponents;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.swing.*;


public class roundedRadioButton extends JRadioButton{
    
            //Initialize variables
            private final int radius;
            private Color backgroundColor;
            

            //Constructor
            public roundedRadioButton(String text, int radius, Color backgroundColor, boolean bool) {
                super(text,bool);
                this.radius = radius;
                this.backgroundColor = backgroundColor;
                
                
                setContentAreaFilled(false); // Allow custom painting
                setFocusPainted(false); // No focus outline
                setOpaque(false); // Ensure background is painted
                
                Icon emptyIcon = new ImageIcon(new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB));
                setIcon(emptyIcon); // Hide the unselected icon (the checkbox)
                setSelectedIcon(emptyIcon); // Hide the selected icon (the filled checkbox)
                
            }
            
             //Constructor
            public roundedRadioButton(String text, int radius, Color backgroundColor) {
                super(text);
                this.radius = radius;
                this.backgroundColor = backgroundColor;
                
                
                setContentAreaFilled(false); // Allow custom painting
                setFocusPainted(false); // No focus outline
                setOpaque(false); // Ensure background is painted
                
                Icon emptyIcon = new ImageIcon(new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB));
                setIcon(emptyIcon); // Hide the unselected icon (the checkbox)
                setSelectedIcon(emptyIcon); // Hide the selected icon (the filled checkbox)
                
            }
            
            
            //Main paint Method
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
               
                // Fill the rounded background withh color
                g2d.setColor(getModel().isArmed() || isSelected() ? backgroundColor : getBackground());
                g2d.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);

                // Draw the button text and other components
                super.paintComponent(g);

                g2d.dispose();
            }
            
            //paint Border Method
            @Override
            protected void paintBorder(Graphics g) {
                
                // Optionally, draw a border around the button if needed
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2d.setColor(backgroundColor); // Border color
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
                g2d.dispose();
            }
            
            @Override
            public void setBackground(Color bg) {
            this.backgroundColor = bg;
            super.setBackground(bg);
            }
}
