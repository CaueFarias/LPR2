package com.example.test;

import com.example.model.Author;
import com.example.model.Book;

public class TestBook {
    public static void main(String[] args) {
        // Crie e aloque o array de autores.
        Author[] authors = new Author[2];
        authors[0] = new Author("Autor 01", "autor01@somewhere.com.br", 'm');
        authors[1] = new Author("Autor 02", "autor02@nowhere.com.br", 'm');

        // Declarar e alocar a instância de um book.
        Book testeBook = new Book("Java for Dummy", authors, 19.99, 99);
        System.out.println(testeBook); // toString()

        // Testar Getters
        System.out.println("Nome do livro: " + testeBook.getName());
        System.out.println("Preço do livro: " + testeBook.getPrice());
        System.out.println("Quantidade do livro: " + testeBook.getQty());

        // Testar Setters
        testeBook.setPrice(29.99);
        testeBook.setQty(150);
        System.out.println("Novo preço do livro: " + testeBook.getPrice());
        System.out.println("Nova quantidade do livro: " + testeBook.getQty());

        // Testar autores
        Author[] bookAuthors = testeBook.getAuthors();
        for (Author author : bookAuthors) {
            System.out.println("Autor: " + author.getName() + " (" + author.getEmail() + ")");
        }
    }
}

//Caue Farias Martins CB3022595