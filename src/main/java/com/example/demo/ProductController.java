package com.example.demo;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class ProductController {
    private final ProductServices services;
    ProductController(ProductServices services){
        this.services = services;
    }

    @GetMapping ("/products/{id}")
    public ResponseEntity<String> getId(@PathVariable int id){
        String ans = services.get(id);
        if(ans == null){
            return ResponseEntity.status(404).body("Not Found");
        }else{
            return ResponseEntity.ok(ans);
        }
    }

    @PostMapping ("/products/{id}")
    public ResponseEntity<String> postId(@PathVariable int id,@RequestBody String item){
        PostResult ans = services.post(id,item);
        if(ans == PostResult.DUPLICATE){
            return ResponseEntity.status(409).body("Already Present");
        }else if(ans == PostResult.BLANK){
            return ResponseEntity.status(400).body("Blank Input");
        }else if(ans == PostResult.TOO_LONG){
            return ResponseEntity.status(400).body("Input size should be less than 50 characters");
        }else{
            return ResponseEntity.status(201).body("Added Succesfully");
        }
    }

    @DeleteMapping ("/products/{id}")
    public ResponseEntity<String> deleteId(@PathVariable int id){
        boolean ans = services.delete(id);
        if(ans){
             return ResponseEntity.ok("Deleted Succesfully");
        }else{
            return ResponseEntity.status(404).body("Not Found");
             
        }
    }

    @PutMapping ("/products/{id}")
    public ResponseEntity<String> putId(@PathVariable int id, @RequestBody String item){
        PostResult ans = services.put(id,item);
        if(ans == PostResult.UPDATED){
            return ResponseEntity.status(200).body("Item Updated Succesfully");
        }else if(ans == PostResult.BLANK){
            return ResponseEntity.status(400).body("Blank input");
        }else if(ans == PostResult.TOO_LONG){
            return ResponseEntity.status(400).body("Input size should be less than 50 characters");
        }else{
            return ResponseEntity.status(404).body("Item Not Found");
        }
    }
    
}