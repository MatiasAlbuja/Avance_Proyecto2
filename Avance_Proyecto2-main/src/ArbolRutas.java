import java.util.ArrayList;
import java.util.List;

public class ArbolRutas {
    private NodoRuta raiz;

    public ArbolRutas() {
        raiz = null;
    }

    public void insertar(Ruta ruta) {
        raiz = insertarRec(raiz, ruta);
    }

    private NodoRuta insertarRec(NodoRuta actual, Ruta ruta) {
        if (actual == null) {
            return new NodoRuta(ruta);
        }
        if (ruta.getPrioridad() < actual.ruta.getPrioridad()) {
            actual.izquierdo = insertarRec(actual.izquierdo, ruta);
        } else {
            actual.derecho = insertarRec(actual.derecho, ruta);
        }
        return actual;

    }

    public List<Ruta> inOrden() {
        List<Ruta> lista = new ArrayList<>();
        inOrdenRec(raiz, lista);
        return lista;
    }

    private void inOrdenRec(NodoRuta nodo, List<Ruta> lista) {
        if (nodo != null) {
            inOrdenRec(nodo.izquierdo, lista);
            lista.add(nodo.ruta);
            inOrdenRec(nodo.derecho, lista);
        }
    }
}
