public interface Publicacao {
    void abrir();
    void fechar();
    void folhear(int pagina);
    void avancarPagina();
    void recuarPagina();
    String detalhes();
}
