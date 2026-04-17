public class Main {

    public static void main(String[] args) {

        BookListTAD livros = new BookListArray(10);

        System.out.println("=== INSERÇÕES ===");

        livros.inserirFim(101);
        livros.inserirFim(102);
        livros.inserirFim(103);

        livros.exibir();

        livros.inserirInicio(100);
        livros.exibir();

        livros.inserirPosicao(999, 2);
        livros.exibir();

        System.out.println("\n=== REMOÇÕES ===");

        livros.removerInicio();
        livros.exibir();

        livros.removerPorId(102);
        livros.exibir();

        livros.removerFim();
        livros.exibir();

        System.out.println("\n=== BUSCA ===");

        int pos = livros.buscarPorId(999);

        System.out.println("Livro 999 encontrado na posição: " + pos);

        System.out.println("\n=== ESTADO ===");

        System.out.println("Tamanho atual: " + livros.tamanho());
        System.out.println("Está vazia? " + livros.estaVazia());
        System.out.println("Está cheia? " + livros.estaCheia());
    }
}