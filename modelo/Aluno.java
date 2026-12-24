package modelo;

public class Aluno extends Usuario
{
    private String curso;
    private static final int LIMITE_LIVROS = 3;
    private static final int LIMITE_PRAZO_DIAS = 7;
    private static final double MULTA_POR_DIA = 100;


    public Aluno(int proximoId, String nome, String email, String curso) {
        super(proximoId, nome, email);
        this.curso = curso;
    }

    public String getCurso()
    {
        return curso;
    }

    public void setCurso(String curso)
    {
        this.curso = curso;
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
        return "Aluno";
    }
}