public class Q13 {

    public static <E> Q12NodeClass<E> encontrarPenultimo(Q12NodeClass<E> head) {

        if (head == null || head.proximo == null) {
            return null;
        }

        Q12NodeClass<E> atual = head;

        while (atual.proximo.proximo != null) {
            atual = atual.proximo;
        }

        return atual;
    }

    public static void main(String[] args) {

        Q12NodeClass<Integer> head = new Q12NodeClass<>(1);
        Q12NodeClass<Integer> atual = head;

        for (int i = 2; i <= 4; i++) {
            atual.proximo = new Q12NodeClass<>(i);
            atual = atual.proximo;
        }

        Q12NodeClass<Integer> penultimo = Q13.encontrarPenultimo(head);

        if (penultimo != null) {
            System.out.println("Penúltimo nó: " + penultimo.elemento);
        } else {
            System.out.println("A lista não possui penúltimo nó.");
        }
    }
}
