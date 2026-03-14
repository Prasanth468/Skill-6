
package com.example.library;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

 private List<Book> books = new ArrayList<>();

 @GetMapping("/welcome")
 public String welcome(){
  return "Welcome to the Online Library System";
 }

 @GetMapping("/count")
 public int count(){
  return 100;
 }

 @GetMapping("/price")
 public double price(){
  return 29.99;
 }

 @GetMapping("/books")
 public List<String> getBooks(){
  return Arrays.asList("Spring Boot Guide","Java Programming","Microservices Design");
 }

 @GetMapping("/books/{id}")
 public String bookDetails(@PathVariable int id){
  return "Showing details for book id: " + id;
 }

 @GetMapping("/search")
 public String searchBook(@RequestParam String title){
  return "Searching book with title: " + title;
 }

 @GetMapping("/author/{name}")
 public String authorName(@PathVariable String name){
  return "Books written by author: " + name;
 }

 @PostMapping("/addbook")
 public String addBook(@RequestBody Book book){
  books.add(book);
  return "Book added successfully";
 }

 @GetMapping("/viewbooks")
 public List<Book> viewBooks(){
  return books;
 }

}
