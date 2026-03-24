public class TestGrafo {
    public static void main(String[] args) {

        Grafo g = new Grafo(6);

        g.conectar(0,1);
        g.conectar(0,2);
        g.conectar(1,3);
        g.conectar(2,3);
        g.conectar(3,4);
        g.conectar(4,5);

        System.out.println(g);

        System.out.println("Conectados 0-1: " + g.zonasConectadas(0,1));

        System.out.println("Vecinos de 3: " + g.listarZonasVecinas(3));

        System.out.println("Ruta corta 0 → 5:");
        System.out.println(g.bfsRutaCorta(0,5));

        System.out.println("DFS desde 1:");
        g.dfs(1);
    }
}
