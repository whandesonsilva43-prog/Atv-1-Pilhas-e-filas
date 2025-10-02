import java.util.LinkedList;

public class Fila {
    private LinkedList<Integer> lista = new LinkedList<>();

    public void enfileirar(int valor) {
        lista.addLast(valor); 
    }

    public int desenfileirar() {
        return lista.removeFirst();
    }
}