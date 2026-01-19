import java.util.*;

public class Grafo {
    // Usamos un Map con el nombre del nodo y otro Map con destinos y sus distancias
    private Map<String, Map<String, Double>> adjVertices;

    public Grafo() {
        adjVertices = new HashMap<>();
    }

    public Map<String, Map<String, Double>> getAdjVerticesMap() {
        return adjVertices;
    }

    // Método para agregar vértices
    public void addVertex(String label) {
        adjVertices.putIfAbsent(label, new HashMap<>());
    }

    // Método para agregar una ruta con distancia entre dos nodos
    public void addEdge(String label1, String label2, double distancia) {
        adjVertices.get(label1).put(label2, distancia);
        adjVertices.get(label2).put(label1, distancia);
    }

    // Obtener rutas de un nodo
    public Map<String, Double> getAdjVertices(String label) {
        return adjVertices.get(label);
    }

    public void printGraph() {
        for (String vertex : adjVertices.keySet()) {
            System.out.print(vertex + " -> ");
            for (Map.Entry<String, Double> entry : adjVertices.get(vertex).entrySet()) {
                System.out.print(entry.getKey() + "(" + entry.getValue() + ") ");
            }
            System.out.println();
        }
    }
}


