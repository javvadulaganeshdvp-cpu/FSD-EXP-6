package com.example.demo.controller;

import java.util.*;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Book;

@RestController
public class LibraryController {
	 List<Book> bookList = new ArrayList<>();

	    @GetMapping("/welcome")
	    public String welcome() {
	        return "Welcome to Online Library System";
	    }

	    @GetMapping("/count")
	    public int countBooks() {
	        return 100;
	    }

	    @GetMapping("/price")
	    public double price() {
	        return 350.50;
	    }

	    @GetMapping("/books")
	    public List<String> books() {
	        return Arrays.asList("Java Programming", "Spring Boot", "Data Structures");
	    }

	    @GetMapping("/books/{id}")
	    public String bookById(@PathVariable int id) {
	        return "Book details for ID: " + id;
	    }

	    @GetMapping("/search")
	    public String searchBook(@RequestParam String title) {
	        return "Searching for book: " + title;
	    }

	    @GetMapping("/author/{name}")
	    public String author(@PathVariable String name) {
	        return "Books written by " + name;
	    }

	    @PostMapping("/addbook")
	    public String addBook(@RequestBody Book book) {
	        bookList.add(book);
	        return "Book Added Successfully";
	    }

	    @GetMapping("/viewbooks")
	    public List<Book> viewBooks() {
	        return bookList;
	    }

}
