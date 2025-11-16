public class Q12LinkedDeque<E> {
    private Q12NodeClass<E> inicio;
    private Q12NodeClass<E> fim;
    private int tamanho;

    public void adicionarInicio(E elemento) {
        Q12NodeClass<E> novo = new Q12NodeClass<>(elemento);

        novo.proximo = inicio;
        if (inicio != null)
            inicio.anterior = novo;

        inicio = novo;
        if (fim == null)
            fim = novo;

        tamanho++;
    }

    public void adicionarFim(E elemento) {
        Q12NodeClass<E> novo = new Q12NodeClass<>(elemento);

        novo.anterior = fim;
        if (fim != null)
            fim.proximo = novo;

        fim = novo;
        if (inicio == null)
            inicio = novo;

        tamanho++;
    }

    public E removerInicio() {
        if (estaVazia()) {
            throw new RuntimeException("Deque vazio");
        }

        E valor = inicio.elemento;
        inicio = inicio.proximo;

        if (inicio != null)
            inicio.anterior = null;
        else
            fim = null;

        tamanho--;
        return valor;
    }

    public E removerFim() {
        if (estaVazia()) {
            throw new RuntimeException("Deque vazio");
        }

        E valor = fim.elemento;
        fim = fim.anterior;

        if (fim != null)
            fim.proximo = null;
        else
            inicio = null;

        tamanho--;
        return valor;
    }

    public E primeiro() {
        if (estaVazia()) {
            throw new RuntimeException("Deque vazio");
        }

        return inicio.elemento;
    }

    public E ultimo() {
        if (estaVazia()) {
            throw new RuntimeException("Deque vazio");
        }

        return fim.elemento;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public int tamanho() {
        return tamanho;
    }
}
