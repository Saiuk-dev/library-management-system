package com.library.exception;
public class BookNotAvailableException extends RuntimeException {
    public BookNotAvailableException() {
        super("No copies available for this book");
    }
}