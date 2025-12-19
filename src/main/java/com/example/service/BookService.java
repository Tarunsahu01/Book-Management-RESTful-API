package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dao.BookRepository;
import com.example.entity.Book;

@Service
public class BookService {

	@Autowired
	private BookRepository bookRepository;

	public List<Book> getAllBooks() {
		List<Book> all = (List<Book>) bookRepository.findAll();
		return all;
	}

	public Book getBook(int id) {
		Book book = null;
		try {
			book = this.bookRepository.findById(id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return book;
	}

	public Book addBook(Book book) {
		Book b = this.bookRepository.save(book);
		return b;
	}

	public void deleteBook(int id) {
		this.bookRepository.deleteById(id);
	}

	public void updateBook(Book book, int id) {
		book.setId(id);
		this.bookRepository.save(book);
	}
}
