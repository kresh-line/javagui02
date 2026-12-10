package javaappgui03;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import model.DBConnector;
import model.Tmima;

/**
 *
 * @author iektm1-03
 */
public class tmimataForPanel extends JPanel implements ActionListener {

    JLabel lTitle, Lcode, Lname, LCEO;
    JTextField tfcode, tfonoma;
    JButton bNext, bPrev, bAdd, bDel, bUpdate;
    JPanel buttonP;
    DBConnector dbc;
    ArrayList<Tmima> tmimata;
    int currentRecord = -1;

    tmimataForPanel(DBConnector dbc) {
        super();
        this.dbc = dbc;
        setLayout(new GridBagLayout());

        lTitle = new JLabel("Στοιχεία τμήματος");
        Lcode = new JLabel("Κωδικός: ");
        Lname = new JLabel("Όνομα: ");
        LCEO = new JLabel("CEO: ");

        tfcode = new JTextField(20);
        tfonoma = new JTextField(20);

        java.net.URL img1 = getClass().getResource("images/next.png");
        ImageIcon im1 = new ImageIcon(img1);
        bNext = new JButton(im1);
        java.net.URL img2 = getClass().getResource("images/prev.png");
        ImageIcon im2 = new ImageIcon(img2);
        bPrev = new JButton(im2);
        bUpdate = new JButton("Save");
        bAdd = new JButton("Εισαγογη");
        bDel = new JButton("ΔΙΑΓΡΑΦΙ");

        buttonP = new JPanel();
        buttonP.setLayout(new FlowLayout());

        buttonP.add(bPrev);
        buttonP.add(bNext);
        buttonP.add(bUpdate);
        buttonP.add(bDel);
        buttonP.add(bAdd);

        // butonat me ikone nuk kane tekst, prandaj u japim nje emer
        bNext.setActionCommand("Επόμενο");
        bPrev.setActionCommand("Προηγούμενο");

        bNext.addActionListener(this);
        bPrev.addActionListener(this);
        bUpdate.addActionListener(this);
        bAdd.addActionListener(this);
        bDel.addActionListener(this);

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

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 3;
        add(buttonP, gbc);

    }

    public void setComponentsAppearance() {
        AppSettimgs.setLabelTitle(lTitle);
        AppSettimgs.setLabel(Lcode);
        AppSettimgs.setLabel(Lname);
        AppSettimgs.setLabel(LCEO);

        AppSettimgs.setTF(tfcode);
        tfcode.setEditable(false);
        AppSettimgs.setTF(tfonoma);

        AppSettimgs.setJB(bNext, true);
        AppSettimgs.setJB(bPrev, true);
        AppSettimgs.setJB(bUpdate, false);
        AppSettimgs.setJB(bAdd, false);
        AppSettimgs.setJB(bDel, false);
        showCurrentRecord();
    }

    void getData() {
        tmimata = this.dbc.getTmimata();
        if (tmimata != null && tmimata.size() > 0) {
            currentRecord = 0;
        }
    }

    void showCurrentRecord() {
        if (currentRecord >= 0) {
            Tmima m = tmimata.get(currentRecord);
            tfcode.setText("" + m.getCode());
            tfonoma.setText(m.getName());

        } else {
            tfcode.setText("");
            tfonoma.setText("");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("πατισε το μπουτον: " + e.getActionCommand());
        if (e.getSource() == bNext) {
            if (currentRecord < tmimata.size() - 1) {
                currentRecord++;
                showCurrentRecord();
            } else {
                JOptionPane.showMessageDialog(this, "δεν υπαρκη επομενο εγραφη", "ενημεροση", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        if (e.getSource() == bPrev) {
            if (currentRecord > 0) {
                currentRecord--;
                showCurrentRecord();
            } else {
                JOptionPane.showMessageDialog(this, "δεν υπαρκη προιγουμενος εγραφη", "ενημεροση", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

}
