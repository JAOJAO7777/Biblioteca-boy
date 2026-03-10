// Classe dos livros
public class Livros {

    // Atributos do livro
    private String titulo;
    private String autor;
    private boolean emprestado; // true = emprestado | false = disponível

    // Construtor da classe
    public Livros(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.emprestado = false; // Todo livro começa disponível
    }

    // Método que retorna o título
    public String getTitulo() {
        return titulo;
    }

    // Método que retorna o autor
    public String getAutor() {
        return autor;
    }

    // Verifica se está emprestado
    public boolean isEmprestado() {
        return emprestado;
    }

    // Método para pegar o livro emprestado
    public void pegarEmprestado() {
        emprestado = true;
    }

    // Método para devolver o livro
    public void devolver() {
        emprestado = false;
    }
}