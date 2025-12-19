package ams;


// to import the color package
import java.awt.*; 
// to enable ActionListener
import java.awt.event.*;
// to import swing in our java file
import javax.swing.*;
import java.sql.*;

// 'Any class that contains "J" is a swing class'
public class Home extends JFrame implements ActionListener{
    
    // with the helpo of public specifier we will make a new class 
    public Home() {


        // to create our own layout we will use (Layout = null because we want to set our own layout and null value will change the default layout to zero)
        setLayout(null);


        // to display image on the front page
        // ImageIcon il = new ImageIcon(ClassLoader.getSystemResource("C:/Users/ASUS/OneDrive/Desktop/ams.java/src/ams/icons/frontimp.jpg"));
        // JLabel image = new JLabel(il);
        // image.setBounds(0, 0, 1600, 800);
        // add(image);
        java.net.URL imageURL = ClassLoader.getSystemResource("ams/icons/frontimp.jpg");

        if (imageURL != null) {
            ImageIcon i1 = new ImageIcon(imageURL);

            JLabel image = new JLabel(i1);
            image.setBounds(0, 0, 1920, 1080);
            add(image);


             // function to write on top of the image
            JLabel heading = new JLabel("Air India Welcomes You");
            heading.setBounds(710, 40, 400, 40);
            heading.setForeground(Color.BLUE);
            heading.setFont(new Font("Tahoma",Font.PLAIN, 36 ));
            image.add(heading);

            JMenuBar menubar = new JMenuBar();
            setJMenuBar (menubar);

            JMenu details = new JMenu("Details");
            menubar.add(details);

            JMenuItem flightDetails = new JMenuItem("Flight Details");
            flightDetails.addActionListener(this);
            details.add(flightDetails);

            JMenuItem customerDetails = new JMenuItem("Add Customer Details");
            customerDetails.addActionListener(this);
            details.add(customerDetails);

            JMenuItem bookFlight = new JMenuItem("Book Your Flight");
            bookFlight.addActionListener(this);
            details.add(bookFlight);

            JMenuItem journeyDetails = new JMenuItem("About Your Journey");
            journeyDetails.addActionListener(this);
            details.add(journeyDetails);

            JMenuItem ticketCancellation = new JMenuItem("Cancel Your Ticket");
            details.add(ticketCancellation);

            JMenu ticket = new JMenu("Ticket");
            menubar.add(ticket);

            JMenuItem boardingPass = new JMenuItem("Boarding Pass");
            ticket.add(boardingPass);

        } else {
            System.out.println("FATAL ERROR");
        }

        // to set the size of a frame
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // if we have to see the frame we will use the function called setVisible(true)
        setVisible(true);
    }

    // overriding a method to activate action listener because its extending to another file named event listener
    // what it does it the action that action out of the buttons are defined under this
    public void actionPerformed(ActionEvent ae) {
       
        String text = ae.getActionCommand();
        if (text.equals("Add Customer Details")) {
            new AddCustomer();
        }else if(text.equals("Flight Details")){
            new FlightInfo();
        }else if(text.equals("Book Your Flight")){
            new BookFlight();
        }else if(text.equals("About Your Journey")){
            new JourneyDetails();
        }
    }
    public static void main(String[]args){
        // we will make it store only if we have anything to do with it or we want to get any sort of work get done off of it 
        // making an ananymous object whill will call the default constructor 
        new Home();
    }
}
