package com.maram.author.service;
import com.maram.author.dto.BookDTO;
import org.springframework.stereotype.Component;

@Component
public class BookFallBack implements APIClient {

    @Override
    public BookDTO getBookByTitle(String title) {
        return null;
    }
}
