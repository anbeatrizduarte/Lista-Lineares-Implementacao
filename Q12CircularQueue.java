public class Q12CircularQueue<E> {
    private E[] dados;
    private int inicio = 0;
    private int tamanho = 0;

    @SuppressWarnings("unchecked")
    public Q12CircularQueue(int capacidade) {
        dados = (E[]) new Object[capacidade];
    }

    public void enfileirar(E elemento) {
        if (tamanho == dados.length) {
            throw new RuntimeException("Fila cheia");
        }

        int fim = (inicio + tamanho) % dados.length;
        dados[fim] = elemento;
        tamanho++;
    }

    public E desenfileirar() {
        if (estaVazia()) {
            throw new RuntimeException("Fila vazia");
        }

        E valor = dados[inicio];
        dados[inicio] = null;
        inicio = (inicio + 1) % dados.length;
        tamanho--;
        return valor;
    }

    public E primeiro() {
        if (estaVazia()) {
            throw new RuntimeException("Fila vazia");
        }

        return dados[inicio];
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public int tamanho() {
        return tamanho;
    }
}
