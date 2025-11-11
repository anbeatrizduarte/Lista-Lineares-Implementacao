public class Q7 {
    public static void main(String[] args) {
        Q1ArrayDeque<Integer> deque = new Q1ArrayDeque<>();

        deque.adicionarInicio(4);
        deque.adicionarFim(8);
        deque.adicionarFim(9);
        deque.adicionarInicio(5);

        deque.ultimo();
        deque.removerInicio();
        deque.removerFim();
        deque.adicionarFim(7);
        deque.primeiro();
        deque.ultimo();
        deque.adicionarFim(6);
        deque.removerInicio();
        deque.removerInicio();

        System.out.print("Deque final: ");
        while (!deque.estaVazio()) {
            System.out.print(deque.removerInicio() + " ");
        }
    }
}
