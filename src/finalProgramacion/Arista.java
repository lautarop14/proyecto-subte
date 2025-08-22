package finalProgramacion;

public class Arista {
	private String origen;
    private String destino;
    private int costo;

    public Arista(String origen, String destino, int costo) {
        this.origen = origen;
        this.destino = destino;
        this.costo = costo;
    }

    @Override
    public String toString() {
        return "Arista{" + "origen=" + origen + ", destino=" + destino + ", costo=" + costo + '}';
    }
}
