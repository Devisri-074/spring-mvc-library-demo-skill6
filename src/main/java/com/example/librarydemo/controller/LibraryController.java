package com.example.librarydemo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.librarydemo.model.Book;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 1 Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    // 2 Count books
    @GetMapping("/count")
    public int countBooks() {
        return 100;
    }

    // 3 Book price
    @GetMapping("/price")
    public double getPrice() {
        return 499.99;
    }

    // 4 List of books
    @GetMapping("/books")
    public List<String> getBooks() {

        List<String> books = new ArrayList<>();
        books.add("Java Programming");
        books.add("Spring Boot Guide");
        books.add("Data Structures");

        return books;
    }

    // 5 Book by id
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book details for ID : " + id;
    }

    // 6 Search book
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book : " + title;
    }

    // 7 Author name
    @GetMapping("/author/{name}")
    public String authorName(@PathVariable String name) {
        return "Books written by author : " + name;
    }

    // 8 Add book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {

        bookList.add(book);
        return "Book Added Successfully";
    }

    // 9 View books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}