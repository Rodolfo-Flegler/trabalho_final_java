public class Livro implements Publicacao {
    private String titulo;
    private int totalPaginas;
    private int paginaAtual;
    private boolean aberto;
    private Pessoa leitor;

    public Livro(String titulo, int totalPaginas, Pessoa leitor) {
        this.titulo = titulo;
        this.totalPaginas = totalPaginas;
        this.paginaAtual = 0;
        this.aberto = false;
        this.leitor = leitor;
    }

    @Override
    public void abrir() {
        if (this.aberto) {
            System.out.println("Erro: O livro já está aberto.");
        } else {
            this.aberto = true;
            System.out.println("O livro foi aberto.");
        }
    }

    @Override
    public void fechar() {
        if (!this.aberto) {
            System.out.println("Erro: O livro já está fechado.");
        } else {
            this.aberto = false;
            System.out.println("O livro foi fechado.");
        }
    }

    @Override
    public void folhear(int pagina) {
        if (pagina < 1 || pagina > totalPaginas) {
            System.out.println("Erro: Página inválida. O livro possui " + totalPaginas + " páginas.");
        } else {
            this.paginaAtual = pagina;
            System.out.println("Você folheou para a página " + pagina + ".");
        }
    }

    @Override
    public void avancarPagina() {
        if (paginaAtual >= totalPaginas) {
            System.out.println("Erro: Não é possível avançar, já estamos na última página.");
        } else {
            paginaAtual++;
            System.out.println("Você avançou para a página " + paginaAtual + ".");
        }
    }

    @Override
    public void recuarPagina() {
        if (paginaAtual <= 0) {
            System.out.println("Erro: Não é possível recuar, já estamos na primeira página.");
        } else {
            paginaAtual--;
            System.out.println("Você recuou para a página " + paginaAtual + ".");
        }
    }

    @Override
    public String detalhes() {
        return "Título: " + titulo + "\n" +
                "Leitor: " + leitor.getNome() + "\n" +
                "Página Atual: " + paginaAtual + " de " + totalPaginas;
    }
}
