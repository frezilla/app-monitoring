package eu.frezilla.tools.appmonitoring.swing.panel;

import java.awt.GridBagConstraints;
import java.awt.Insets;

public class JPanelUtils {
    
    public static GridBagConstraints createDefaultGBC(int x, int y) {
        return createDefaultGBC(x, y, 1, y);
    }
    
    public static GridBagConstraints createDefaultGBC(int x, int y, int width, int height) {
        return 
                new GridBagConstraints(
                        x, 
                        y, 
                        width, 
                        height, 
                        1.0, 
                        1.0, 
                        GridBagConstraints.CENTER, 
                        GridBagConstraints.BOTH, 
                        new Insets(5, 5, 5, 5),
                        0,
                        0);
    }
    
}
