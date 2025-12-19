package ams;


// to import the color package
import java.awt.*; 
// to enable ActionListener
import java.awt.event.*;
// to import swing in our java file
import javax.swing.*;
import java.sql.*;

// 'Any class that contains "J" is a swing class'
public class Login extends JFrame implements ActionListener{
    // Globally declaring buttons
    JButton reset, submit, close;

    // Declaring text fields globally
    JTextField tfusername;
    JPasswordField tfpassword;

    // with the helpo of public specifier we will make a new class 
    public Login() {

        getContentPane().setBackground(Color.WHITE);

        // to create our own layout we will use (Layout = null because we want to set our own layout and null value will change the default layout to zero)
        setLayout(null);
        
        // to create a label on the screen 
        JLabel lblusername = new JLabel("Username");
        
        // to set out elements that we have created on the login screen (aplet) we will use thesetBounds function        
        lblusername.setBounds(20,20,100, 20); 
        
        // by using this function any element that we will create will be seen on our screen 
        add(lblusername);

        // It is used to create a writing space for username
        tfusername = new JTextField();
        tfusername.setBounds(130, 21, 300, 20);
        add(tfusername);

        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(20, 60, 100, 20);
        add(lblpassword);
       
        // To create a writing space for password
        tfpassword = new JPasswordField();
        tfpassword.setBounds(130, 61, 300, 20);
        add(tfpassword);

        // since we declared all the buttons globally but then if we use JButton the system will read it as local button function

        // using JButton to create a Reset button in our login page
        reset = new JButton("Reset");
        reset.setBounds(40, 120, 120, 20);
        reset.addActionListener(this);
        add(reset);
        

        // using JButton to create a Submit button in our login page
        submit = new JButton("Submit");
        submit.setBounds(340, 120, 120, 20);
        submit.addActionListener(this);
        add(submit);

        // using JButton to create a Close button in our login page
        close = new JButton("Close");
        close.setBounds(189, 120, 120, 20);
        close.addActionListener(this);
        add(close);

       
        // to set the size of a frame
        setSize(500, 800);


        // to set the location of the frame where it will be seen 
        setLocation(700, 150);

        // if we have to see the frame we will use the function called setVisible(true)
        setVisible(true);
    }

    // overriding a method to activate action listener because its extending to another file named event listener
    // what it does it the action that action out of the buttons are defined under this
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == submit){
            String username = tfusername.getText();
            String password = tfpassword.getText();

            try {
                Create_DB c = new Create_DB();
                // single inverted comma is used because in varchar value is store with a string 
                String query = " select * from login where username = '" + username + "' and password = '" + password + "'";
                // Resultset will give an error if "java.sql.*" file is not imported
                // whenever theres a ddl command as shown in line 95 we have to execute a function executeQuery because we are fetching values out of the database
                ResultSet rs = c.s.executeQuery(query);

                // to check whether username and password is invalid or valid
                // rs.next is used to show that username here is valid 
                if(rs.next()){
                    new Home();
                    setVisible(false);
                }
                // else is used here to run the code if the username and password is invalid
                else{
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password");
                    setVisible(false);
                }



            } catch (Exception e) {
                // TODO: handle exception
                e.printStackTrace();
            }
        }
        
        else if(ae.getSource() == close){
            
            setVisible(false);

        }
        
        else if(ae.getSource() == reset){
            tfusername.setText(" ");
            tfpassword.setText("");
        }
    }
    public static void main(String[]args){
        // we will make it store only if we have anything to do with it or we want to get any sort of work get done off of it 
        // making an ananymous object whill will call the default constructor 
        new Login();
    }
}