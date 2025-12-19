package ams;

import java.util.*;
import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.toedter.calendar.JDateChooser;

public class BookFlight extends JFrame implements ActionListener{
    // writing jtextfields (making them global)
    JTextField  tfaadhar; 
    JRadioButton rbmale, rbfemale, rbothers;
    JLabel tffirstname, tfmiddlename, tflastname, tfcontact, tfaddress,tfnationality ,tfmail, labelgender, tffname, tffcode;
    JButton fetchuserButton, flight, bookflight;
    Choice departure, destination;
    JDateChooser dcdate;

    // Created a constructor named AddCUstomer for the coding work related to the frame that we are supposed to get    
    public BookFlight() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        

        JLabel heading = new JLabel("Book Flight");
        heading.setBounds(420, 20, 500, 35);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 32));
        heading.setForeground(Color.BLUE);
        add(heading);

        // adding aadhar first because we will be fetching data based on the unique key that will be provided in the aadhar no of the person 
        JLabel lblaadhar = new JLabel("Aadhar No.");
        lblaadhar .setBounds(60, 80, 150, 25);
        lblaadhar.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblaadhar .setForeground(Color.BLUE);
        add(lblaadhar);

        tfaadhar = new JTextField();
        tfaadhar .setBounds(220, 80, 150, 25);
        add(tfaadhar);

        fetchuserButton = new JButton("Fetch User");
        fetchuserButton.setBackground(Color.BLACK);
        fetchuserButton.setForeground(Color.WHITE);
        fetchuserButton.setBounds(380, 80, 120, 25);
        fetchuserButton.addActionListener(this);
        add(fetchuserButton);


        JLabel lblfirstname = new JLabel("First Name");
        lblfirstname.setBounds(60, 120, 150, 25);
        lblfirstname.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblfirstname.setForeground(Color.BLUE);
        add(lblfirstname);

        tffirstname = new JLabel();
        tffirstname.setBounds(220, 120, 150, 25);
        add(tffirstname);

        JLabel lblmiddlename = new JLabel("Middle Name");
        lblmiddlename.setBounds(60, 160, 150, 25);
        lblmiddlename.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblmiddlename.setForeground(Color.BLUE);
        add(lblmiddlename);

        tfmiddlename = new JLabel();
        tfmiddlename.setBounds(220, 160, 150, 25);
        add(tfmiddlename);

        JLabel lbllastname = new JLabel("Last Name");
        lbllastname.setBounds(60, 200, 150, 25);
        lbllastname.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbllastname.setForeground(Color.BLUE);
        add(lbllastname);

        tflastname = new JLabel();
        tflastname.setBounds(220, 200, 150, 25);
        add(tflastname);

        JLabel lblnationality = new JLabel("Nationality");
        lblnationality .setBounds(60, 240, 150, 25);
        lblnationality .setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblnationality .setForeground(Color.BLUE);
        add(lblnationality );

        tfnationality = new JLabel();
        tfnationality.setBounds(220, 240, 150, 25);
        add(tfnationality);

        

        JLabel lbaddress = new JLabel("Address");
        lbaddress.setBounds(60, 280, 150, 25);
        lbaddress.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbaddress.setForeground(Color.BLUE);
        add(lbaddress);

        tfaddress = new JLabel();
        tfaddress.setBounds(220, 280, 150, 25);
        add(tfaddress);

        JLabel lbcontact = new JLabel("Mobile Number");
        lbcontact.setBounds(60, 320, 150, 25);
        lbcontact.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbcontact.setForeground(Color.BLUE);
        add(lbcontact);

        tfcontact = new JLabel();
        tfcontact.setBounds(220, 320, 150, 25);
        add(tfcontact);

        JLabel lbmail = new JLabel("E-Mail");
        lbmail.setBounds(60, 360, 150, 25);
        lbmail.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbmail.setForeground(Color.BLUE);
        add(lbmail);

        tfmail = new JLabel();
        tfmail.setBounds(220, 360, 150, 25);
        add(tfmail);

        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(60, 400, 150, 25);
        lblgender.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblgender.setForeground(Color.BLUE);
        add(lblgender);

        labelgender = new JLabel("Gender");
        labelgender.setBounds(220, 400, 150, 25);
        labelgender.setForeground(Color.BLUE);
        add(labelgender);

        JLabel labeldep = new JLabel("Departure");
        labeldep.setBounds(60, 440, 150, 25);
        labeldep.setFont(new Font("Tahoma", Font.PLAIN, 16));
        labeldep.setForeground(Color.BLUE);
        add(labeldep); 

        // To create a dropdown JCombobox or Choice(awt package) can be used it comes from the swing package
        departure = new Choice();
        departure.setBounds(220, 441, 150, 25);
        // using the add value function to add values from the database
        departure.add("Choose Options");
        add(departure);


        JLabel labeldest = new JLabel("Destination");
        labeldest.setBounds(60, 480, 150, 25);
        labeldest.setFont(new Font("Tahoma", Font.PLAIN, 16));
        labeldest.setForeground(Color.BLUE);
        add(labeldest);

        destination = new Choice();
        destination.setBounds(220, 481, 150, 25);
        // using the add value function to add values from the database
        destination.add("Choose Your Destination");
        add(destination);

        try {
            Create_DB c = new Create_DB();
            String query = "SELECT * FROM flight";
            ResultSet rs = c.s.executeQuery(query);

            // rs = objct of resultset (next() will do is jump rows one by one)
            while(rs.next()){
                departure.add(rs.getString("Departure"));
                destination.add(rs.getString("Destination"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        

        flight = new JButton("Fetch Flights");
        flight.setBackground(Color.BLACK);
        flight.setForeground(Color.WHITE);
        flight.setBounds(380, 480, 120, 25);
        flight.addActionListener(this);
        add(flight);

        JLabel lblfname = new JLabel("Flight Name");
        lblfname.setBounds(60, 520, 150, 25);
        lblfname.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblfname.setForeground(Color.BLUE);
        add(lblfname);

        tffname = new JLabel();
        tffname.setBounds(220, 520, 150, 25);
        add(tffname);

        JLabel lblfcode = new JLabel("Flight Code");
        lblfcode.setBounds(60, 560, 150, 25);
        lblfcode.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblfcode.setForeground(Color.BLUE);
        add(lblfcode);

        tffcode = new JLabel();
        tffcode.setBounds(220, 560, 150, 25);
        add(tffcode);

        // adding a calendar
        JLabel lbldate = new JLabel("Date of Travel");
        lbldate.setBounds(60, 600, 150, 25);
        lbldate.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbldate.setForeground(Color.BLUE);
        add(lbldate);

        dcdate = new JDateChooser();
        dcdate.setBounds(220, 600, 150, 25);
        add(dcdate);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ams/icons/airindia.png"));
        // to crop the image to fit
        Image i2 = i1.getImage().getScaledInstance(300, 320, Image.SCALE_DEFAULT);
        
        // an issue arises that image class (i2) cant be saved into JLabel so for that we will use
        ImageIcon image = new ImageIcon(i2);
        JLabel lblimage = new JLabel (image);
        lblimage.setBounds(450, 80, 500, 410);
        add(lblimage);

        bookflight = new JButton("Book Flight");
        bookflight.setBackground(Color.BLACK);
        bookflight.setForeground(Color.WHITE);
        bookflight.setBounds(220, 680, 150, 25);
        bookflight.addActionListener(this);
        add(bookflight);        


        setSize (900, 800);
        setLocation(300, 150);
        setVisible(true);
        

        

    }
    // overriding a method to run activelistener function
    @Override
    public void actionPerformed(ActionEvent ae) {
            if(ae.getSource() == fetchuserButton){
            String aadhar = tfaadhar.getText();
            
            // creating an object of Create_DB
        try {
            
            Create_DB conn = new Create_DB();
            // It is a DML table because we are trying to add customers 
            String query = "SELECT * FROM passenger WHERE aadhar = '"+aadhar+"'";
            // to execute a DML query we have to use conn.s.executeUpdate() function
            ResultSet rs = conn.s.executeQuery(query);

            if (rs.next()) {
              tffirstname.setText (rs.getString("firstname"));
              tfmiddlename.setText (rs.getString("middlename"));
              tflastname.setText (rs.getString("lastname"));
              tfcontact.setText (rs.getString("contact"));
              tfaddress.setText (rs.getString("address"));
              tfnationality.setText (rs.getString("nationality"));
              tfmail.setText (rs.getString("email")); 
              labelgender.setText (rs.getString("gender"));
            } else {
                JOptionPane.showMessageDialog(null, "Please enter correct Aadhar No.");
            }

             

        } catch (Exception e) {
            e.printStackTrace();
        }
      }else if(ae.getSource() == flight){
            String dep = departure.getSelectedItem();
            String dest = destination.getSelectedItem();
            // creating an object of Create_DB
        try {
            
            Create_DB conn = new Create_DB();
            // It is a DML table because we are trying to fetch data from the flight table 
            String query = "SELECT * FROM flight WHERE departure = '"+dep+"' AND destination = '"+dest+"'";
            // to execute a DML query we have to use conn.s.executeUpdate() function
            ResultSet rs = conn.s.executeQuery(query);

            if (rs.next()) {
              tffname.setText (rs.getString("flight_name"));
              tffcode.setText (rs.getString("flight_code"));
            } else {
                JOptionPane.showMessageDialog(null, "No flights found");
            }     

        } catch (Exception e) {
            e.printStackTrace();
        }
      }else{
        Random random = new Random();
        String aadhar = tfaadhar.getText(); 
        String firstname = tffirstname.getText(); 
        String middlename = tfmiddlename.getText();
        String lastname = tflastname.getText();
        String contact = tfcontact.getText();
        String address = tfaddress.getText();
        String nationality = tfnationality.getText();
        String mail = tfmail.getText();
        String gender = labelgender.getText();
        String flightname = tffname.getText();
        String flightcode = tffcode.getText();
        String dep = departure.getSelectedItem(); 
        String dest = destination.getSelectedItem();
        // .getDateEditor().getUiComponent() We have to change it in a text field because if we dont then getText() function won't work so to make it work we wrote"((.getDateEditor().getUiComponent()))" under parenthesis 
        String ddate = ((JTextField)dcdate.getDateEditor().getUiComponent()).getText();
        
        try {
            
            Create_DB conn = new Create_DB();
            // It is a DML table because we are trying to fetch data from the flight table 
            String query = "INSERT INTO reservation VALUES ('PNR-"+random.nextInt(1000000)+"', 'TIC-"+random.nextInt(10000)+"', '"+aadhar+"', '"+firstname+"' , '"+middlename+"' , '"+lastname+"' , '"+contact+"' , '"+address+"' , '"+nationality+"' , '"+mail+"' , '"+gender+"' , '"+flightname+"' , '"+flightcode+"' , '"+dep+"' , '"+dest+"' , '"+ddate+"')";
            // to execute a DML query we have to use conn.s.executeUpdate() function
            conn.s.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Ticket Booked Successfully");               

            setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    
    
    }
    }


    public static void main(String [] args){
        new BookFlight();
    }

}


