public class Main {
    public static void main(String[] args) {

        Pessoa pessoa = new Pessoa("Allan Massariol", 30, "Masculino");

        Livro livro = new Livro("Aprendizado Java", 100, pessoa);

        livro.abrir();
        livro.folhear(150);

        System.out.println(livro.detalhes());

        livro.avancarPagina();
        System.out.println(livro.detalhes());
    }
}
