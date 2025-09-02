package com.metro.system.exception;


public class UserNotFoundException extends RuntimeException {
	private static final long serialVersionUID = 1L;

    public UserNotFoundException(String msg) {
        super(msg);
    }
}

//The serializable class InsufficientBalanceException does not declare a static final serialVersionUID field of type long