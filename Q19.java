public class Q19 {

    public static <E> Q12NodeClass<E> removerDuplicados(Q12NodeClass<E> head) {

        if (head == null)
            return null;

        Q12NodeClass<E> atual = head;

        while (atual != null) {

            Q12NodeClass<E> verificador = atual.proximo;

            while (verificador != null) {

                if (verificador.elemento.equals(atual.elemento)) {

                    if (verificador.proximo != null) {
                        verificador.proximo.anterior = verificador.anterior;
                    }

                    verificador.anterior.proximo = verificador.proximo;
                }

                verificador = verificador.proximo;
            }

            atual = atual.proximo;
        }

        return head;
    }

    public static <E> void imprimir(Q12NodeClass<E> head) {
        Q12NodeClass<E> atual = head;
        while (atual != null) {
            System.out.print(atual.elemento + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Q12NodeClass<Integer> n1 = new Q12NodeClass<>(3);
        Q12NodeClass<Integer> n2 = new Q12NodeClass<>(5);
        Q12NodeClass<Integer> n3 = new Q12NodeClass<>(3);
        Q12NodeClass<Integer> n4 = new Q12NodeClass<>(7);
        Q12NodeClass<Integer> n5 = new Q12NodeClass<>(5);

        n1.proximo = n2;
        n2.anterior = n1;
        n2.proximo = n3;
        n3.anterior = n2;
        n3.proximo = n4;
        n4.anterior = n3;
        n4.proximo = n5;
        n5.anterior = n4;

        System.out.print("Original: ");
        imprimir(n1);

        removerDuplicados(n1);

        System.out.print("Sem duplicados: ");
        imprimir(n1);
    }
}
