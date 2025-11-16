import java.util.Scanner;

public class Q11 {
    public static boolean verificarPalindromo(String palavra) {
        Q1ArrayStack<Character> pilha = new Q1ArrayStack<>();
        Q1ArrayQueue<Character> fila = new Q1ArrayQueue<>();

        for (int i = 0; i < palavra.length(); i++) {
            char x = palavra.charAt(i);
            pilha.push(x);
            fila.enqueue(x);
        }

        while (!pilha.estaVazia() && !fila.estaVazia()) {
            if (pilha.pop() != fila.dequeue()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma palavra para verificar se é palíndromo: ");
        String palavra = sc.nextLine();

        if (verificarPalindromo(palavra)) {
            System.out.println("É um palíndromo!");
        } else {
            System.out.println("Não é um palíndromo.");
        }

        sc.close();
    }
}
