import java.util.ArrayList;

public class Nodos {
    private String nombre;
    private ArrayList<Nodos> adyacentes;
    private ArrayList<Integer> pesos;
    private boolean visitado;

    public Nodos(String nombre){
        this.nombre = nombre;
        this.adyacentes = new ArrayList<>();
        this.pesos = new ArrayList<>();
        this.visitado = false;
    }

    public void setVisitado(boolean estado){
        this.visitado = estado;
    }

    public boolean isVisitado(){
        return visitado;
    }

    public void agregarAdyacente(Nodos nodo, int peso){
        adyacentes.add(nodo);
        pesos.add(peso);
    }

    public void display(){
        System.out.print(nombre);
        System.out.println("|Adyacentes: ");
        for(int i = 0; i < adyacentes.size(); i++){
            System.out.println(adyacentes.get(i).nombre + " : " + pesos.get(i) + " ");
        }
        System.out.println();
    }

    public String getNombre(){
        return nombre;
    }

    public ArrayList<Nodos> getAdyacentes(){
        return adyacentes;
    }

    public int getPeso(Nodos nodo){
        if (adyacentes.contains(nodo))
            return pesos.get(adyacentes.indexOf(nodo));
        else
            return -1;
    }

    @Override
    public String toString(){
        return nombre;
    }
}
