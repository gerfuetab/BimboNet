package com.bimbonet.audicionBimboNet.exception;

public class NegocioException extends RuntimeException  {

	private static final long serialVersionUID = 6729920105060891855L;

	public NegocioException(String mensaje) {
        super(mensaje);
    }
}
