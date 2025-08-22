package finalProgramacion;

public class ColaEstatica implements Cola {
	private Object datos[];
    private int p, u;

    public ColaEstatica(int max) {
        datos = new Object[max];
        p = u = 0;
    }

    @Override
    public void agregar(Object dato) {
        datos[u] = dato;
        u = (u + 1) % datos.length;
    }

    @Override
    public Object remover() {
        Object aux = datos[p];
        p = (p + 1) % datos.length;
        return aux;
    }

    @Override
    public Object verFrente() {
        return datos[p];
    }

    @Override
    public boolean esVacia() {
        return p == u;
    }
}
