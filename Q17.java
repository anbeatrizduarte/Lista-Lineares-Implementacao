public class Q17 {

    public static <E> Q12NodeClass<E> reverterlista(Q12NodeClass<E> no) {

        if (no == null || no.proximo == null) {
            return no;
        }

        Q12NodeClass<E> novaCabeca = reverterlista(no.proximo);

        no.proximo.proximo = no;
        no.proximo = null;

        return novaCabeca;
    }

    public static void main(String[] args) {

        Q12NodeClass<Integer> n1 = new Q12NodeClass<>(1);
        Q12NodeClass<Integer> n2 = new Q12NodeClass<>(2);
        Q12NodeClass<Integer> n3 = new Q12NodeClass<>(3);

        n1.proximo = n2;
        n2.proximo = n3;

        Q12NodeClass<Integer> novaCabeca = reverterlista(n1);

        Q12NodeClass<Integer> atual = novaCabeca;
        while (atual != null) {
            System.out.println(atual.elemento);
            atual = atual.proximo;
        }
    }
}
