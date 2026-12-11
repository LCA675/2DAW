package com.feria.lauracalle.excepcion;


//excepcion que he creado para controlar que no se añadan casetas con la misma calle y el mismo numero
public class CasetaDuplicadaException extends RuntimeException {

    public CasetaDuplicadaException(String mensaje) {
        super(mensaje);
    }
}