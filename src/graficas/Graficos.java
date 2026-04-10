package graficas;
import javax.swing.*;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;

public class Graficos extends JLabel implements ActionListener {

    private JLabel img, text;
    private JButton b1, b2, b3, b4;
    private JFrame frame;
    private byte val;
    private ImageIcon icon, icono;

    public synchronized void menu () throws InterruptedException, IllegalAccessError {

        frame = new JFrame("ESTRUCTURA DE DATOS I_PROYECTO II"); // El titulo de la ventana
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 800, 600); // <------------------------------- Recortar la imagen

        ////////-------- ACTION BUTTONS --------//////////
        b1 = new JButton("[1] Hoja de Presentaci\u00f3n");
        b1.setHorizontalAlignment(SwingConstants.LEFT);   
        b1.setBounds(50, 105, 173, 50);
        b1.addActionListener(this);

        b2 = new JButton("[2] Aplicaci\u00f3n de Pilas(Pal\u00edndromo)");
        b2.setHorizontalAlignment(SwingConstants.LEFT);  
        b2.setBounds(230, 105, 233, 50);
        b2.addActionListener(this);

        b3 = new JButton("[3] Colas Simples");
        b3.setHorizontalAlignment(SwingConstants.LEFT); 
        b3.setBounds(50, 170, 173, 50);
        b3.addActionListener(this);

        b4 = new JButton("[4] Salir");
        b4.setHorizontalAlignment(SwingConstants.LEFT);  
        b4.setBounds(230, 170, 233, 50);
        b4.addActionListener(this);

        ////////-------- ADD LABEL --------//////////
        text = new JLabel("OPCIONES A ESCOGER");
        text.setForeground(Color.RED);  
        text.setFont(new Font("Times New Roman", Font.BOLD, 36));
        text.setBounds(50, 35, 500, 50);
    
        ////////-------- ADD FRAME --------//////////
        panel.add(b1);
        panel.add(b2);
        panel.add(b3);
        panel.add(b4);
        panel.add(text);
        
        ////////-------- ADD FRAME --------//////////
        icon=new ImageIcon(this.getClass().getResource("/graficas/FondoE.jpg"));
        img= new JLabel(icon);
        img.setSize(498,270); //<----------------------------------El tamaño de la imagen
        panel.add(img);
        icono= new ImageIcon(this.getClass().getResource("logoutp.png"));
        frame.setIconImage(icono.getImage());

        ////////-------- SETT FRAME --------//////////
        frame.add(panel);
        frame.setSize(505, 305); //<----------------------------El tamaño de la ventana
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
        wait(0L, 0);
    }
    @Override
    public synchronized void actionPerformed (ActionEvent e) {
        if (e.getSource() == b1) {
            val = 1;
            notify();
            frame.setVisible(false);
        } else if (e.getSource() == b2) {
            val = 2;
            notify();
            frame.setVisible(false);
        }  else if (e.getSource() == b3) {
            val = 3;
            notify();
            frame.setVisible(false);
        }  else if (e.getSource() == b4) {
            val = 4;
            notify();
            frame.setVisible(false);
        }    
    }
    public byte getVal () {
        return val;
    }
}

