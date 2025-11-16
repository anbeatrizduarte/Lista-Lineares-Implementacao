public class Q16 {

    public static <E> int contarNosCircular(Q12NodeClass<E> head) {

        if (head == null) {
            return 0;
        }

        int contador = 1;
        Q12NodeClass<E> atual = head.proximo;

        while (atual != head) {
            contador++;
            atual = atual.proximo;
        }

        return contador;
    }

    public static void main(String[] args) {

        Q12NodeClass<Integer> n1 = new Q12NodeClass<>(1);
        Q12NodeClass<Integer> n2 = new Q12NodeClass<>(2);
        Q12NodeClass<Integer> n3 = new Q12NodeClass<>(3);

        n1.proximo = n2;
        n2.proximo = n3;
        n3.proximo = n1;

        System.out.println(Q16.contarNosCircular(n1));
    }

}
