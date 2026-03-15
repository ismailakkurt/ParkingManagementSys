package Parking_GUI;

import javax.swing.*;
import ParkingSysAndMain.ParkingSys;

public class MainFrame extends JFrame {

    JTextArea dispTA;

    AddVehicleFrame addF = new AddVehicleFrame(this);
    SearchFrame searchF = new SearchFrame(this);
    RemoveVehicleFrame removeF = new RemoveVehicleFrame(this);
    private boolean emptyShownOnce = false;

    public MainFrame() {
    	
    	

        setTitle("Parking System");
        setBounds(100, 100, 600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        JButton addBtn = new JButton("ADD");
        addBtn.setBounds(30, 30, 120, 25);
        add(addBtn);

        JButton removeBtn = new JButton("REMOVE");
        removeBtn.setBounds(30, 70, 120, 25);
        add(removeBtn);

        JButton searchBtn = new JButton("SEARCH");
        searchBtn.setBounds(30, 110, 120, 25);
        add(searchBtn);

        JButton displayBtn = new JButton("DISPLAY");
        displayBtn.setBounds(30, 150, 120, 25);
        add(displayBtn);

        JScrollPane sp = new JScrollPane();
        sp.setBounds(180, 30, 380, 300);
        add(sp);

        dispTA = new JTextArea();
        sp.setViewportView(dispTA);

        addBtn.addActionListener(e -> {
            addF.setVisible(true);
            setVisible(false);
        });

        searchBtn.addActionListener(e -> {
            searchF.refresh();
            searchF.setVisible(true);
            setVisible(false);
        });

        displayBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {

                String out = ParkingSys.displayAll();

                if (out.equals("Parking area is empty")) {
                    if (!emptyShownOnce) {
                        
                        dispTA.setText(out);
                        emptyShownOnce = true;
                    } else {
                        
                        dispTA.setText(out
                                + "\n\nTip: Click ADD to add a vehicle (Car/Motorcycle).");
                    }
                } else {
                    
                    dispTA.setText(out);
                    emptyShownOnce = false;
                }
            }
        });


      
        removeBtn.addActionListener(e -> {
            removeF.setVisible(true);
            setVisible(false);
        });
    }
}
