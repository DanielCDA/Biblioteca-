package modelo;


public class Professor extends Usuario
{
    private String departamento;
    private static final int LIMITE_LIVROS = 5;
    private static final int LIMITE_PRAZO_DIAS = 15;
    private static final double MULTA_POR_DIA = 50;

    public Professor(int proximoId, String nome, String email, String departamento) {
        super(proximoId, nome, email);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public int limiteLivros() {
        return LIMITE_LIVROS;
    }

    @Override
    public int limitePrazoDias() {
        return LIMITE_PRAZO_DIAS;
    }

    @Override
    public double calcularMulta(long diasAtraso) {
        if (diasAtraso <= 0) {
            return 0.0;
        }
        return diasAtraso * MULTA_POR_DIA;
    }

    @Override
    public String getTipo() {
        return "Professor";
    }
}