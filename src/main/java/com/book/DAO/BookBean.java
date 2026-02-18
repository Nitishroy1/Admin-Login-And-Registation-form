package com.book.DAO;

import java.io.Serializable;

public class BookBean implements Serializable {
	private String bookId;
	private String bookName ;
	private String bookAuthorName ;
	private String bookPrice ;
	private String bookQty;
	
	
	public String getBookId() {
		return bookId;
	}
	public void setBookId(String bookId) {
		this.bookId = bookId;
	}
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public String getBookAuthorName() {
		return bookAuthorName;
	}
	public void setBookAuthorName(String bookAuthorName) {
		this.bookAuthorName = bookAuthorName;
	}
	public String getBookPrice() {
		return bookPrice;
	}
	public void setBookPrice(String bookPrice) {
		this.bookPrice = bookPrice;
	}
	public String getBookQty() {
		return bookQty;
	}
	public void setBookQty(String bookQty) {
		this.bookQty = bookQty;
	}
	
	
	public BookBean() {
		
	}

}
