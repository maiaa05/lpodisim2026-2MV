package it.univaq.disim.oop.univaqsound.business;

public class BusinessException extends Exception {

	public BusinessException() {
		super();
	}

	public BusinessException(String message) {
		super(message);
	}

	public BusinessException(String message, Throwable cause) {
		super(message, cause);
	}
}
