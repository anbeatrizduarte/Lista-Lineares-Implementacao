public class Q14 {
    public static <E> Q12NodeClass<E> concatenarListas(Q12NodeClass<E> L, Q12NodeClass<E> M) {

        if (L == null) {
            return M;
        }

        Q12NodeClass<E> atual = L;

        while (atual.proximo != null) {
            atual = atual.proximo;
        }

        atual.proximo = M;

        return L;
    }

    public static void main(String[] args) {

        Q12NodeClass<Integer> L = new Q12NodeClass<>(1);
        L.proximo = new Q12NodeClass<>(2);

        Q12NodeClass<Integer> M = new Q12NodeClass<>(3);
        M.proximo = new Q12NodeClass<>(4);

        // Concatenar
        Q12NodeClass<Integer> resultado = Q14.concatenarListas(L, M);

        Q12NodeClass<Integer> atual = resultado;
        while (atual != null) {
            System.out.print(atual.elemento + " ");
            atual = atual.proximo;
        }
    }

}
