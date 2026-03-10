// Classe do usuário
public class Usuario {

    private String nome;
    private String telefone;
    private String email;

    // Construtor
    public Usuario(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    // Retorna o nome
    public String getNome() {
        return nome;
    }

    // Retorna o telefone
    public String getTelefone() {
        return telefone;
    }

    // Retorna o email
    public String getEmail() {
        return email;
    }

}