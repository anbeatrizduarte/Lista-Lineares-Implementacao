public class Q18 {

    public static Q12NodeClass<Integer> positivos = null;
    public static Q12NodeClass<Integer> negativos = null;

    public static void separar(Q12NodeClass<Integer> head) {

        Q12NodeClass<Integer> atual = head;

        while (atual != null) {

            if (atual.elemento >= 0) {
                positivos = inserirNoFim(positivos, atual.elemento);
            } else {
                negativos = inserirNoFim(negativos, atual.elemento);
            }

            atual = atual.proximo;
        }
    }

    private static Q12NodeClass<Integer> inserirNoFim(Q12NodeClass<Integer> head, int valor) {

        Q12NodeClass<Integer> novo = new Q12NodeClass<>(valor);

        if (head == null) {
            return novo;
        }

        Q12NodeClass<Integer> atual = head;

        while (atual.proximo != null) {
            atual = atual.proximo;
        }

        atual.proximo = novo;

        return head;
    }

    public static void imprimir(Q12NodeClass<Integer> head) {
        Q12NodeClass<Integer> atual = head;
        while (atual != null) {
            System.out.print(atual.elemento + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Q12NodeClass<Integer> n1 = new Q12NodeClass<>(3);
        Q12NodeClass<Integer> n2 = new Q12NodeClass<>(-5);
        Q12NodeClass<Integer> n3 = new Q12NodeClass<>(10);
        Q12NodeClass<Integer> n4 = new Q12NodeClass<>(-2);
        Q12NodeClass<Integer> n5 = new Q12NodeClass<>(8);

        n1.proximo = n2;
        n2.proximo = n3;
        n3.proximo = n4;
        n4.proximo = n5;

        separar(n1);

        System.out.print("Positivos: ");
        imprimir(positivos);

        System.out.print("Negativos: ");
        imprimir(negativos);
    }
}
