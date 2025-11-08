package com.amir.queryorbit.controller;

import com.amir.queryorbit.fileDAO.FileDAO;
import com.amir.queryorbit.service.FileService;
import org.apache.tika.Tika;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/file")
public class FileController {

    private final FileService fileService;

    private final FileDAO fileDAO;

    @Autowired
    public FileController(FileService fileService,
                          FileDAO fileDAO){
        this.fileService = fileService;
        this.fileDAO = fileDAO;
    }

    // Handle POST request to process document
    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file) {
        try {
            Tika tika = new Tika();
            // Extract text from file
            String text = tika.parseToString(file.getInputStream());

            fileService.chunkMaker(text);
            return new ResponseEntity<>(HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Get total number of processed documents
    @GetMapping("/totalfileproccesed")
    public ResponseEntity<?> getNumOfProcessedDoc(){
        try {
            Integer numOfDocProcessed = fileDAO.getNumOfDocProcessed();
            return new ResponseEntity<>(numOfDocProcessed, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
