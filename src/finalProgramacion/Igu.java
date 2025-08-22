package finalProgramacion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Igu extends JFrame {
    private JComboBox<String> estacionOrigen; //desplegable
    private JComboBox<String> estacionDestino;
    private JTextArea salida; //resultados

    public Igu(Grafos grafo, String[] estaciones) {
        setTitle("Red de Subte");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel ventana = new JPanel();
        ventana.setLayout(new BorderLayout());

        JPanel seleccionPanel = new JPanel();
        seleccionPanel.setLayout(new GridLayout(3, 2));

        JLabel etiquetaOrigen = new JLabel("Estación de origen:");
        JLabel etiquetaDestino = new JLabel("Estación de destino:");

        //se inicializa el desplegable con lista de estaciones
        estacionOrigen = new JComboBox<>(estaciones);
        estacionDestino = new JComboBox<>(estaciones);

        JButton botonBuscarCamino = new JButton("Buscar Camino");

        seleccionPanel.add(etiquetaOrigen);
        seleccionPanel.add(estacionOrigen);
        seleccionPanel.add(etiquetaDestino);
        seleccionPanel.add(estacionDestino);
        seleccionPanel.add(new JLabel()); // espacio vacío
        seleccionPanel.add(botonBuscarCamino);

        ventana.add(seleccionPanel, BorderLayout.NORTH);

        salida = new JTextArea();
        salida.setEditable(false); //false impide que se pueda escribir en la zona de salida
        JScrollPane panelDesplazamiento = new JScrollPane(salida);
        ventana.add(panelDesplazamiento, BorderLayout.CENTER);

        add(ventana);

        //acción al hacer click en buscar
        botonBuscarCamino.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int origen = estacionOrigen.getSelectedIndex(); //obtener índice de la estación de origen
                int destino = estacionDestino.getSelectedIndex(); //obtener índice de la etación de destino
                boolean hayCamino = grafo.hallaCamino(origen, destino); //verificar si hay camino
                int distancia = grafo.calcularDistanciaMinima(origen, destino); //calcular distancia mínima
                
                if (hayCamino) {
                    salida.append("¿Hay camino entre " + estaciones[origen] + " y " + estaciones[destino] + "? Sí\n");
                    salida.append("Distancia: " + distancia + " estaciones\n");
                } else {
                    salida.append("¿Hay camino entre " + estaciones[origen] + " y " + estaciones[destino] + "? No\n");
                }
            }
        });
    }
}

