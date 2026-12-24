package modelo;

public abstract class Usuario
{
    private static int proximoId;
    private final int id;
    private String nome;
    private String email;

    protected Usuario(int proximoId, String nome, String email) {
        Usuario.proximoId = proximoId;
        this.id = proximoId;
        this.nome = nome;
        this.email = email;
    }

    public final int getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    
    public abstract int limiteLivros();
    public abstract int limitePrazoDias();
    public abstract double calcularMulta(long diasAtraso);
    public abstract String getTipo();

}