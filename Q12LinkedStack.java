public class Q12LinkedStack<E> {
    private Q12NodeClass<E> topo;
    private int tamanho;

    public void empilhar(E elemento) {
        Q12NodeClass<E> novo = new Q12NodeClass<>(elemento);
        novo.proximo = topo;
        topo = novo;
        tamanho++;
    }

    public E desempilhar() {
        if (estaVazia())
            throw new RuntimeException("Pilha vazia");

        E valor = topo.elemento;
        topo = topo.proximo;
        tamanho--;
        return valor;
    }

    public E topo() {
        if (estaVazia())
            throw new RuntimeException("Pilha vazia");
        return topo.elemento;
    }

    public boolean estaVazia() {
        return topo == null;
    }

    public int tamanho() {
        return tamanho;
    }
}
