package Parking_GUI;

import javax.swing.*;
import ParkingSysAndMain.ParkingSys;

public class RemoveVehicleFrame extends JFrame {

    MainFrame mf;
    JTextField plateTF;
    JTextArea dispTA;

    public RemoveVehicleFrame(MainFrame m) {
        mf = m;

        setTitle("Remove Vehicle");
        setBounds(100, 100, 400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel plateL = new JLabel("Plate:");
        plateL.setBounds(30, 30, 80, 20);
        add(plateL);

        plateTF = new JTextField();
        plateTF.setBounds(120, 30, 150, 20);
        add(plateTF);

        JScrollPane sp = new JScrollPane();
        sp.setBounds(30, 70, 320, 120);
        add(sp);

        dispTA = new JTextArea();
        dispTA.setEditable(false);
        sp.setViewportView(dispTA);

        JButton removeBtn = new JButton("REMOVE");
        removeBtn.setBounds(60, 210, 120, 25);
        add(removeBtn);

        JButton backBtn = new JButton("BACK");
        backBtn.setBounds(210, 210, 120, 25);
        add(backBtn);

        removeBtn.addActionListener(e -> {
            if (plateTF.getText().equals("")) {
                dispTA.setText("Please enter a plate number.");
                return;
            }

            boolean res = ParkingSys.removeVehicle(plateTF.getText());

            if (res)
                dispTA.setText("Vehicle removed successfully.");
            else
                dispTA.setText("Vehicle not found.");
        });

        backBtn.addActionListener(e -> {
            setVisible(false);
            mf.setVisible(true);
        });
    }
}
