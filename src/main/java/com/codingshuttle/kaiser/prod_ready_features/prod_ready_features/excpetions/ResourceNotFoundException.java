package com.codingshuttle.kaiser.prod_ready_features.prod_ready_features.excpetions;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message){
        super(message);
    }
}
