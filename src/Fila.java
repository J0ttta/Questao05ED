class Fila {
    private int[] elementos;
    private int inicio, fim, tamanho;

    public Fila(int capacidade) {
        elementos = new int[capacidade];
        inicio = 0;
        fim = -1;
        tamanho = 0;
    }

    public void enqueue(int valor) {
        if (tamanho < elementos.length) {
            fim = (fim + 1) % elementos.length;
            elementos[fim] = valor;
            tamanho++;
        } else {
            System.out.println("Fila cheia!");
        }
    }

    public int dequeue() {
        if (!isEmpty()) {
            int valor = elementos[inicio];
            inicio = (inicio + 1) % elementos.length;
            tamanho--;
            return valor;
        }
        throw new RuntimeException("Fila vazia!");
    }

    public int peek() {
        if (!isEmpty()) {
            return elementos[inicio];
        }
        throw new RuntimeException("Fila vazia!");
    }

    public boolean isEmpty() {
        return tamanho == 0;
    }

    public static void main(String[] args) {
        Fila fila = new Fila(5);
        fila.enqueue(10);
        fila.enqueue(20);
        fila.enqueue(30);

        System.out.println("Primeiro: " + fila.peek());

        while (!fila.isEmpty()) {
            System.out.println("Removido: " + fila.dequeue());
        }
    }
}
