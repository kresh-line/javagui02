package javaappgui03;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 *
 * @author iektm1-03
 */
public class AppSettimgs {
    // Titulli i panelit
    public static Color LabelTitleFG = Color.magenta;
    public static Color LabelTitleBG = Color.lightGray;
    public static Font LabelTitleFont = new Font("Times New Roman", Font.BOLD, 18);

    // Labels e zakonshme (kodi, eponymo, onoma ...)
    public static Color LabelFG = Color.blue;
    public static Color LabelBG = new Color(173, 216, 230); // light blue
    public static Font LabelFont = new Font("Times New Roman", Font.BOLD, 14);
 
    public static Color TFFG = Color.DARK_GRAY;
    public static Color TFBG = Color.WHITE;
    public static Font TFFont = new Font("Times New Roman", Font.PLAIN, 14);
    // Vendos stilin e titullit
    static void setLabelTitle(JLabel l) {
        l.setFont(LabelTitleFont);
        l.setForeground(LabelTitleFG);
        l.setBackground(LabelTitleBG);
        l.setOpaque(true);
    }

    // Vendos stilin e labels te zakonshme
    static void setLabel(JLabel l) {
        l.setFont(LabelFont);
        l.setForeground(LabelFG);
        l.setBackground(LabelBG);
        l.setOpaque(true);

    }
    static void setTF(JTextField tf) {
        tf.setFont(AppSettimgs.TFFont);
        tf.setForeground(AppSettimgs.TFFG);
        tf.setBackground(AppSettimgs.TFBG);

        tf.setMinimumSize(new Dimension(150, 25));
    }
}
