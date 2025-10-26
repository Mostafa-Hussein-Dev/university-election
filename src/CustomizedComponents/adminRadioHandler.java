
package CustomizedComponents;

import java.awt.Color;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JRadioButton;




public class adminRadioHandler implements ItemListener{
    private JRadioButton[] buttons;
    private Color originalBg;
    private Color selectedBg;
    private Color originalFg;
    private Color selectedFg;
    
    public adminRadioHandler(JRadioButton[] buttons, Color originalBg, Color selectedBg, Color originalFg, Color selectedFg){
        this.buttons = buttons;
        this.originalBg = originalBg;
        this.selectedBg = selectedBg;
        this.originalFg = originalFg;
        this.selectedFg = selectedFg;
        
    }
    
    @Override
    public void itemStateChanged(ItemEvent e){
        if (e.getStateChange() == ItemEvent.SELECTED) {
            
            for (JRadioButton button : buttons){
                button.setBackground(originalBg);
                button.setForeground(originalFg);
                
                if (e.getSource() == button){
                    button.setBackground(selectedBg);
                    button.setForeground(selectedFg);
                }
                button.repaint();
            }
        }
    }
}
