
// a classe e generica <T>, permitindo que ela armazene qualquer tipo de objeto
public class Q1ArrayStack<T> {
    private T[] a; // array q armazena os elementos da pilha
    private int n; // o numero de elementos atualmente na pilha

    public Q1ArrayStack() {
        // Inicializa com uma capacidade pequena
        a = (T[]) new Object[10];
        n = 0;
    }

    // o push significa inserir um valor na pilha
    public void push(T x) {
        if (n == a.length) {
            resize(); // redimensiona se o array estiver cheio
        }

        a[n++] = x;
    }

    // o pop retira um valor da pilha
    public T pop() {
        if (n == 0) {
            return null; // ou lancar uma excecao
        }

        T x = a[n - 1];
        a[n - 1] = null; // ajuda o garbage collector
        n--;

        return x;
    }

    // serve para espiar retorna o elemento no topo sem removelo
    public T peek() {
        if (n == 0) {
            return null;
        }
        return a[n - 1];
    }

    private void resize() {
        int newSize = Math.max(1, 2 * a.length);
        T[] b = (T[]) new Object[newSize];
        System.arraycopy(a, 0, b, 0, n);
        a = b;
    }

    public int tamanho() {
        return n;
    }

    public boolean estaVazia() {
        return n == 0;
    }

}
