package com.feria.lauracalle.excepcion;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class ManejadorGlobalExcepciones {

    //registro que no existe (por ej: /resenas/9999/editar), sale una vista limpia con HTTP 404
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ModelAndView manejarNoEncontrado(RecursoNoEncontradoException ex) {
        ModelAndView mav = new ModelAndView("error/404");
        mav.setStatus(HttpStatus.NOT_FOUND);
        mav.addObject("mensaje", ex.getMessage());
        return mav;
    }

    //la bbdd rechaza la operacion por una clave foranea o por un unique
    //(por ej: borrar una caseta que todavia tiene reseñas), sale una vista limpia con HTTP 409
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ModelAndView manejarIntegridadReferencial(DataIntegrityViolationException ex) {
        ModelAndView mav = new ModelAndView("error/409");
        mav.setStatus(HttpStatus.CONFLICT);
        mav.addObject("mensaje", "No se puede borrar esta caseta porque todavía tiene reseñas. "
                + "Borra antes sus reseñas o elige una caseta vacía.");
        return mav;
    }
}
