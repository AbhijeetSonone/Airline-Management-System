package ams;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddCustomer extends JFrame implements ActionListener{
    // writing jtextfields (making them global)
    JTextField tffirstname, tfmiddlename, tflastname,tfnationality, tfaadhar, tfaddress, tfcontact, tfmail; 
    JRadioButton rbmale, rbfemale, rbothers;

    // Created a constructor named AddCUstomer for the coding work related to the frame that we are supposed to get
    public AddCustomer() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        

        JLabel heading = new JLabel("ADD CUSTOMER DETAILS");
        heading.setBounds(250, 20, 500, 35);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 32));
        heading.setForeground(Color.BLUE);
        add(heading);


        JLabel lblfirstname = new JLabel("First Name");
        lblfirstname.setBounds(60, 80, 150, 25);
        lblfirstname.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblfirstname.setForeground(Color.BLUE);
        add(lblfirstname);

        tffirstname = new JTextField();
        tffirstname.setBounds(220, 80, 150, 25);
        add(tffirstname);

        JLabel lblmiddlename = new JLabel("Middle Name");
        lblmiddlename.setBounds(60, 120, 150, 25);
        lblmiddlename.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblmiddlename.setForeground(Color.BLUE);
        add(lblmiddlename);

        tfmiddlename = new JTextField();
        tfmiddlename.setBounds(220, 120, 150, 25);
        add(tfmiddlename);

        JLabel lbllastname = new JLabel("Last Name");
        lbllastname.setBounds(60, 160, 150, 25);
        lbllastname.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbllastname.setForeground(Color.BLUE);
        add(lbllastname);

        tflastname = new JTextField();
        tflastname.setBounds(220, 160, 150, 25);
        add(tflastname);

        JLabel lblnationality = new JLabel("Nationality");
        lblnationality .setBounds(60, 200, 150, 25);
        lblnationality .setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblnationality .setForeground(Color.BLUE);
        add(lblnationality );

        tfnationality = new JTextField();
        tfnationality.setBounds(220, 200, 150, 25);
        add(tfnationality);

        JLabel lblaadhar = new JLabel("Aadhar No.");
        lblaadhar .setBounds(60, 240, 150, 25);
        lblaadhar.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblaadhar .setForeground(Color.BLUE);
        add(lblaadhar);

        tfaadhar = new JTextField();
        tfaadhar .setBounds(220, 240, 150, 25);
        add(tfaadhar);

        JLabel lbaddress = new JLabel("Address");
        lbaddress.setBounds(60, 280, 150, 25);
        lbaddress.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbaddress.setForeground(Color.BLUE);
        add(lbaddress);

        tfaddress = new JTextField();
        tfaddress.setBounds(220, 280, 150, 25);
        add(tfaddress);

        JLabel lbcontact = new JLabel("Mobile Number");
        lbcontact.setBounds(60, 320, 150, 25);
        lbcontact.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbcontact.setForeground(Color.BLUE);
        add(lbcontact);

        tfcontact = new JTextField();
        tfcontact.setBounds(220, 320, 150, 25);
        add(tfcontact);

        JLabel lbmail = new JLabel("E-Mail");
        lbmail.setBounds(60, 360, 150, 25);
        lbmail.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbmail.setForeground(Color.BLUE);
        add(lbmail);

        tfmail = new JTextField();
        tfmail.setBounds(220, 360, 150, 25);
        add(tfmail);

        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(60, 400, 150, 25);
        lblgender.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblgender.setForeground(Color.BLUE);
        add(lblgender);

        // to combine both buttons (you can select only one)
        ButtonGroup genderGroup = new ButtonGroup();

        rbmale = new JRadioButton("Male");
        rbmale.setBounds(220, 400, 70, 25);
        rbmale.setBackground(Color.WHITE);
        add(rbmale);

        rbfemale = new JRadioButton("Female");
        rbfemale.setBounds(300, 400, 70, 25);
        rbfemale.setBackground(Color.WHITE);
        add(rbfemale);


        rbothers = new JRadioButton("Others");
        rbothers.setBounds(380, 400, 70, 25);
        rbothers.setBackground(Color.WHITE);
        add(rbothers);

        genderGroup.add(rbmale);
        genderGroup.add(rbfemale);
        genderGroup.add(rbothers);

        JButton save = new JButton("Save");
        save.setBackground(Color.BLACK);
        save.setForeground(Color.WHITE);
        save.setBounds(220, 440, 100, 30);
        save.addActionListener(this);
        add(save);

        ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("ams/icons/airindialogo.jpeg"));
        JLabel lblimage = new JLabel (image);
        lblimage.setBounds(480, 80, 280, 500);
        add(lblimage);



        setSize (900, 700);
        setLocation(300, 150);
        setVisible(true);
        

        

    }
    // overriding a method to run activelistener function
    @Override
    public void actionPerformed(ActionEvent ae) {
        String firstname = tffirstname.getText();
            String middlename = tfmiddlename.getText();
            String lastname = tflastname.getText();
            String nationality = tfnationality.getText();
            String contact = tfcontact.getText();
            String address = tfaddress.getText();
            String aadhar = tfaadhar.getText();
            String email = tfmail.getText();
            String gender = null;
            if (rbmale.isSelected()) {
                gender = "Male";
            }else if(rbfemale.isSelected()){
                gender = "Female";
            }else{
                gender = "Others";
            }

            // creating an object of Create_DB
        try {
            
            Create_DB conn = new Create_DB();
            // It is a DML table because we are trying to add customers 
            String query = "INSERT INTO Passenger VALUES('"+firstname+"','"+middlename+"', '"+lastname+"', '"+nationality+"' , '"+aadhar+"' , '"+address+"' , '"+contact+"' , '"+email+"' , '"+gender+"'  )";
            // to execute a DML query we have to use conn.s.executeUpdate() function
            conn.s.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Customer Details Added Successfully" );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String [] args){
        new AddCustomer();
    }

    


}
