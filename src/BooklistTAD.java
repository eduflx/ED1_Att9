public interface BookListTAD {

    // Inserções
    boolean inserirFim(int idLivro);
    boolean inserirInicio(int idLivro);
    boolean inserirPosicao(int idLivro, int posicao);

    // Remoções
    boolean removerFim();
    boolean removerInicio();
    boolean removerPosicao(int posicao);
    boolean removerPorId(int idLivro);

    // Consultas
    int buscarPorId(int idLivro);
    int obter(int posicao);

    // Estado
    boolean estaVazia();
    boolean estaCheia();
    int tamanho();

    // Utilitário
    void exibir();
}