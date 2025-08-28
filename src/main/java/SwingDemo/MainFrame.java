package SwingDemo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame{
private JTextField tFirstName;
private JTextField tLastName;
private JButton btnOK;
private JButton btnClear;
private JLabel lbWelcome;
private JPanel MainPanel;

    public MainFrame() {
        setContentPane(MainPanel);
        setTitle("WELCOME");
        setSize(450, 300);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);
        btnOK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String firstName = tFirstName.getText();
                String lastName = tLastName.getText();
                lbWelcome.setText("Don't you want me from your heart " + firstName + " " + lastName + "?");


            }
        });
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tFirstName.setText("");
                tLastName.setText("");
                lbWelcome.setText("");
            }
        });
    }

    public static void main(String[] args) {
        MainFrame frame = new MainFrame();

    }
}
