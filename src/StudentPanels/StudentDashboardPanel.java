
package StudentPanels;

import CustomizedComponents.roundedPanel;
import java.awt.Color;
import java.awt.LayoutManager;


public class StudentDashboardPanel extends roundedPanel{
    
    public StudentDashboardPanel(LayoutManager layout, int radius, Color bgColor, Color fgColor, String id) {
        super(layout, radius, bgColor, fgColor);
        setOpaque(false);
    }
    
}
