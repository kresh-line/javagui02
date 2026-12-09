package javaappgui03;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.Insets;
import javax.swing.ImageIcon;
import javax.swing.JButton;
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
    
    public static Color BFG = Color.BLUE;
    public static Color BBG = Color.lightGray;
    public static Font BFont = new Font("Times New Roman", Font.PLAIN, 14);
    // Vendos stilin e titullit
    static void setLabelTitle(JLabel l) {
        l.setFont(LabelTitleFont);
        l.setForeground(LabelTitleFG);
        l.setHorizontalAlignment(JLabel.CENTER);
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
    
    // Vendos stilin e butonave
    // imgbutton = true  -> buton me ikone (next / prev)
    // imgbutton = false -> buton me tekst (Εισαγωγή / Διαγραφή)
    static void setJB(JButton b, boolean imgbutton) {
        b.setFont(AppSettimgs.BFont);
        b.setForeground(AppSettimgs.BFG);
        b.setBackground(AppSettimgs.BBG);

        Dimension d;
        if (imgbutton) {
            d = new Dimension(45, 28);
            // ikonat jane 30x35 px -> i zvogelojme ne lartesi 20 px qe te futen ne buton
            if (b.getIcon() instanceof ImageIcon) {
                Image img = ((ImageIcon) b.getIcon()).getImage();
                b.setIcon(new ImageIcon(img.getScaledInstance(-1, 20, Image.SCALE_SMOOTH)));
            }
        } else {
            d = new Dimension(100, 28);
        }
        b.setMargin(new Insets(2, 2, 2, 2));
        // FlowLayout perdor preferredSize, GridBagLayout perdor edhe minimumSize
        b.setPreferredSize(d);
        b.setMinimumSize(d);
    }
}
