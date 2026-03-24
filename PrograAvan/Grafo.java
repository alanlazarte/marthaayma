import PrograAvan.Cola;
import PrograAvan.Lista;
import PrograAvan.Pila;

import java.util.Arrays;

public class Grafo {
    private int vertices;

    private  int  arcos;

    private  Lista<Integer>[] enlaces;

    public  Grafo(int v){
        vertices = v;
        arcos = 0;
        enlaces = new Lista[v];
        for (int i = 0; i<v; i++){
            enlaces[i] = new Lista<>();
        }
    }
    public int getVertices(){
        return vertices;
    }
    public void conectar (int v, int w){
        arcos ++;
        enlaces[v].insertar(w);
        enlaces[w].insertar(v);
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append(vertices + " vertices " + arcos + " arcos " + " enlaces " + "\n");
        for (int i = 0; i<vertices; i ++){
            s.append(i + " : ");
            for (int j : enlaces[i]){
                s.append( " "+ j );
            }
            s.append("\n");
        }
        return s.toString();
    }

    //Aumentar la busqueda de un nodo y con quienes estan enlazados
    public Iterable<Integer> getConexiones(int n)
    {
        return enlaces[n];
    }
/* 
    public boolean conectado(int v, int w)
    {
        Pila<Integer> frontera=new Pila<>();
        frontera.empilar(v);
        Integer nodo;
        while (!frontera.esta_vacio()){
            nodo=frontera.desempilar();
            if(nodo==w);{
                return true;
            }
            for(Integer i: enlaces[nodo])
            {
                frontera.empilar(i);
            }
        }
        return false;
    }
        */
    public boolean zonasConectadas(int zona1, int zona2) {
    for (int vecino : enlaces[zona1]) {
        if (vecino == zona2) {
            return true;
        }
    }
        return false;
    }

    public String listarZonasVecinas(int zona) {
    StringBuilder sb = new StringBuilder();

    for (int vecino : enlaces[zona]) {
        sb.append(vecino).append(" ");
    }

        return sb.toString();
    }

    public String bfsRutaCorta(int inicio, int fin) {
    boolean[] visitado = new boolean[vertices];
    int[] padre = new int[vertices];

    Cola<Integer> cola = new Cola<>();

    cola.encolar(inicio);
    visitado[inicio] = true;
    padre[inicio] = -1;

    while (!cola.esta_vacio()) {
        int actual = cola.desencolar();

        for (int vecino : enlaces[actual]) {
            if (!visitado[vecino]) {
                visitado[vecino] = true;
                padre[vecino] = actual;
                cola.encolar(vecino);

                if (vecino == fin) {
                    return reconstruirCamino(padre, inicio, fin);
                }
            }
        }
    }

    return "No hay camino";
}
    private String reconstruirCamino(int[] padre, int inicio, int fin) {
    String camino = "";
    int actual = fin;

    while (actual != -1) {
        camino = actual + " -> " + camino;
        actual = padre[actual];
    }

    return camino;
}
public void dfs(int inicio) {
    boolean[] visitado = new boolean[vertices];

    Pila<Integer> pila = new Pila<>();
    pila.empilar(inicio);

    while (!pila.esta_vacio()) {
        int actual = pila.desempilar();

        if (!visitado[actual]) {
            visitado[actual] = true;
            System.out.print(actual + " ");

            for (int vecino : enlaces[actual]) {
                if (!visitado[vecino]) {
                    pila.empilar(vecino);
                }
            }
        }
    }
}

}
