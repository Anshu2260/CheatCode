package Panel.src;

import jdk.jfr.Enabled;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.jar.JarEntry;

public class Panel {
    Panel(){
        JFrame frame=new JFrame("TXM_BOYZ");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400,400);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.BLACK);

        ImageIcon icon=new ImageIcon("logo.jpg");

        JLabel background =new JLabel();
        background.setIcon(icon);
        background.setBounds(0,0,400,400);

        JLabel label=new JLabel("UserName : Anshu@2260");
        label.setForeground(Color.RED.brighter());
        label.setBounds(230,0,200,30);

        JToggleButton Sniper1=new JToggleButton("off");
        JToggleButton smg1=new JToggleButton("off");
        JToggleButton ar1=new JToggleButton("off");


        Sniper1.setFocusable(false);
        smg1.setFocusable(false);
        ar1.setFocusable(false);


        Sniper1.setBackground(Color.BLACK);
        Sniper1.setForeground(Color.RED);
        Sniper1.setBounds(170,150,100,30);

        smg1.setBackground(Color.BLACK);
        smg1.setForeground(Color.RED);
        smg1.setBounds(170,190,100,30);

        ar1.setBackground(Color.BLACK);
        ar1.setForeground(Color.RED);
        ar1.setBounds(170,230,100,30);


        Sniper1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (Sniper1.isSelected()){
                    Sniper1.setText("Enabled");
                    Sniper1.setForeground(Color.RED);
                    Sniper1.setBackground(Color.BLACK);
                }else {
                    Sniper1.setText("off");
                    Sniper1.setForeground(Color.RED);
                    Sniper1.setBackground(Color.BLACK);
                }
            }
        });

        smg1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (smg1.isSelected()){
                    smg1.setText("Enabled");
                    smg1.setForeground(Color.RED);
                    smg1.setBackground(Color.BLACK);
                }else {
                    smg1.setText("off");
                    smg1.setForeground(Color.RED);
                    smg1.setBackground(Color.BLACK);
                }
            }
        });

        ar1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (ar1.isSelected()){
                    ar1.setText("Enabled");
                    ar1.setForeground(Color.RED);
                    ar1.setBackground(Color.BLACK);
                }else {
                    ar1.setText("off");
                    ar1.setForeground(Color.RED);
                    ar1.setBackground(Color.BLACK);
                }
            }
        });


        JLabel sniper =new JLabel("Sniper");
        JLabel smg =new JLabel("SMG");
        JLabel ar =new JLabel("AR");

        sniper.setBounds(100,150,100,30);
        smg.setBounds(100,190,100,30);
        ar.setBounds(100,230,100,30);

        sniper.setForeground(Color.RED);
        smg.setForeground(Color.RED);
        ar.setForeground(Color.RED);



        frame.add(sniper);
        frame.add(smg);
        frame.add(ar);
        frame.add(Sniper1);
        frame.add(smg1);
        frame.add(ar1);
        frame.add(label);
        frame.setIconImage(icon.getImage());
        frame.add(background);


        frame.setResizable(false);
        frame.setVisible(true);



    }
}
