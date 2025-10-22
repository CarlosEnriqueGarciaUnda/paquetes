package com.app.git;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.lib.

public class formulario extends JFrame{
    private JPanel panel1;
    private JTextField txtEntrada;
    private JButton btnDuplicar;
    private JLabel lblNumero;
    private JLabel lblResultado;

    public formulario(JPanel panel1) throws HeadlessException {
        this.panel1 = panel1;
    }

    public formulario(String title, JPanel panel1) throws HeadlessException {
        super(title);
        this.panel1 = panel1;
    }

    public formulario(String title, GraphicsConfiguration gc, JPanel panel1) {
        super(title, gc);
        this.panel1 = panel1;
    }

    public formulario(GraphicsConfiguration gc, JPanel panel1) {
        super(gc);
        this.panel1 = panel1;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("formulario");
        frame.setContentPane(new formulario().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public formulario() {
        btnDuplicar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularDoble();
            }
        });
    }

    public void calcularDoble(){
        try{
            int numero = Integer.parseInt(txtEntrada.getText());
            ServicioCalulo sc= new ServicioCalculo();
            int resultado = sc.duplicar(numero);

            lblResultado.setText("Resultado: "+ resultado);
        } catch(NumberFormatException e){
            lblResultado.setText("Resultado: error");
        }
    }
}
