/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaappgui03;

/**
 *
 * @author iektm1-03
 */
public class JavaAppGUI03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Swing duhet te krijohet ne Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(() -> {
            MainWindow m = new MainWindow("h efarmoghmu");
            m.setLocationRelativeTo(null);
            m.setVisible(true);
        });
    }
    
}
