package PrograAvan;


import java.io.Serializable;
import java.util.NoSuchElementException;

public class ArbolRN<Llave extends Comparable<Llave>, Valor> implements Serializable {

    private static final boolean ROJO = true;
    private static final boolean NEGRO = false;

    private Nodo raiz;

    // un arbol esta compesto por nodos
    private class Nodo implements Serializable {
        private Llave llave;
        private Valor valor;
        private Nodo izquierda;
        private Nodo derecha;
        private boolean color;
        private int tam;

        public Nodo(Llave llave, Valor valor, boolean color, int tam) {
            this.llave = llave;
            this.valor = valor;
            this.color = color;
            this.tam = tam;
        }
    }

    public ArbolRN() {
    }

    /***************************************************************************
     *  Metodos utilidades
     ***************************************************************************/
    // verificar si un enlace es rojo
    private boolean es_rojo(Nodo x) {
        if (x == null) return NEGRO;
        return x.color == ROJO;
    }

    // devolver numero de nodos de un s arbol de raiz x
    private int get_tam(Nodo x) {
        if (x == null) return 0;
        return x.tam;
    }

    public int get_tam() {
        return get_tam(raiz);
    }

    public boolean es_vacio() {
        return raiz == null;
    }

    /***************************************************************************
     *  Gestion de Arbol Rojo Negro
     ***************************************************************************/

    // devolver valor dada la llave
    public Valor get_valor_by_llave(Llave llave) {
        if (llave == null) throw new IllegalArgumentException("Indice no existe");
        return get_valor_by_llave(raiz, llave);
    }

    private Valor get_valor_by_llave(Nodo x, Llave llave) {
        // mientras existe un enlace
        while (x != null) {
            int cmp = llave.compareTo(x.llave);
            if (cmp < 0) x = x.izquierda;
            else if (cmp > 0) x = x.derecha;
            else return x.valor;
        }
        return null;
    }

    // verificar si llave existe en el arbol
    public boolean contiene(Llave llave) {
        return get_valor_by_llave(llave) != null;
    }

    // insertar en un arbol
    public void insertar(Llave llave, Valor val) {
        raiz = insertar(raiz, llave, val);
        raiz.color = NEGRO;
    }

    private Nodo insertar(Nodo x, Llave llave, Valor val) {
        if (x == null) {
            return new Nodo(llave, val, ROJO, 1);
        }
        int cmp = llave.compareTo(x.llave);
        if (cmp < 0) {
            x.izquierda = insertar(x.izquierda, llave, val);
        } else if (cmp > 0) {
            x.derecha = insertar(x.derecha, llave, val);
        } else {
            x.valor = val;
        }

        if (es_rojo(x.derecha) && !es_rojo(x.izquierda)) {
            x = rotar_izquierda(x);
        }
        if (es_rojo(x.izquierda) && es_rojo(x.izquierda.izquierda)) {
            x = rotar_derecha(x);
        }
        if (es_rojo(x.izquierda) && es_rojo(x.derecha)) {
            cambiar_color(x);
        }
        x.tam = get_tam(x.izquierda) + get_tam(x.derecha) + 1;

        return x;
    }

    // eliminar nodo con el menor indice
    public void elim_min() {
        if (es_vacio()) throw new NoSuchElementException("Arbol vacio");

        if (!es_rojo(raiz.izquierda) && !es_rojo(raiz.derecha))
            raiz.color = ROJO;

        raiz = elim_min(raiz);
        if (!es_vacio()) raiz.color = NEGRO;
    }

    private Nodo elim_min(Nodo x) {
        if (x.izquierda == null)
            return null;

        if (!es_rojo(x.izquierda) && !es_rojo(x.izquierda.izquierda))
            x = mover_rojo_izq(x);

        x.izquierda = elim_min(x.izquierda);
        return balancear(x);
    }

    // eliminar mayor
    public void elim_max() {
        if (es_vacio()) throw new NoSuchElementException("Arbol vacio");

        if (!es_rojo(raiz.izquierda) && !es_rojo(raiz.derecha))
            raiz.color = ROJO;

        raiz = elim_max(raiz);
        if (!es_vacio()) raiz.color = NEGRO;
    }

    private Nodo elim_max(Nodo x) {
        if (es_rojo(x.izquierda))
            x = rotar_derecha(x);
        if (x.derecha == null)
            return null;
        if (!es_rojo(x.derecha) && !es_rojo(x.derecha.izquierda))
            x = mover_rojo_der(x);
        x.derecha = elim_max(x.derecha);
        return balancear(x);
    }

