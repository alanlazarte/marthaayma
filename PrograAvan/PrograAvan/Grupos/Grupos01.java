package PrograAvan.Grupos;

import java.util.Arrays;

public class Grupos01 {
    private int num_grupos;
    private int[] indices;

    public Grupos01(int num_grupos) {
        this.num_grupos = num_grupos;
        indices = new int[num_grupos];
        for(int i = 0; i < num_grupos; i++){
            indices[i] = i;
        }
    }
    // capturar grupo de un nodo dado
    public int get_grupo(int p){
        return indices[p];
    }
    // verificar conexion entre dos nodos
    public boolean conectados(int p, int q){
        return get_grupo(p) == get_grupo(q);
    }
    public void conectar(int p, int q){
        int p_id = get_grupo(p);
        int q_id = get_grupo(q);
        if (conectados(p,q)){
            return;
        }
        for (int i = 0; i < indices.length; i++){
            if (indices[i] == p_id){
                indices[i] = q_id;
            }
        }
        num_grupos--;
    }

    @Override
    public String toString() {
        return "Grupos{" +
                "num_grupos=" + num_grupos +
                ", indices=" + Arrays.toString(indices) +
                '}';
    }

    public int getNum_grupos() {
        return num_grupos;
    }
}
