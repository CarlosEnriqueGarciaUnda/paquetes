package com.app.main;
import com.app.git.formulario;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        System.out.println("---Aplicacion principal----");
        SwingUtilities.invokeLater(new Runnable() {
            public void run(){
                formulario frame = new formulario();
                frame.setVisible(true);
            }
        });
    }
}
