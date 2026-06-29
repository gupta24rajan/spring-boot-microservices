package com.lcom.user.service.execption;

public class ResourceNotFoundException extends  RuntimeException{

    // extra properties that you want to manage
    public ResourceNotFoundException(){
        super("Resource Not Found on server!!");
    }


    public ResourceNotFoundException(String Message){
        super(Message);
    }
}
