package com.example.demo;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;


@Service
public class ProductServices {
    private static final int MAX_NAME_LENGTH = 50;
    private final Map<Integer, String> products = new HashMap<>();
    {
        products.put(1, "Tea");
        products.put(2, "Coffee");
        products.put(3, "Milk");
    }

    public String get(int id) {
        if (products.containsKey(id)) {
            return products.get(id);
        } else {
            return null;
        }
    }

    public PostResult post(int id, String item) {
        
        if(item.isBlank()){
            return PostResult.BLANK;
        }
        if(item.length() >MAX_NAME_LENGTH){
            return PostResult.TOO_LONG;
        }

        if (products.containsKey(id)) {
            return PostResult.DUPLICATE;
        }else {
            products.put(id, item);
            return PostResult.ADDED;
        }
    }

    public boolean delete(int id){
        if(products.containsKey(id)){
            products.remove(id);
            return true;
        }else{
            return false;
        }
    }

    public PostResult put(int id, String item){
        if(item.length()>MAX_NAME_LENGTH){
            return PostResult.TOO_LONG;
        }else if(item.isBlank()){
            return PostResult.BLANK;
        }else if(products.containsKey(id)){
            products.put(id,item);
            return PostResult.UPDATED;
        }else{
            return PostResult.NOT_FOUND;
        }
    }
}
