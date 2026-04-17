public class BookListArray implements BookListTAD {

    private int[] listaLivros;
    private int tamanho;
    private int capacidade;

    public BookListArray(int capacidade) {
        this.capacidade = capacidade;
        this.listaLivros = new int[capacidade];
        this.tamanho = 0;
    }

    // Inserir no fim
    @Override
    public boolean inserirFim(int idLivro) {

        if (estaCheia())
            return false;

        listaLivros[tamanho] = idLivro;
        tamanho++;

        return true;
    }

    // Inserir no início (SHIFT direita)
    @Override
    public boolean inserirInicio(int idLivro) {

        if (estaCheia())
            return false;

        for (int i = tamanho; i > 0; i--) {
            listaLivros[i] = listaLivros[i - 1];
        }

        listaLivros[0] = idLivro;
        tamanho++;

        return true;
    }

    // Inserir posição específica
    @Override
    public boolean inserirPosicao(int idLivro, int posicao) {

        if (estaCheia() || posicao < 0 || posicao > tamanho)
            return false;

        for (int i = tamanho; i > posicao; i--) {
            listaLivros[i] = listaLivros[i - 1];
        }

        listaLivros[posicao] = idLivro;
        tamanho++;

        return true;
    }

    // Remover fim
    @Override
    public boolean removerFim() {

        if (estaVazia())
            return false;

        tamanho--;

        return true;
    }

    // Remover início (SHIFT esquerda)
    @Override
    public boolean removerInicio() {

        if (estaVazia())
            return false;

        for (int i = 0; i < tamanho - 1; i++) {
            listaLivros[i] = listaLivros[i + 1];
        }

        tamanho--;

        return true;
    }

    // Remover posição
    @Override
    public boolean removerPosicao(int posicao) {

        if (estaVazia() || posicao < 0 || posicao >= tamanho)
            return false;

        for (int i = posicao; i < tamanho - 1; i++) {
            listaLivros[i] = listaLivros[i + 1];
        }

        tamanho--;

        return true;
    }

    // Remover por ID
    @Override
    public boolean removerPorId(int idLivro) {

        int pos = buscarPorId(idLivro);

        if (pos == -1)
            return false;

        return removerPosicao(pos);
    }

    // Buscar por ID
    @Override
    public int buscarPorId(int idLivro) {

        for (int i = 0; i < tamanho; i++) {

            if (listaLivros[i] == idLivro)
                return i;
        }

        return -1;
    }

    // Obter por posição
    @Override
    public int obter(int posicao) {

        if (posicao < 0 || posicao >= tamanho)
            return -1;

        return listaLivros[posicao];
    }

    // Verificar vazia
    @Override
    public boolean estaVazia() {
        return tamanho == 0;
    }

    // Verificar cheia
    @Override
    public boolean estaCheia() {
        return tamanho == capacidade;
    }

    // Retornar tamanho
    @Override
    public int tamanho() {
        return tamanho;
    }

    // Exibir lista
    @Override
    public void exibir() {

        if (estaVazia()) {
            System.out.println("Lista de livros vazia.");
            return;
        }

        System.out.print("Lista de livros: ");

        for (int i = 0; i < tamanho; i++) {
            System.out.print(listaLivros[i] + " ");
        }

        System.out.println();
    }
}