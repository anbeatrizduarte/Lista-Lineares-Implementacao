public class Q15 {
    public static <E> int contarNos(Q12NodeClass<E> no) {
        if (no == null) {
            return 0;
        }
        return 1 + contarNos(no.proximo);
    }

    public static void main(String[] args) {

        Q12NodeClass<Integer> head = new Q12NodeClass<>(1);
        head.proximo = new Q12NodeClass<>(2);
        head.proximo.proximo = new Q12NodeClass<>(3);

        int total = Q15.contarNos(head);

        System.out.println("Total de nós: " + total);
    }
}
