
package StudentPanels;

import CustomizedComponents.roundedPanel;
import java.awt.Color;
import java.awt.LayoutManager;


public class StudentAnnouncPanel extends roundedPanel{
    
    public StudentAnnouncPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor, String id) {
        super(layout, radius, bgColor, fgColor);
        setOpaque(false);
    }
    
}
