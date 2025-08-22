package finalProgramacion;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        String[] estaciones = {
            "Plaza de Mayo", "Peru", "Piedras", "Lima", "Saenz Peña", "Congreso", 
            "Pasco", "Alberti", "Plaza Miserere", "Loria", "Castro Barros", 
            "Rio de Janeiro", "Acoyte", "Primera Junta", "Puan", "Carabobo", 
            "San José de Flores", "San Pedrito", 
            "Retiro", "General San Martin", "Lavalle", "Diagonal Norte", 
            "Avenida de Mayo", "Moreno", "Independencia", "San Juan", "Constitucion"
        };
        
        //matriz de adyacencia para representar las conexiones entre estaciones
        int mat[][] = new int[27][27]; 
        
        //Linea A (agregar conexiones)
        mat[0][1] = mat[1][0] = 1;  // Plaza de Mayo <-> Perú
        mat[1][2] = mat[2][1] = 1;  // Perú <-> Piedras
        mat[2][3] = mat[3][2] = 1;  // Piedras <-> Lima
        mat[3][4] = mat[4][3] = 1;  // Lima <-> Sáenz Peña
        mat[4][5] = mat[5][4] = 1;  // Sáenz Peña <-> Congreso
        mat[5][6] = mat[6][5] = 1;  // Congreso <-> Pasco
        mat[6][7] = mat[7][6] = 1;  // Pasco <-> Alberti
        mat[7][8] = mat[8][7] = 1;  // Alberti <-> Plaza Miserere
        mat[8][9] = mat[9][8] = 1;  // Plaza Miserere <-> Loria
        mat[9][10] = mat[10][9] = 1;  // Loria <-> Castro Barros
        mat[10][11] = mat[11][10] = 1;  // Castro Barros <-> Río de Janeiro
        mat[11][12] = mat[12][11] = 1;  // Río de Janeiro <-> Acoyte
        mat[12][13] = mat[13][12] = 1;  // Acoyte <-> Primera Junta
        mat[13][14] = mat[14][13] = 1;  // Primera Junta <-> Puan
        mat[14][15] = mat[15][14] = 1;  // Puan <-> Carabobo
        mat[15][16] = mat[16][15] = 1;  // Carabobo <-> San José de Flores
        mat[16][17] = mat[17][16] = 1;  // San José de Flores <-> San Pedrito

        //Linea C (agregar conexiones)
        mat[18][19] = mat[19][18] = 1;  // Retiro <-> General San Martín
        mat[19][20] = mat[20][19] = 1;  // General San Martín <-> Lavalle
        mat[20][21] = mat[21][20] = 1;  // Lavalle <-> Diagonal Norte
        mat[21][22] = mat[22][21] = 1;  // Diagonal Norte <-> Avenida de Mayo
        mat[22][23] = mat[23][22] = 1;  // Avenida de Mayo <-> Moreno
        mat[23][24] = mat[24][23] = 1;  // Moreno <-> Independencia
        mat[24][25] = mat[25][24] = 1;  // Independencia <-> San Juan
        mat[25][26] = mat[26][25] = 1;  // San Juan <-> Constitución

        //Combinacion entre Linea A y Linea C
        mat[3][22] = mat[22][3] = 1;  // Combinacion Lima <-> Avenida de Mayo 

        Grafos g = new Grafos(mat, mat, estaciones);

        //se inicializa la interfaz
        SwingUtilities.invokeLater(() -> {
            Igu subte = new Igu(g, estaciones);
            subte.setVisible(true);
        });
    }
}



