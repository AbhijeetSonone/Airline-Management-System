package ams;

import java.awt.*;

import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;
import java.awt.*;

public class JourneyDetails extends JFrame implements ActionListener{
    // globally declaring JTable
    JTable table;
    JTextField pnr;
    JButton show;
    // anonymous class
    public JourneyDetails (){

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel lblpnr = new JLabel("PNR Details");
        lblpnr.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblpnr.setBounds(50, 50, 100, 25);
        add(lblpnr);

        pnr = new JTextField();
        pnr.setBounds(160, 50, 120, 25);
        add(pnr);

        show = new JButton("PNR-Details");
        show.setBackground(Color.BLACK);
        show.setForeground(Color.WHITE);
        show.setBounds(290, 50, 120, 25);
        show.addActionListener(this);
        add(show);

        // JTable is used to create a table where we can show the data that has been saved in the sql
        table = new JTable();

        // to add a scrollbar
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 100, 800, 150);
        jsp.setBackground(Color.WHITE);
        add(jsp);
     

        // creating the frame that will open once you run the code
        setSize(800, 500);
        setLocation(400, 200);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae) {
        
    try {
        Create_DB conn = new Create_DB();
        ResultSet rs = conn.s.executeQuery("SELECT * FROM reservation WHERE PNR = '"+pnr.getText()+"'");
        
        // if first line is empty then it wont give a true value
        if (!rs.isBeforeFirst()) {
            JOptionPane.showMessageDialog(null, "No Information Found");
            return;
        }

        table.setModel(DbUtils.resultSetToTableModel(rs));

    } catch (Exception e) {
        // TODO: handle exception
        e.printStackTrace();
    }
    }

    public static void main(String[] args) {
        new JourneyDetails();
    }
}
