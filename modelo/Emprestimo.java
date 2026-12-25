import Modelo

public final class Emprestimo {
    private static int proximoId;
    private final int id;
    private Livro livro;
    private Usuario usuario;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataPrevista;
    private final LocalDate dataDevolucao;
    private EStadoEmprestimo estado;

    public Emprestimo(Livro livro, Usuario usuario, LocalDate dataEmprestimo, LocalDate dataPrevista, LocalDate dataDevolucao) {
        this.id = ++proximoId;
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevista = dataPrevista;   
        this.dataDevolucao = dataDevolucao;
        this.estado = EStadoEmprestimo.ATIVO;
    }

    public int getId() {
        return id;
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }
    
    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public EStadoEmprestimo getEstado() {
        return estado;
    }
}