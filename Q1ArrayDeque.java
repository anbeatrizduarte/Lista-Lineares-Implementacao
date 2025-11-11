public class Q1ArrayDeque<T> {
    private T[] a;
    private int j;
    private int n;

    public Q1ArrayDeque() {
        a = (T[]) new Object[10];
        j = 0;
        n = 0;
    }

    public void adicionarInicio(T x) {
        if (n == a.length) {
            redimensionar();
        }

        j = (j - 1 + a.length) % a.length;
        a[j] = x;
        n++;
    }

    public void adicionarFim(T x) {
        if (n == a.length) {
            redimensionar();
        }

        int fim = (j + n) % a.length;
        a[fim] = x;
        n++;
    }

    public T removerInicio() {
        if (n == 0)
            return null;

        T x = a[j];
        a[j] = null;
        j = (j + 1) % a.length;
        n--;
        return x;
    }

    public T removerFim() {
        if (n == 0)
            return null;

        int fim = (j + n - 1 + a.length) % a.length;
        T x = a[fim];
        a[fim] = null;
        n--;
        return x;
    }

    private void redimensionar() {
        int newSize = Math.max(1, 2 * n);
        T[] b = (T[]) new Object[newSize];
        for (int i = 0; i < n; i++) {
            b[i] = a[(j + i) % a.length];
        }
        a = b;
        j = 0;
    }

    public int tamanho() {
        return n;
    }

    // Retorna o primeiro elemento sem remover
    public T primeiro() {
        if (n == 0)
            return null;
        return a[j];
    }

    // Retorna o último elemento sem remover
    public T ultimo() {
        if (n == 0)
            return null;
        return a[(j + n - 1 + a.length) % a.length];
    }

    // Verifica se está vazia
    public boolean estaVazio() {
        return n == 0;
    }
}
