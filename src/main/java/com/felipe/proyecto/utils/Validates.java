package com.felipe.proyecto.utils;

import com.felipe.proyecto.exceptions.InvalidProductException;

import java.io.InvalidObjectException;

public class Validates {

    public static <T extends Number> void validateNumber (T value, String message) throws InvalidProductException {
        if(value == null){
            throw new InvalidProductException(message);
        }
    }


    public static <T> void validateObject(T obj, String message) throws InvalidObjectException {
        if(obj == null){
            throw  new InvalidObjectException(message);
        }
    }


    public static void validateText (String text, String message) throws InvalidProductException {
        if(text == null || text.isEmpty()){
            throw new InvalidProductException(message);
        }
    }







}
