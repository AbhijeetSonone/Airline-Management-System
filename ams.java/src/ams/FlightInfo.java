package ams;

import java.awt.*;

import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class FlightInfo extends JFrame{
    // anonymous class
    public FlightInfo (){

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        // JTable is used to create a table where we can show the data that has been saved in the sql
        JTable table = new JTable();

        try {
            Create_DB conn = new Create_DB();
            ResultSet rs = conn.s.executeQuery("select * from flight");

            // Creating a 2D Array so that we can show the rows and columns in a way mentioned below
            // 2D array = [rows] [columns];
            // where rows = 0, columns = 0
            // psuedo code has to run where 
            // for (){ 
            //      arr[row][col] = data;
            //      col++;
            //  }
            //      row++;
            // }

            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }


        // to add a scrollbar
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 0, 800, 500);
        add(jsp);
     

        // creating the frame that will open once you run the code
        setSize(800, 500);
        setLocation(400, 200);
        setVisible(true);
    }
    public static void main(String[] args) {
        
        // anonymous class object
        new FlightInfo();
    }
}
