package vista;

import javax.swing.*;
import java.awt.*;
import controlador.JuegoController;

public class JuegoView extends JFrame {

    private JuegoController controller;
    private TableroPanel tableroPanel;

    public JuegoView() {
        controller = new JuegoController();
        setTitle("Come Solo");
        setSize(500, 500);
        setLayout(new BorderLayout());

        tableroPanel = new TableroPanel(controller);

        add(tableroPanel, BorderLayout.CENTER);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}