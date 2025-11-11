public class Q4 {

    public static <T> void esvaziaPilha(Q1ArrayStack<T> pilha) {
        if (pilha.estaVazia()) {
            return;
        }

        pilha.pop();
        esvaziaPilha(pilha);
    }

    public class TestaQ4 {
        public static void main(String[] args) {
            Q1ArrayStack<Integer> pilha = new Q1ArrayStack<>();
            pilha.push(1);
            pilha.push(2);
            pilha.push(3);

            System.out.println("Tamanho antes: " + pilha.tamanho());
            Q4.esvaziaPilha(pilha);
            System.out.println("Tamanho depois: " + pilha.tamanho());
        }
    }

}
