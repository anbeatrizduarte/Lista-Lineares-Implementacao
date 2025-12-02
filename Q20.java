class Node<T> {
    T valor;
    Node<T> proximo;
    Node<T> anterior;

    Node(T valor) {
        this.valor = valor;
    }
}

public class Q20<T> {
    private Node<T> head;
    private Node<T> cauda;

    public void append(T valor) {
        Node<T> novoNo = new Node<>(valor);
        if (head == null) {
            head = cauda = novoNo;
        } else {
            cauda.proximo = novoNo;
            novoNo.anterior = cauda;
            cauda = novoNo;
        }
    }

    public void imprimir() {
        Node<T> atual = head;
        while (atual != null) {
            System.out.print(atual.valor + " -> ");
            atual = atual.proximo;
        }
        System.out.println("None");
    }

    public void reverse() {
        Node<T> atual = head;
        Node<T> temp = null;

        while (atual != null) {
            temp = atual.proximo;
            atual.proximo = atual.anterior;
            atual.anterior = temp;

            atual = atual.anterior;
        }

        Node<T> x = head;
        head = cauda;
        cauda = x;
    }

    public static void main(String[] args) {
        Q20<Integer> lista = new Q20<>();

        for (int v : new int[] { 10, 20, 30, 40 }) {
            lista.append(v);
        }

        System.out.println("Lista original:");
        lista.imprimir();

        lista.reverse();
        System.out.println("Lista invertida:");
        lista.imprimir();
    }
}
