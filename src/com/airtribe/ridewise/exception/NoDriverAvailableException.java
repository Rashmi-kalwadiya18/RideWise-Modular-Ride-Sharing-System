package com.airtribe.ridewise.exception;

public class NoDriverAvailableException extends Exception{
    public NoDriverAvailableException(String s) {
        super("Driver is not available");
    }



}
