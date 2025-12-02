import java.util.List;

public class Q5 {

    public static <T> void inverterLista(List<T> lista) {
        Q1ArrayStack<T> pilha = new Q1ArrayStack<>();

        for (T elem : lista) {
            pilha.push(elem);
        }

        lista.clear();

        while (!pilha.estaVazia()) {
            lista.add(pilha.pop());
        }
    }

    public static void main(String[] args) {
        List<Integer> lista = new java.util.ArrayList<>();
        lista.add(1);
        lista.add(2);
        lista.add(3);
        lista.add(4);
        lista.add(5);

        System.out.println("Antes: " + lista);
        inverterLista(lista);
        System.out.println("Depois: " + lista);
    }
}