    // eliminar nodo dada na llave
    public void delete(Llave llave) {
        if (!contiene(llave)) return;

        if (!es_rojo(raiz.izquierda) && !es_rojo(raiz.derecha))
            raiz.color = ROJO;

        raiz = delete(raiz, llave);
        if (!es_vacio()) raiz.color = NEGRO;
    }

    private Nodo delete(Nodo h, Llave llave) {

        if (llave.compareTo(h.llave) < 0) {
            if (!es_rojo(h.izquierda) && !es_rojo(h.izquierda.izquierda))
                h = mover_rojo_izq(h);
            h.izquierda = delete(h.izquierda, llave);
        } else {
            if (es_rojo(h.izquierda))
                h = rotar_derecha(h);
            if (llave.compareTo(h.llave) == 0 && (h.derecha == null))
                return null;
            if (!es_rojo(h.derecha) && !es_rojo(h.derecha.izquierda))
                h = mover_rojo_der(h);
            if (llave.compareTo(h.llave) == 0) {
                Nodo x = get_min(h.derecha);
                h.llave = x.llave;
                h.valor = x.valor;
                h.derecha = elim_min(h.derecha);
            } else h.derecha = delete(h.derecha, llave);
        }
        return balancear(h);
    }

    /***************************************************************************
     *  utilidades: movilidad de nosdos y enlaces
     ***************************************************************************/

    private Nodo rotar_derecha(Nodo h) {
        Nodo x = h.izquierda;
        h.izquierda = x.derecha;
        x.derecha = h;
        x.color = x.derecha.color;
        x.derecha.color = ROJO;
        x.tam = h.tam;
        h.tam = get_tam(h.izquierda) + get_tam(h.derecha) + 1;
        return x;
    }

    private Nodo rotar_izquierda(Nodo h) {
        Nodo x = h.derecha;
        h.derecha = x.izquierda;
        x.izquierda = h;
        x.color = x.izquierda.color;
        x.izquierda.color = ROJO;
        x.tam = h.tam;
        h.tam = get_tam(h.izquierda) + get_tam(h.derecha) + 1;
        return x;
    }

    private void cambiar_color(Nodo h) {
        h.color = !h.color;
        h.izquierda.color = !h.izquierda.color;
        h.derecha.color = !h.derecha.color;
    }

    private Nodo mover_rojo_izq(Nodo h) {
        cambiar_color(h);
        if (es_rojo(h.derecha.izquierda)) {
            h.derecha = rotar_derecha(h.derecha);
            h = rotar_izquierda(h);
            cambiar_color(h);
        }
        return h;
    }

    private Nodo mover_rojo_der(Nodo h) {
        cambiar_color(h);
        if (es_rojo(h.izquierda.izquierda)) {
            h = rotar_derecha(h);
            cambiar_color(h);
        }
        return h;
    }

    private Nodo balancear(Nodo h) {
        if (es_rojo(h.derecha))
            h = rotar_izquierda(h);
        if (es_rojo(h.izquierda) && es_rojo(h.izquierda.izquierda))
            h = rotar_derecha(h);
        if (es_rojo(h.izquierda) && es_rojo(h.derecha))
            cambiar_color(h);

        h.tam = get_tam(h.izquierda) + get_tam(h.derecha) + 1;
        return h;
    }

    public Llave get_min() {
        if (es_vacio()) throw new NoSuchElementException("Arbol Vacio");
        return get_min(raiz).llave;
    }

    private Nodo get_min(Nodo x) {
        if (x.izquierda == null) return x;
        else return get_min(x.izquierda);
    }

    public Llave get_max() {
        if (es_vacio()) throw new NoSuchElementException("Arbol vacio");
        return get_max(raiz).llave;
    }

    private Nodo get_max(Nodo x) {
        if (x.derecha == null) return x;
        else return get_max(x.derecha);
    }

    public Lista<Valor> recorrido_amplitud(){
        Lista<Valor> result = new Lista<>();
        Cola<Nodo> frontera = new Cola<>();
        frontera.encolar(raiz);
        Nodo x;
        while(!frontera.esta_vacio()){
            x = frontera.desencolar();
            if (x != null){
                result.insertar(x.valor);
                frontera.encolar(x.izquierda);
                frontera.encolar(x.derecha);}
        }
        return result;
    }

}
