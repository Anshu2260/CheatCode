package Panel.src;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPage {
    LoginPage(){ JFrame frame=new JFrame("TXM_BOYZ");



        ImageIcon icon=new ImageIcon("logo.jpg");


        Border border=BorderFactory.createLineBorder(Color.RED.darker(),3);



        JLabel label=new JLabel();
        label.setIcon(icon);
        label.setBounds(0,0,400,400);


        JTextField userText=new JTextField();
        JPasswordField passText=new JPasswordField();


        userText.setBounds(190,130,150,30);
        passText.setBounds(190,170,150,30);


        userText.setBorder(border);
        passText.setBorder(border);

        userText.setBackground(Color.BLACK);
        passText.setBackground(Color.BLACK);

        userText.setForeground(Color.red);
        passText.setForeground(Color.red);


        JLabel userName=new JLabel("username");
        JLabel password=new JLabel("password");


        userName.setForeground(Color.RED);
        password.setForeground(Color.RED);

        userName.setBounds(60,130,100,30);
        password.setBounds(60,170,100,30);


        userName.setBorder(border);
        password.setBorder(border);


        JButton submit=new JButton("submit");
        submit.setBackground(Color.RED);
        submit.setBorder(border);
        submit.setFocusable(false);
        submit.setBounds(130,230,100,30);
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==submit){
                    frame.dispose();
                   Panel p=new Panel();
                }
            }
        });







        frame.add(userName);
        frame.add(password);
        frame.add(submit);
        frame.add(userText);
        frame.add(passText);
        frame.add(label);






        frame.setSize(400,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.BLACK.darker());
        frame.setResizable(false);
        frame.setIconImage(icon.getImage());
        frame.setLayout(null);
        frame.setVisible(true);
    }

    }

