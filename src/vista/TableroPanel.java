/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import controlador.JuegoController;

public class TableroPanel extends JPanel {

    private JuegoController controller;

    private int selF = -1, selC = -1; //variable que guarda la piezza seleccionada
    private boolean seleccionandoHueco = true;

    public TableroPanel(JuegoController c) {
        this.controller = c;

        setPreferredSize(new Dimension(400,400));
        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                detectarClick(e.getX(), e.getY()); 
            }
        });
    }

    private void detectarClick(int mouseX, int mouseY) {

        int size = 5;
        int spacing = 50;
        int radio = 20;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j <= i; j++) {

                int x = (getWidth()/2) - (i * spacing / 2) + (j * spacing);
                int y = 50 + i * spacing;

                double distancia = Math.sqrt(
                    Math.pow(mouseX - x, 2) + Math.pow(mouseY - y, 2)
                );

                if (distancia <= radio) {
                    manejarClick(i, j);
                    return;
                }
            }
        }
    }

    private void manejarClick(int f, int c) {

        if (seleccionandoHueco) {
            controller.inicializarHueco(f, c);
            seleccionandoHueco = false;
            repaint();
            return;
        }

        if (selF == -1) {
 // Solo permite seleccionar si hay pieza (ocupada=true)
            if (!controller.getJuego().tablero.matriz[f][c].ocupada) return;

            selF = f;  //guarda la pieza seleccionada
            selC = c;

        } else {
// ya hay una pieza seleccionada, intenta mover
            if (controller.mover(selF, selC, f, c)) {
            
            }
 // movimiento exitoso
            selF = -1;
        }

        repaint();
    }

 @Override
protected void paintComponent(Graphics g) {  // dibuja cada celda
    super.paintComponent(g);

    int size = 5;
    int spacing = 50;

    for (int i = 0; i < size; i++) {
        for (int j = 0; j <= i; j++) {

            int x = (getWidth()/2) - (i * spacing / 2) + (j * spacing);
            int y = 50 + i * spacing;

 
            if (i == selF && j == selC) { //FR04
                g.setColor(Color.YELLOW);
                g.fillOval(x-5, y-5, 30, 30);
            }// resaltado de destinos validos verde RF04
            else if (selF != -1 &&  // hay una pieza seleccionada
                controller.getJuego().tablero.validarMovimiento(selF, selC, i, j)) {

                g.setColor(Color.GREEN);
                g.fillOval(x-5, y-5, 30, 30);    //dibuja círculo verde
            }
            if (controller.getJuego().tablero.matriz[i][j].ocupada) {
                g.setColor(Color.BLACK);
                g.fillOval(x, y, 20, 20);
            } else {
                g.setColor(Color.GRAY);
                g.drawOval(x, y, 20, 20);
            }
        }
    }
}
}