package javaappgui03;

import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author iektm1-03
 */
public class ergazomeniForPanel extends JPanel implements ActionListener {
    JLabel lTitle, lcode, lepon, lonoma, letos, ltmima;
    JTextField tfcode, tfepon, tfonoma, tfetos;
    JButton bNext, bPrev, bAdd, bDel;
    JPanel buttonP;

    ergazomeniForPanel() {
        super();
        setLayout(new GridBagLayout());

        lTitle = new JLabel("Στοιχεία εργαζομένου");
        AppSettimgs.setLabelTitle(lTitle);

        lcode = new JLabel("Κωδικός: ");
        lepon = new JLabel("Επώνυμο: ");
        lonoma = new JLabel("Όνομα: ");
        letos = new JLabel("Έτος: ");
        ltmima = new JLabel("Τμήμα: ");
       
        tfcode = new JTextField(20);
        tfepon = new JTextField(20);
        tfonoma = new JTextField(20);
        tfetos = new JTextField(20);

        java.net.URL img1 = getClass().getResource("images/next.png");
        ImageIcon im1 = new ImageIcon(img1);
        bNext = new JButton(im1);
        java.net.URL img2 = getClass().getResource("images/prev.png");
        ImageIcon im2 = new ImageIcon(img2);
        bPrev = new JButton(im2);
        bAdd = new JButton("Εισαγογη");
        bDel = new JButton("ΔΙΑΓΡΑΦΙ");
        buttonP = new JPanel();
        buttonP.setLayout(new FlowLayout());

        buttonP.add(bPrev);
        buttonP.add(bNext);
        buttonP.add(bDel);
        buttonP.add(bAdd);

        // butonat me ikone nuk kane tekst, prandaj u japim nje emer
        bNext.setActionCommand("Επόμενο");
        bPrev.setActionCommand("Προηγούμενο");

        bNext.addActionListener(this);
        bPrev.addActionListener(this);
        bAdd.addActionListener(this);
        bDel.addActionListener(this);

        setComponentsAppearance();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(lTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor= GridBagConstraints.LINE_START;
        add(lcode, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(lepon, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        add(lonoma, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        add(letos, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        add(ltmima, gbc);

        gbc.gridwidth = 2;
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(tfcode, gbc);
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(tfepon, gbc);
        gbc.gridx = 1;
        gbc.gridy = 3;
        add(tfonoma, gbc);
        gbc.gridx = 1;
        gbc.gridy = 4;
        add(tfetos, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 3;
        add(buttonP, gbc);
    }
    public void setComponentsAppearance() {
        AppSettimgs.setLabelTitle(lTitle);
        AppSettimgs.setLabel(lcode);
        AppSettimgs.setLabel(lepon);
        AppSettimgs.setLabel(lonoma);
        AppSettimgs.setLabel(letos);
        AppSettimgs.setLabel(ltmima);

        AppSettimgs.setTF(tfcode);
        AppSettimgs.setTF(tfepon);
        AppSettimgs.setTF(tfonoma);
        AppSettimgs.setTF(tfetos);

        AppSettimgs.setJB(bNext, true);
        AppSettimgs.setJB(bPrev, true);
        AppSettimgs.setJB(bAdd, false);
        AppSettimgs.setJB(bDel, false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("πατισε το μπουτον: " + e.getActionCommand());
    }
}

