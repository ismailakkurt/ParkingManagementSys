package Parking_GUI;

import javax.swing.*;
import ParkingSysAndMain.ParkingSys;
import Inheritance.Vehicle;

public class SearchFrame extends JFrame {

    MainFrame mf;
    JComboBox<String> plateCMB;
    JTextArea dispTA;

    public SearchFrame(MainFrame m) {
        mf = m;
        setTitle("Search Vehicle");
        setBounds(100, 100, 400, 300);
        setLayout(null);

        JLabel plateL = new JLabel("Plate:");
        plateL.setBounds(30, 30, 80, 20);
        add(plateL);

        plateCMB = new JComboBox<>();
        plateCMB.setBounds(120, 30, 150, 22);
        add(plateCMB);

        dispTA = new JTextArea();
        dispTA.setBounds(30, 70, 320, 140);
        add(dispTA);

        JButton backBtn = new JButton("BACK");
        backBtn.setBounds(150, 220, 100, 25);
        add(backBtn);

        plateCMB.addActionListener(e -> {
            Vehicle v = ParkingSys.search((String) plateCMB.getSelectedItem());
            if (v != null)
                dispTA.setText(v.toString());
        });

        backBtn.addActionListener(e -> {
            setVisible(false);
            mf.setVisible(true);
        });
    }

    public void refresh() {
        plateCMB.setModel(new DefaultComboBoxModel<>(ParkingSys.getPlates()));
    }
}
