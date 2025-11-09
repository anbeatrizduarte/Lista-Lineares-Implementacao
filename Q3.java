public class Q3 {

    public static <T> void transfer(Q1ArrayStack<T> S, Q1ArrayStack<T> T) {
        Q1ArrayStack<T> temp = new Q1ArrayStack<>();

        // inverter S dentro de temp
        while (S.tamanho() > 0) {
            temp.push(S.pop());
        }

        // passar de temp para T (mantendo a ordem original)
        while (temp.tamanho() > 0) {
            T.push(temp.pop());
        }
    }

    public static void main(String[] args) {
        Q1ArrayStack<Integer> S = new Q1ArrayStack<>();
        Q1ArrayStack<Integer> T = new Q1ArrayStack<>();

        S.push(1);
        S.push(2);
        S.push(3);

        System.out.print("Pilha S antes: ");
        while (S.tamanho() > 0) {
            System.out.print(S.pop() + " ");
        }
        System.out.println();

        S.push(1);
        S.push(2);
        S.push(3);

        transfer(S, T);

        System.out.print("Pilha T depois: ");
        while (T.tamanho() > 0) {
            System.out.print(T.pop() + " ");
        }
        System.out.println();
    }
}
