package PrograAvan.Grupos;

import java.util.Arrays;

public class Grupos04 {
    private int num_grupos;
    private int[] padres;
    private int[] niveles;

    public Grupos04(int num_grupos) {
        this.num_grupos = num_grupos;
        padres = new int[num_grupos];
        niveles = new int[num_grupos];

        for(int i=0; i< num_grupos; i++){
            padres[i] = i;
            niveles[i] = 0; // todos tienen de tamanio 1
        }
    }

    public int get_grupo(int p){
        while (p != padres[p]){
            p = padres[p];
        }
        return p;
    }

    public boolean conectados(int p, int q){
        return get_grupo(p) == get_grupo(q);
    }
    public void conectar(int p, int q){
        int raiz_p = get_grupo(p);
        int raiz_q = get_grupo(q);
        if (raiz_p == raiz_q)
            return;
        if (niveles[raiz_p] < niveles[raiz_q]){
            padres[raiz_p] = raiz_q;
        }
        else if(niveles[raiz_p]> niveles[raiz_q]){
            padres[raiz_q] = raiz_p;
        }
        else{
            padres[raiz_q] = raiz_p;
            niveles[raiz_p]++;
        }
        num_grupos--;
    }

    public int getNum_grupos() {
        return num_grupos;
    }

    @Override
    public String toString() {
        return "Grupos{" +
                "num_grupos=" + num_grupos +
                ", indices=" + Arrays.toString(padres) +
                '}';
    }

}
