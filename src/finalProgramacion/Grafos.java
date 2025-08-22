package finalProgramacion;

import java.util.LinkedList;
import java.util.Queue;

public class Grafos {
    private int mat[][]; //conexiones entre estaciones
    private String estaciones[];

    //inicializa grafo con matriz de adyacencia y nombres de estaciones
    public Grafos(int mat[][], int costos[][], String nom[]) {
        this.mat = mat;
        this.estaciones = nom;    
    }

    //verifica hay camino entre dos estaciones utilizando depth-first search
    public boolean hallaCamino(int origen, int llegada) {
        boolean visitado[] = new boolean[mat.length]; //array que registra estaciones visitadas
        return hallaCamino(origen, llegada, visitado); 
    }
   
    //marca la estación actual como visitada y explora todas las estaciones conectadas
    //que no fueron visitadas. Si encuentra la estación de llegada retorna true
    private boolean hallaCamino(int o, int l, boolean v[]) {
        v[o] = true; //marca la estación actual como visitada
        if (o == l) return true; //si la estación actual es la de llegada, retorna true
        for (int k = 0; k < v.length; k++) {
            if (mat[o][k] == 1 && !v[k]) { //si hay una conexión y no fue visitada
                // Asegurarse de que la conexión está permitida
                if ((o < 18 && k < 18) || (o >= 18 && k >= 18) || (o == 3 && k == 22) || (o == 22 && k == 3)) {
                    if (hallaCamino(k, l, v)) { //llama recursivamente al método
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    //búsqueda en anchura (bfs) para calcular distancia mínima entre estaciones
    public int calcularDistanciaMinima(int origen, int destino) {
        if (origen == destino) return 0; //si las estaciones son las mismas, la distancia es 0
        
        boolean[] visitado = new boolean[mat.length]; //el array registra estaciones visitadas
        int[] distancia = new int[mat.length]; //el array registra distancia desde la estación origen
        
        //cola para gestionar las estaciones por explorar
        Queue<Integer> cola = new LinkedList<>(); 
        cola.add(origen); //añade estación de origen a la cola
        visitado[origen] = true; //estación origen visitada
        distancia[origen] = 0; //inicializa distancia de origen a 0
        
        while (!cola.isEmpty()) { //continúa proceso de búsqueda
            int actual = cola.poll(); //obtener y remover la estación actual de la cola
            for (int i = 0; i < mat.length; i++) {
                if (mat[actual][i] == 1 && !visitado[i]) { //si hay una conexión y no ha sido visitada
                    // Asegurarse de que la conexión está permitida
                    if ((actual < 18 && i < 18) || (actual >= 18 && i >= 18) || (actual == 3 && i == 22) || (actual == 22 && i == 3)) {
                        cola.add(i);
                        visitado[i] = true;
                        distancia[i] = distancia[actual] + 1; //incrementa distancia
                        if (i == destino) return distancia[i]; //si se llega a destino, retornará la distancia
                    }
                }
            }
        }
        
        return -1; // Si no hay camino
    }
}