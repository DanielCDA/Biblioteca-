package modelo;

import interfaces.Emprestavel;
import interfaces.Pesquisavel;

public class Livro implements Emprestavel, Pesquisavel
{
    private static int proximoID;
    private final int id;
    private final int anoPublicacao;
    private final String titulo;
    private final String autor;
    private final String isbn;
    private boolean disponivel;
    private EstadoEmprestimo estado;

    public Livro(int proximoID, int anoPublicacao, String titulo, String autor, String isbn) {
        Livro.proximoID = proximoID;
        this.id = proximoID;
        this.anoPublicacao = anoPublicacao;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponivel = true;
        this.estado = EstadoEmprestimo.DEVOLVIDO;
    }

    public int getId() {
        return id;
    }

    public int getProximoID() {
        return proximoID;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean estaDisponivel() {
        return disponivel;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public EstadoEmprestimo getEstado() {
        return estado;
    }

    public void emprestar()
    {
        if (estaDisponivel()) {
            disponivel = false;
            estado = EstadoEmprestimo.ATIVO;
        } else {
            System.out.println("O livro não está disponível para empréstimo.");
        }
    }

    public void devolver()
    {
        if (!estaDisponivel()) {
            disponivel = true;
            estado = EstadoEmprestimo.DEVOLVIDO;
        } else {
            System.out.println("O livro esta disponivel, não é possível devolver.");
        }
    }

    public boolean correspondente(String termo) {
        return titulo.toLowerCase().contains(termo.toLowerCase()) ||
               autor.toLowerCase().contains(termo.toLowerCase()) ||
               isbn.toLowerCase().contains(termo.toLowerCase());
    }
}
