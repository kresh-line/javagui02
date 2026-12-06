package javaappgui03;

import java.awt.BorderLayout;
import java.awt.Dimension;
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
    JMenuItem miFileTmimata, miFileErgazomenoi, miFileExit;
    tmimataForPanel JPtm;
    ergazomeniForPanel JPerg;

    MainWindow() {
        super();
        createGUI();
    }

    MainWindow(String t) {
        super(t);
        createGUI();
    }

    private void createGUI() {
        setMinimumSize(new Dimension(400, 400));
        
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainMB = new JMenuBar();
        jmFile = new JMenu("Αρχείο");
        jmTools = new JMenu("Εργαλεία");
        jmHelp = new JMenu("Βοήθεια");

        miFileTmimata = new JMenuItem("Τμήματα");
        miFileErgazomenoi = new JMenuItem("Εργαζόμενοι");
        miFileExit = new JMenuItem("Έξοδος");

        jmFile.add(miFileTmimata);
        jmFile.add(miFileErgazomenoi);
        jmFile.addSeparator();
        jmFile.add(miFileExit);

        mainMB.add(jmFile);
        mainMB.add(jmTools);
        mainMB.add(jmHelp);

        this.setJMenuBar(mainMB);
        miFileSel4.addActionListener(this);

        miHelpM = new JMenuItem("ΜΕΝΘ ΗΕΡΤ");
        miHelpinfo = new JMenuItem("informayions");
        jmHelp.add(miH)

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == miFileSel4) {
            int answer = JOptionPane.showConfirmDialog(this, "Are you sure you want to close this window?");

            if (answer == JOptionPane.YES_OPTION) {
                dispose();
                System.exit(0);
            }
        }
    }
}