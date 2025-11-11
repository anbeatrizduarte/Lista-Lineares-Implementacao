public class Q9 {
    public static int calculadora(String expressao) {
        int[] pilha = new int[100];
        int topo = -1;

        String[] tokens = expressao.split(" ");

        for (String t : tokens) {
            if (t.equals("+")) {
                int b = pilha[topo--];
                int a = pilha[topo--];
                pilha[++topo] = a + b;
            } else if (t.equals("-")) {
                int b = pilha[topo--];
                int a = pilha[topo--];
                pilha[++topo] = a - b;
            } else if (t.equals("*")) {
                int b = pilha[topo--];
                int a = pilha[topo--];
                pilha[++topo] = a * b;
            } else if (t.equals("/")) {
                int b = pilha[topo--];
                int a = pilha[topo--];
                pilha[++topo] = a / b;
            } else {
                pilha[++topo] = Integer.parseInt(t);
            }
        }

        return pilha[topo];
    }

    public static void main(String[] args) {
        String expressao = "5 3 + 2 *"; // você pode mudar aqui
        System.out.println("Resultado: " + calculadora(expressao));
    }
}
