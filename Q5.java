public class Q5 {

    public static <T> void inverterPilha(T[] arrayTemp) {
        Q1ArrayStack<T> pilha = new Q1ArrayStack<>();

        // empilhando os valores do array
        for (int i = 0; i < arrayTemp.length; i++) {
            pilha.push(arrayTemp[i]);
        }

        // desempilha os valores e coloca de novo (invertendo)
        for (int i = 0; i < arrayTemp.length; i++) {
            arrayTemp[i] = pilha.pop();
        }
    }

    public static void main(String[] args) {
        Integer[] numeros = { 1, 2, 3, 4, 5 };

        System.out.print("Antes: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        Q5.inverterPilha(numeros);

        System.out.print("Depois: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
    }
}
