package com.metro.system.exception;




public class StationAlreadyExistsException extends RuntimeException {
	private static final long serialVersionUID = 1L;

    public StationAlreadyExistsException(String msg) {
        super(msg);
    }
}

