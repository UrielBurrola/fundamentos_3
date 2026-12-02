import java.util.*;

public class GrafoListas {

    ArrayList<Nodos> nodos;

    public GrafoListas(String texto){
        crearListaVertices(texto);
        //agregarAristas(texto);
    }

    private void crearListaVertices(String origen) {
        String[] lineas = origen.split("\\R");
        nodos = new ArrayList<>();
        String labelPeso = "";
        for (String linea : lineas) {
            String arista = linea.trim();
            if (arista.startsWith("{")) {
                arista = arista.substring(1).trim();
            }
            int etiqueta = arista.indexOf('[');
            if (etiqueta >= 0) {
                labelPeso = arista.substring(etiqueta);
                arista = arista.substring(0, etiqueta);
            } else
                continue;
            int peso = Integer.parseInt((labelPeso.charAt(labelPeso.indexOf("\"") + 1)) + "");
            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                agregarVertice(extremos[0].trim());
                agregarVertice(extremos[1].trim());

                Nodos nodo1 = obtenerNodo(extremos[0]);
                Nodos nodo2 = obtenerNodo(extremos[1]);

                if (nodo1 != null && nodo2 != null) {
                    nodo1.agregarAdyacente(nodo2, peso);
                    nodo2.agregarAdyacente(nodo1, peso);
                }
            }
        }
    }

    private void agregarVertice(String nombre) {
        for (Nodos nodo : nodos){
            if(nodo.getNombre().equals(nombre)){
                return;
            }
        }
        nodos.add(new Nodos(nombre));
    }

    private void agregarAristas(String origen) {
        String[] lineas = origen.split("\\R");
        String labelPeso = "";

        for (String linea : lineas){
            String arista = linea.trim();
            if (arista.startsWith("{")) {
                arista = arista.substring(1).trim();
            }
            int etiqueta = arista.indexOf('[');
            if (etiqueta >= 0) {
                labelPeso = arista.substring(etiqueta);
                arista = arista.substring(0, etiqueta);

            } else
                continue;
            int peso = Integer.parseInt((labelPeso.charAt(labelPeso.indexOf("\"") + 1)) + "");
            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                Nodos nodo1 = obtenerNodo(extremos[0]);
                Nodos nodo2 = obtenerNodo(extremos[1]);

                if (nodo1 != null && nodo2 != null) {
                    nodo1.agregarAdyacente(nodo2, peso);
                    nodo2.agregarAdyacente(nodo1, peso);
                }
            }
        }

    }

    public  void display(){
        for(Nodos n : nodos){
            n.display();
        }
    }

    private Nodos obtenerNodo(String nombre) {
        for(Nodos n : nodos){
            if(n.getNombre().equals(nombre))
                return n;
        }
        return null;
    }

    public void DFS(String verticeInicial, String verticeFinal){
        Nodos inicio = obtenerNodo(verticeInicial);
        Nodos destino = obtenerNodo(verticeFinal);

        if(inicio == null || destino == null){
            System.out.println("Uno o ambos vertices no exixten en el grafo ");
            return;
        }

        System.out.println("Recorrido desde " + verticeInicial + " a " + verticeFinal + " con DFS:");
        Stack<Nodos> stack = new Stack<>();
        stack.add(inicio);

        while(!stack.isEmpty()){

            Nodos actual = stack.pop();

            if(!actual.isVisitado()){

                actual.setVisitado(true);
                System.out.print(actual.getNombre() + " ");

                if (actual.getNombre().equals(destino.getNombre())){

                    System.out.println("\n Alcanzamos el vertice final.");
                    return;

                }
            }
            //Agregar Vecinos del indice actual
            for(Nodos vecino : actual.getAdyacentes()){
                if(!vecino.isVisitado()){
                    stack.push(nodos.get(nodos.indexOf(vecino)));
                }
            }
        }

    }

    public void BFS(String verticeInicial, String verticeFinal){
        Nodos inicio = obtenerNodo(verticeInicial);
        Nodos destino = obtenerNodo(verticeFinal);

        if(inicio == null || destino == null){
            System.out.println("Uno o ambos vertices no exixten en el grafo ");
            return;
        }

        System.out.println("Recorrido desde " + verticeInicial + " a " + verticeFinal + " con DFS:");
        Queue<Nodos> queue = new ArrayDeque<>();
        queue.add(inicio);

        while(!queue.isEmpty()){

            Nodos actual = queue.poll();

            if(!actual.isVisitado()){

                actual.setVisitado(true);
                System.out.print(actual.getNombre() + " ");

                if (actual.getNombre().equals(destino.getNombre())){

                    System.out.println("\n Alcanzamos el vertice final.");
                    return;

                }
            }
            //Agregar Vecinos del indice actual
            for(Nodos vecino : actual.getAdyacentes()){
                if(!vecino.isVisitado()){
                    queue.add(nodos.get(nodos.indexOf(vecino)));
                }
            }
        }

    }

    public String caminoMasCorto(String verticeInicial, String verticeFinal){
        Nodos inicio = obtenerNodo(verticeInicial);
        Nodos destino = obtenerNodo(verticeFinal);

        if (inicio == null || destino == null){
            return "uno o ambos vertices no existen en el grafo";
        }

        int[] distancia = new int[nodos.size()];
        Nodos[] anterior = new Nodos[nodos.size()];
        Stack<Nodos> visitados = new Stack<>();

        Arrays.fill(distancia, Integer.MAX_VALUE);
        Arrays.fill(anterior, null);
        distancia[nodos.indexOf(inicio)] = 0;

        for(int paso = 0; paso <= nodos.size(); paso++){
            Nodos actual = null;
            for(Nodos n : nodos){
                int indxN = nodos.indexOf(n);
                if(!visitados.contains(actual) && distancia[indxN] != Integer.MAX_VALUE && (actual == null || distancia[indxN] < distancia[nodos.indexOf(actual)])){
                    actual = n;
                }
                if(actual == null){
                    continue;
                }
                if( actual == destino){
                    break;
                }
                visitados.add(actual);
                ArrayList<Nodos> vecinos = actual.getAdyacentes();
                for(Nodos vecino : vecinos){
                    int peso = actual.getPeso(vecino);
                    if( peso > 0 && !visitados.contains(vecino) && distancia[nodos.indexOf(actual)] <= Integer.MAX_VALUE - peso){
                        int nuevaDistancia = distancia[nodos.indexOf(actual)] + peso;
                        if(nuevaDistancia < distancia[nodos.indexOf(vecino)]){
                            distancia[nodos.indexOf(vecino)] = nuevaDistancia;
                            anterior[nodos.indexOf(vecino)] = actual;
                        }
                    }
                }
            }
        }

        if(distancia[nodos.indexOf(destino)] == Integer.MAX_VALUE){
            return "No existe un camino entre " + verticeInicial + " y " + verticeFinal + ".";
        }
        ArrayList<Nodos> camino = new ArrayList<>();
        Nodos actual = destino;
        while(actual != null){
            camino.addFirst(actual);
            actual = anterior[nodos.indexOf(actual)];
        }
        String caminoS = "";
        camino.forEach(n -> caminoS.concat(n.toString()));
        return  "El camino mas corto de " + verticeInicial + " a " + verticeFinal + " es: " + caminoS;
    }

    public String caminoMasCortoPer(String verticeInicio, String verticeDestino){
        Nodos inicio = obtenerNodo(verticeInicio);
        Nodos destino = obtenerNodo(verticeDestino);

        if (inicio == null|| destino == null)
            return "Uno o ambos nodos no exiten en el grafo";

        Stack<Nodos> visitados = new Stack<>();

        Nodos actual = inicio;
        while(inicio != destino){
            ArrayList<Nodos> vecinos = actual.getAdyacentes();
            for(Nodos vecino : vecinos){

            }
        }
        return "lol";
    }

}
