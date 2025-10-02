import java.util.LinkedList;

public class Pilha {
    private LinkedList<Integer> lista = new LinkedList<>();

    public void empilhar(int valor) {
        lista.addFirst(valor);
    }

    public int desempilhar() {
        return lista.removeFirst();
    }
}