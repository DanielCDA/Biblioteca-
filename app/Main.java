package app;

import modelo.Livro;

public class java -cp . app.MainMain {
    public static void main(String[] args) {
        // Criação de livros
        Livro livro1 = new Livro(1, 2020, "Livro A", "Autor A", "123456789");
        Livro livro2 = new Livro(2, 2019, "Livro B", "Autor B", "987654321");

        // Testando a disponibilidade dos livros
        System.out.println("Livro 1 disponível? " + livro1.estaDisponivel());
        System.out.println("Livro 2 disponível? " + livro2.estaDisponivel());

        // Emprestando o livro 1
        livro1.emprestar();
        System.out.println("Livro 1 disponível após empréstimo? " + livro1.estaDisponivel());

        // Tentando emprestar o livro 1 novamente
        livro1.emprestar();

        // Devolvendo o livro 1
        livro1.devolver();
        System.out.println("Livro 1 disponível após devolução? " + livro1.estaDisponivel());
    }
}