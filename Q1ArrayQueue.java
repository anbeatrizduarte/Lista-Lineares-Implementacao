public class Q1ArrayQueue<T> {
    private T[] a;
    private int j; // indice do primeiro elemento
    private int n; // numero de elementos na fila

    public Q1ArrayQueue() {
        a = (T[]) new Object[10];
        j = 0;
        n = 0;
    }

    public boolean enqueue(T x) {
        if (n == a.length) {
            redimensionar();
        }

        a[(j + n) % a.length] = x; // exemplo: (0 + 0) % 5 = 0, ent o valor e o primeiro elemento
        n++;
        return true;

    }

    public T dequeue() {
        if (n == 0) {
            return null;
        }

        T x = a[j];
        a[j] = null;
        j = (j + 1) % a.length; // exemplo: j = (0 + 1) % 5 = 1
        n--;

        return x;
    }

    private void redimensionar() {
        int newSize = Math.max(1, 2 * n); // cria um array de tamanho dobrado
        T[] b = (T[]) new Object[newSize]; // organiza a fila
        for (int i = 0; i < n; i++) {
            b[i] = a[(j + i) % a.length];
        }

        a = b; // a fila principal passa a ser a nova
        j = 0; // o indice deve voltar a 0
    }

    public int tamanho() {
        return n;
    }

    public boolean estaVazia() {
        return n == 0;
    }

}
