import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Bank Account Class
class BankAccount {

    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    // Deposit Method
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    // Withdraw Method
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // Check Balance Method
    public double checkBalance() {
        return balance;
    }
}


// ATM Machine Class
class ATM {

    private BankAccount account;

    public ATM(BankAccount account) {
        this.account = account;
    }


    public String deposit(double amount) {

        if (account.deposit(amount)) {
            return "Deposit Successful\nAmount: ₹" + amount;
        }

        return "Invalid Deposit Amount";
    }


    public String withdraw(double amount) {

        if (account.withdraw(amount)) {
            return "Withdrawal Successful\nAmount: ₹" + amount;
        }

        return "Insufficient Balance or Invalid Amount";
    }


    public String checkBalance() {

        return "Available Balance: ₹" + account.checkBalance();
    }
}


// Main GUI Class
public class ATMInterface extends JFrame implements ActionListener {


    private ATM atm;

    private JTextField amountField;
    private JLabel balanceLabel;

    private JButton depositButton;
    private JButton withdrawButton;
    private JButton balanceButton;
    private JButton exitButton;


    public ATMInterface() {


        BankAccount account = new BankAccount(50000);
        atm = new ATM(account);


        setTitle("ATM Banking System");
        setSize(500,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(25,25,25));

        add(panel);



        // Heading
        JLabel title = new JLabel("ATM MACHINE");
        title.setBounds(140,30,250,40);
        title.setFont(new Font("Arial",Font.BOLD,30));
        title.setForeground(Color.WHITE);

        panel.add(title);



        // Amount Label
        JLabel amountLabel = new JLabel("Enter Amount");
        amountLabel.setBounds(70,100,150,30);
        amountLabel.setFont(new Font("Arial",Font.BOLD,16));
        amountLabel.setForeground(Color.WHITE);

        panel.add(amountLabel);



        // Amount Field
        amountField = new JTextField();

        amountField.setBounds(220,100,180,35);
        amountField.setFont(new Font("Arial",Font.PLAIN,16));

        panel.add(amountField);



        // Buttons

        depositButton = new JButton("Deposit");
        withdrawButton = new JButton("Withdraw");
        balanceButton = new JButton("Check Balance");
        exitButton = new JButton("Exit");


        depositButton.setBounds(70,170,150,45);
        withdrawButton.setBounds(250,170,150,45);

        balanceButton.setBounds(70,250,150,45);
        exitButton.setBounds(250,250,150,45);



        panel.add(depositButton);
        panel.add(withdrawButton);
        panel.add(balanceButton);
        panel.add(exitButton);



        // Balance Display

        balanceLabel = new JLabel("Welcome! Please select transaction");
        balanceLabel.setBounds(70,350,350,40);
        balanceLabel.setFont(new Font("Arial",Font.BOLD,15));
        balanceLabel.setForeground(Color.GREEN);

        panel.add(balanceLabel);



        // Action Listener

        depositButton.addActionListener(this);
        withdrawButton.addActionListener(this);
        balanceButton.addActionListener(this);
        exitButton.addActionListener(this);


        setVisible(true);
    }



    public void actionPerformed(ActionEvent e){


        if(e.getSource()==exitButton){

            JOptionPane.showMessageDialog(this,
                    "Thank You For Using ATM");

            System.exit(0);
        }



        if(e.getSource()==balanceButton){

            String result = atm.checkBalance();

            balanceLabel.setText(result);
        }



        if(e.getSource()==depositButton){

            transaction("deposit");
        }



        if(e.getSource()==withdrawButton){

            transaction("withdraw");
        }

    }



    private void transaction(String type){


        try{


            double amount =
            Double.parseDouble(amountField.getText());


            String message;


            if(type.equals("deposit")){

                message = atm.deposit(amount);

            }
            else{

                message = atm.withdraw(amount);

            }


            JOptionPane.showMessageDialog(this,message);

            balanceLabel.setText(atm.checkBalance());

            amountField.setText("");



        }
        catch(Exception e){

            JOptionPane.showMessageDialog(this,
                    "Please Enter Valid Amount");

        }

    }



    public static void main(String args[]){

        new ATMInterface();

    }

}