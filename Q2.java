public class Q2 {
    public static void main(String[] args) {
        Q1ArrayStack<Integer> pilha = new Q1ArrayStack<>();

        pilha.push(5);
        pilha.push(3);
        pilha.pop();
        pilha.push(2);
        pilha.push(8);
        pilha.pop();
        pilha.pop();
        pilha.push(9);
        pilha.push(1);
        pilha.pop();
        pilha.push(7);
        pilha.push(6);
        pilha.pop();
        pilha.pop();
        pilha.push(4);
        pilha.pop();
        pilha.pop();

        System.out.println("Tamanho final da pilha: " + pilha.tamanho());
        System.out.println("Topo da pilha: " + pilha.peek());
    }
}
