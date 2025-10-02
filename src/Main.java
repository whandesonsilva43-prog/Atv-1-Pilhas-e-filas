public class Main {
    public static void main(String[] args) {
        Pilha pilha = new Pilha();
        pilha.empilhar(10);
        pilha.empilhar(20);
        pilha.empilhar(30);
        System.out.println("Desempilhado da Pilha: " + pilha.desempilhar());

        Fila fila = new Fila();
        fila.enfileirar(1);
        fila.enfileirar(2);
        fila.enfileirar(3);
        System.out.println("Desenfileirado da Fila: " + fila.desenfileirar()); 
    }
}