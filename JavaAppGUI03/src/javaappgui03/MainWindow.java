/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaappgui03;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

/**
 *
 * @author iektm1-03
 */
public class MainWindow extends JFrame implements ActionListener {
    JMenuBar mainMB;
    JMenu jmFile, jmTools, jmHelp;
    JMenuItem miFileSel1, miFileSel2, miFileSel3, miFileSel4;
    JMenuItem miHelpM, miHelpinfo;
    MainWindow() {
        super();
        createGUI();
    }

    MainWindow(String t) {
        super(t);
        createGUI();
    }

    private void createGUI() {
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainMB = new JMenuBar();
        jmFile = new JMenu("Αρχείο");
        jmTools = new JMenu("Εργαλεία");
        jmHelp = new JMenu("Βοήθεια");

        miFileSel1 = new JMenuItem("Επιλογή 1");
        miFileSel2 = new JMenuItem("Επιλογή 2");
        miFileSel3 = new JMenuItem("Επιλογή 3");
        miFileSel4 = new JMenuItem("Έξοδος");

        jmFile.add(miFileSel1);
        jmFile.add(miFileSel2);
        jmFile.add(miFileSel3);
        jmFile.add(miFileSel4);

        mainMB.add(jmFile);
        mainMB.add(jmTools);
        mainMB.add(jmHelp);

        this.setJMenuBar(mainMB);
        miFileSel4.addActionListener(this);

        miHelpM = new JMenuItem("ΜΕΝΘ ΗΕΡLΤ");
        miHelpinfo = new JMenuItem("informayions");
        jmHelp.add(miHelpM);
        jmHelp.add(miHelpinfo);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == miFileSel4) {
            Object[] options = {"Yes", "Cancel"};
            int answer = JOptionPane.showOptionDialog(this, "Are you sure you want to close this window?",
                    "Exit", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

            if (answer == JOptionPane.YES_OPTION) {
                dispose();
                System.exit(0);
            }
        }
    }
}