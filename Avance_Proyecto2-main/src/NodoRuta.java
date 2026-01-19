public class NodoRuta {
    Ruta ruta;
    NodoRuta izquierdo;
    NodoRuta derecho;

    public NodoRuta(Ruta ruta) {
        this.ruta = ruta;
        this.izquierdo = null;
        this.derecho = null;
    }
}
