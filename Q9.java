public class Q9 {

    public static String[] prefixaParaInfixaEPosfixa(String expressaoPrefixa) {

        Q1ArrayStack<String> pilhaInfixa = new Q1ArrayStack<>();
        Q1ArrayStack<String> pilhaPosfixa = new Q1ArrayStack<>();

        String[] tokens = expressaoPrefixa.split(" ");

        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i];

            if (token.matches("\\d+")) {
                pilhaInfixa.push(token);
                pilhaPosfixa.push(token);
            } else {

                String op1 = pilhaInfixa.pop();
                String op2 = pilhaInfixa.pop();
                String infixa = "(" + op1 + " " + token + " " + op2 + ")";
                pilhaInfixa.push(infixa);

                String op1p = pilhaPosfixa.pop();
                String op2p = pilhaPosfixa.pop();
                String posfixa = op1p + " " + op2p + " " + token;
                pilhaPosfixa.push(posfixa);
            }
        }

        return new String[] { pilhaInfixa.pop(), pilhaPosfixa.pop() };
    }

    public static void main(String[] args) {

        String expr = "* + 2 3 4";

        String[] resultado = prefixaParaInfixaEPosfixa(expr);

        System.out.println("Prefixa:  " + expr);
        System.out.println("Infixa:   " + resultado[0]);
        System.out.println("Pós-fixa: " + resultado[1]);
    }
}
