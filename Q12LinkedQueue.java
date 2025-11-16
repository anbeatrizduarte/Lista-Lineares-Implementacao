public class Q12LinkedQueue<E> {
    private Q12NodeClass<E> inicio;
    private Q12NodeClass<E> fim;
    private int tamanho;

    public void enfileirar(E elemento) {
        Q12NodeClass<E> novo = new Q12NodeClass<>(elemento);

        if (inicio == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }

        tamanho++;
    }

    public E desenfileirar() {
        if (estaVazia()) {
            throw new RuntimeException("Fila vazia");
        }

        E valor = inicio.elemento;
        inicio = inicio.proximo;

        if (inicio == null) {
            fim = null;
        } else {
            inicio.anterior = null;
        }

        tamanho--;
        return valor;
    }

    public E primeiro() {
        if (estaVazia()) {
            throw new RuntimeException("Fila vazia");
        }

        return inicio.elemento;
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int tamanho() {
        return tamanho;
    }
}
