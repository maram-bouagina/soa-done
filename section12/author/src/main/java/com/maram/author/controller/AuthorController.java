package com.maram.author.controller;

import com.maram.author.config.Configuration;

import com.maram.author.dto.APIResponseDto;

import com.maram.author.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PathVariable; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController 
@RequestMapping("/api/authors") 
public class AuthorController {

    @Autowired
     AuthorService authorsService;
//
//    @Value("${build.version}")
//    private String buildVersion;
//
//    @Autowired
//    Configuration configuration;

    @GetMapping("{id}") 
    public ResponseEntity<APIResponseDto> getAuthorById(@PathVariable("id") 
    Long id ) 
    { 
        return  new ResponseEntity<APIResponseDto>(authorsService.getAuthorById(id), HttpStatus.OK); 
    }
//    @GetMapping("/version")
//    public ResponseEntity<String> version()
//    {
//        return
//                ResponseEntity.status(HttpStatus.OK).body(buildVersion);
//    }
//
//    @GetMapping("/creator")
//    public  ResponseEntity<String> retrieveAuthorInfo() {
//        return
//                ResponseEntity.status(HttpStatus.OK)
//                        .body(configuration.getName()+" "+configuration.getEmail() );
//    }
} 
