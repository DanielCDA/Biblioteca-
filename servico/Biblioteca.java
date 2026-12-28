package servico;

public class Biblioteca
{
    private final List<Livro> lista;
    private final List<Usuario> usuarios;
    private final List<Emprestimo> emprestimos;

    public Biblioteca() {
        this.lista = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    public void addLivro(Livro livro) {
        lista.add(livro);
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void registrarEmprestimo(Emprestimo emprestimo) {
        emprestimos.add(emprestimo);
    }

    public Emprestimo Emprestar (int idUsuario, int idLivro, LocalDate dataEmprestimo) {
        Usuario usuario = usuarios.stream()
                .filter(u -> u.getId() == idUsuario)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));

        Livro livro = lista.stream()
                .filter(l -> l.getId() == idLivro)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Livro não encontrado"));

        if (livro.isDisponivel()) {
            LocalDate dataPrevista = dataEmprestimo.plusDays(usuario.limitePrazoDias());
            Emprestimo emprestimo = new Emprestimo(livro, usuario, dataEmprestimo, dataPrevista, null);
            registrarEmprestimo(emprestimo);
            livro.setDisponivel(false);
            return emprestimo;
        } else {
            throw new LivroIndisponivelException("Livro não disponível para empréstimo");
        }
    }

    public boolean devolverLivro(int idEmprestimo, LocalDate dataDevolucao) {
        Emprestimo emprestimo = emprestimos.stream()
                .filter(e -> e.getId() == idEmprestimo)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Empréstimo não encontrado"));

        if (emprestimo.getEstado() == EStadoEmprestimo.ATIVO) {
            emprestimo.getLivro().setDisponivel(true);
            emprestimo.setDataDevolucao(dataDevolucao);
            emprestimo.setEstado(EStadoEmprestimo.DEVOLVIDO);
            return true;
        } else {
            throw new IllegalStateException("Empréstimo já foi devolvido ou cancelado");
        }
    }

    public List<Emprestimo> listarEmprestimosAtrasados() {
        LocalDate hoje = LocalDate.now();
        return emprestimos.stream()
                .filter(e -> e.getEstado() == EStadoEmprestimo.ATIVO && e.getDataPrevista().isBefore(hoje))
                .collect(Collectors.toList());
    }

    public List<Livro> listarLivros( String termo) {
        return lista.stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(termo.toLowerCase()))
                .collect(Collectors.toList());
    }

    private int buscarLivro(int idLivro) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == idLivro) {
                return i;
            }
        }
        return -1; 
    }
    
    private int buscarUsuario(int idUsario)
    {
        int i = 0;
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == idUsario) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private int contarAtivos(String usuario)
    {
        int count = 0;
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getUsuario().getNome().equals(usuario) && emprestimo.getEstado() == EStadoEmprestimo.ATIVO) {
                count++;
            }
        }
        return count;
    }

    private int buscarEmprestimo(int idEmprestimo) {
        int i = 0;
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getId() == idEmprestimo) {
                return i;
            }
            i++;
        }
        return -1; 
    }
}