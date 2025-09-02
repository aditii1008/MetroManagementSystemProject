package com.metro.system.exception;

public class InvalidStationException extends RuntimeException {
	private static final long serialVersionUID = 1L;

    public InvalidStationException(String msg) {
        super(msg);
    }
}
