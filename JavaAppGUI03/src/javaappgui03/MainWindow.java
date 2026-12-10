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

import model.DBConnector;

/**
 *
 * @author iektm1-03
 */
public class MainWindow extends JFrame implements ActionListener {
    JMenuBar mainMB;
    JMenu jmFile, jmTools, jmHelp;
    JMenuItem miFileTmimata, miFileErgazomenoi, miFileExit;
    JMenuItem miHelpM, miHelpinfo;
    tmimataForPanel JPtm;
    ergazomeniForPanel JPerg;
    DBConnector dbc;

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
        dbc = new DBConnector("127.0.0.1", "root", "", "company");
        dbc.connect();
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

        miHelpM = new JMenuItem("ΜΕΝΘ ΗΕΡLΤ");
        miHelpinfo = new JMenuItem("informayions");
        jmHelp.add(miHelpM);
        jmHelp.add(miHelpinfo);

        mainMB.add(jmFile);
        mainMB.add(jmTools);
        mainMB.add(jmHelp);
        setJMenuBar(mainMB);

        JPtm = new tmimataForPanel(dbc);
        JPerg = new ergazomeniForPanel(dbc);
        add(JPtm, BorderLayout.CENTER);
        JPtm.setVisible(false);
        JPerg.setVisible(false);

        miFileTmimata.addActionListener(this);
        miFileErgazomenoi.addActionListener(this);
        miFileExit.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JMenuItem) {
            JMenuItem m = (JMenuItem) e.getSource();

            if (m == miFileExit) {
                Object[] options = { "Yes", "Cancel" };
                int answer = JOptionPane.showOptionDialog(this, "Are you sure you want to close this window?",
                        "Exit", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
                if (answer == JOptionPane.YES_OPTION) {
                    dispose();
                    System.exit(0);
                }
            } else if (m == miFileTmimata) {
                System.out.println("Tmimata");
                JPtm.getData();
                JPtm.showCurrentRecord();
                JPtm.setVisible(true);
                JPerg.setVisible(false);
                add(JPtm, BorderLayout.CENTER);
                revalidate();
                repaint();
            } else if (m == miFileErgazomenoi) {
                System.out.println("Ergazomenoi");
                JPerg.getData();
                JPerg.showCurrentRecord();
                JPtm.setVisible(false);
                JPerg.setVisible(true);
                add(JPerg, BorderLayout.CENTER);
                revalidate();
                repaint();
            }
        }
    }
}
