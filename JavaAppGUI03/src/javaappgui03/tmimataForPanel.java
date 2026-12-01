package javaappgui03;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

/**
 *
 * @author iektm1-03
 */
public class tmimataForPanel extends JPanel {
    JLabel lTitle, Lcode, Lname, LCEO;
    JTextField tfcode, tfonoma;

    tmimataForPanel() {
        super();
        setLayout(new GridBagLayout());

        lTitle = new JLabel("Στοιχεία τμήματος");
        Lcode = new JLabel("Κωδικός: ");
        Lname = new JLabel("Όνομα: ");
        LCEO = new JLabel("CEO: ");

        tfcode = new JTextField(20);
        tfonoma = new JTextField(20);

        setComponentsAppearance();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        add(lTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        add(Lcode, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(Lname, gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(LCEO, gbc);

        gbc.gridwidth = 2;
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(tfcode, gbc);
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(tfonoma, gbc);

    }

    public void setComponentsAppearance() {
        AppSettimgs.setLabelTitle(lTitle);
        AppSettimgs.setLabel(Lcode);
        AppSettimgs.setLabel(Lname);
        AppSettimgs.setLabel(LCEO);

        AppSettimgs.setTF(tfcode);
        AppSettimgs.setTF(tfonoma);
    }

}