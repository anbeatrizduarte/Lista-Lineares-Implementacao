public class Q8 {
    public static boolean verificarParenteses(String expressao) {
        Q1ArrayStack<Character> pilha = new Q1ArrayStack<>();

        for (int i = 0; i < expressao.length(); i++) {
            char x = expressao.charAt(i);

            if (x == '(') {
                pilha.push(x);
            } else if (x == ')') {
                if (pilha.estaVazia()) {
                    return false;
                }
                pilha.pop();
            }
        }

        return pilha.estaVazia();

    }

    public static void main(String[] args) {
        String exp1 = "(1 + 2) * (3 + 4)";
        String exp2 = "((1 + 2) * (3 + 4)";

        System.out.println("Expressão: " + exp1 + "  Bem formada: " + verificarParenteses(exp1));
        System.out.println("Expressão: " + exp2 + "  Bem formada: " + verificarParenteses(exp2));
    }
}
