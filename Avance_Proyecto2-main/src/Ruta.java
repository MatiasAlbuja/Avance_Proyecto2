public class Ruta {
    private String nombre;
    private int prioridad;
    private double distancia;
    private double tiempoEstimado;

    public Ruta(String nombre, int prioridad, double distancia, double tiempoEstimado) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.distancia = distancia;
        this.tiempoEstimado = tiempoEstimado;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public double getDistancia() {
        return distancia;
    }

    public double getTiempoEstimado() {
        return tiempoEstimado;
    }

    @Override
    public String toString() {
        return "Ruta :" + nombre +
                " Prioridad: " + prioridad +
                " Distancia: " + distancia + "Km" +
                " Tiempo Estimado: " + tiempoEstimado + "Min";
    }
}
