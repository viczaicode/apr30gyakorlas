package view;

import controller.EmberController;
import model.Ember;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.util.List;

public class EmberGUI extends JFrame{

    private JButton btnBeolvas, btnHosszuSzo, btnGenerator;
    private JTextArea textArea;
    private JSpinner spnrGenerator;
    private SpinnerNumberModel model;
    private JList<String> lista;
    private EmberController controller;
    private List<Ember> emberek;
    private JLabel lbl;
    private JScrollPane scrollPane;


    public EmberGUI() {


        init();
        setTitle("Betű keverő");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener((new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int valasz = JOptionPane.showConfirmDialog(EmberGUI.this,
                        "Biztos kilépsz?");
                if (valasz == JOptionPane.YES_NO_OPTION) {
                    System.exit(0);
                }
            }
        }));

        JPanel panel = new JPanel(new FlowLayout());
        panel.add(btnBeolvas);
        panel.add(btnHosszuSzo);
        panel.add(btnGenerator);
        add(panel, BorderLayout.WEST);

        btnBeolvas.addActionListener(e -> beolvas());
        btnHosszuSzo.addActionListener(e -> hosszuSzo());
        btnGenerator.addActionListener(e -> generator());

        formBeallitasok();

    }

    private void init() {
        btnBeolvas = new JButton("eredeti");
        btnHosszuSzo = new JButton("hosszú szó");
        btnGenerator = new JButton("generátor");
        model = new SpinnerNumberModel(2,2,100,1);
        lbl = new JLabel("Sorok szama: ");
        spnrGenerator = new JSpinner(model);
        textArea = new JTextArea();
        controller = new EmberController();
    }

    private void formBeallitasok() {
        setLocationRelativeTo(this);
        setLayout(new BorderLayout());
        JPanel balPanel = new JPanel();
        balPanel.setLayout(new GridLayout(4,1,5,5));
        balPanel.add(btnBeolvas);
        balPanel.add(btnHosszuSzo);
        balPanel.add(btnGenerator);
        balPanel.add(lbl);
        scrollPane = new JScrollPane(textArea);

        JPanel alsoPanel = new JPanel();
        alsoPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        alsoPanel.add(spnrGenerator);

        add(balPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);
        add(alsoPanel, BorderLayout.SOUTH);
    }

    private String szoveg() {

        String szoveg = "";

        for (Ember e : controller.beolvas("szoveg.txt")) {
            szoveg += e.getNev() + " ";
        }
        return szoveg;
    }

    private void beolvas() {
        textArea.setText("");
        textArea.setText(szoveg());
    }

    private void hosszuSzo() {

        textArea.setText("");
        textArea.setText(controller.leghosszabbBeolvasottSzo(controller.beolvas("szoveg.txt")).getNev());
    }

    private void generator() {
        textArea.setText("");
        String kimenet = "";
        int sorok = (int) spnrGenerator.getValue();

        for (int i = 0; i < sorok; i++) {
            String s = "";
            for (Ember e : controller.beolvas("szoveg.txt")) {
                s+= controller.elsoUtolsonKivulKeveres(controller.beolvas("szoveg.txt"));
            }
            kimenet += s.trim() + "\n";
        }
        textArea.setText(kimenet);

    }
}
