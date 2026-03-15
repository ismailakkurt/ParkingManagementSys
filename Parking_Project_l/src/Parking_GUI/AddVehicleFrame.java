package Parking_GUI;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.*;
import ParkingSysAndMain.ParkingSys;
import Inheritance.*;

public class AddVehicleFrame extends JFrame {

    MainFrame mf;
    JTextField plateTF, brandTF, countTF;
    JLabel countLabel;
    JComboBox<String> typeCMB;
    JTextArea msgTA;   // ⭐ MESAJ ALANI

    public AddVehicleFrame(MainFrame m) {
        mf = m;
        setTitle("Add Vehicle");
        setBounds(100, 100, 400, 330);
        setLayout(null);

        JLabel typeL = new JLabel("Type:");
        typeL.setBounds(30, 30, 80, 20);
        add(typeL);

        typeCMB = new JComboBox<>(new String[]{"Car", "Motorcycle"});
        typeCMB.setBounds(120, 30, 150, 22);
        add(typeCMB);

        JLabel plateL = new JLabel("Plate:");
        plateL.setBounds(30, 70, 80, 20);
        add(plateL);

        plateTF = new JTextField();
        plateTF.setBounds(120, 70, 150, 20);
        add(plateTF);
       
        JLabel brandL = new JLabel("Brand:");
        brandL.setBounds(30, 110, 80, 20);
        add(brandL);

        brandTF = new JTextField();
        brandTF.setBounds(120, 110, 150, 20);
        add(brandTF);

        countLabel = new JLabel("Passenger:");
        countLabel.setBounds(30, 150, 80, 20);
        add(countLabel);

        countTF = new JTextField();
        countTF.setBounds(120, 150, 150, 20);
        add(countTF);

        JButton addBtn = new JButton("ADD");
        addBtn.setBounds(40, 200, 120, 25);
        add(addBtn);

        JButton backBtn = new JButton("BACK");
        backBtn.setBounds(200, 200, 120, 25);
        add(backBtn);

        // ⭐ MESAJ ALANI
        JScrollPane sp = new JScrollPane();
        sp.setBounds(30, 240, 320, 50);
        add(sp);

        msgTA = new JTextArea();
        msgTA.setEditable(false);
        sp.setViewportView(msgTA);

        typeCMB.addActionListener(e -> {
            if (typeCMB.getSelectedIndex() == 0)
                countLabel.setText("Passenger:");
            else
                countLabel.setText("Helmet:");
        });

        addBtn.addActionListener(e -> {
            if (plateTF.getText().equals("") ||
                brandTF.getText().equals("") ||
                countTF.getText().equals("")) {

                msgTA.setText("Please fill all fields.");
                return;
            }

            Vehicle v;
            if (typeCMB.getSelectedIndex() == 0) {
                v = new Car(
                        plateTF.getText(),
                        brandTF.getText(),
                        Integer.parseInt(countTF.getText()));
            } else {
                v = new Motorcycle(
                        plateTF.getText(),
                        brandTF.getText(),
                        Integer.parseInt(countTF.getText()));
            }

            boolean res = ParkingSys.addVehicle(v);

            if (res)
                msgTA.setText("Vehicle added successfully ✔");
            else
                msgTA.setText("Vehicle already exists ✖");
        });

        backBtn.addActionListener(e -> {
            setVisible(false);
            mf.setVisible(true);
        });
        
        countTF.addKeyListener(new KeyAdapter() {
      	  @Override
      	  public void keyPressed(KeyEvent e) {
      	    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
      	      addBtn.doClick();
      	    }
      	  }
      	});

    }
}
