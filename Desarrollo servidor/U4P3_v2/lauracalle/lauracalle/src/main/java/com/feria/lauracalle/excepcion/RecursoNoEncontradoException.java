package com.feria.lauracalle.excepcion;


//excepcion que salta cuando se pide por id un registro que no existe
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}