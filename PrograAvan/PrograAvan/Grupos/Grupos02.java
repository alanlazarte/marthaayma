package PrograAvan.Grupos;

import java.util.Arrays;

public class Grupos02 {
    private int num_grupos;
    private int[] padres;

    public Grupos02(int num_grupos) {
        this.num_grupos = num_grupos;
        padres = new int[num_grupos];
        for(int i = 0; i < num_grupos; i++){
            padres[i] = i;
        }
    }
    // capturar grupo de un nodo dado
    public int get_grupo(int p){
        while (p != padres[p]){
            p = padres[p];
        }
        return p;
    }
    // verificar conexion entre dos nodos
    public boolean conectados(int p, int q){
        return get_grupo(p) == get_grupo(q);
    }
    public void conectar(int p, int q){
        int raiz_p = get_grupo(p);
        int raiz_q = get_grupo(q);
        if (conectados(p, q)){
            return;
        }
        padres[raiz_p] = raiz_q;
        num_grupos--;
    }

    @Override
    public String toString() {
        return "Grupos{" +
                "num_grupos=" + num_grupos +
                ", indices=" + Arrays.toString(padres) +
                '}';
    }

    public int getNum_grupos() {
        return num_grupos;
    }
}
