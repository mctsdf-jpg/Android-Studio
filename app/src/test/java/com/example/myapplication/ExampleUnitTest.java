package com.example.myapplication;

import org.junit.Test;
import static org.junit.Assert.*;

public class ExampleUnitTest {

    @Test
    public void camposVacios_DevuelveFalse() {
        boolean resultado = Validador.validarCampos("", "");
        assertFalse(resultado); // Esperamos que sea falso porque están vacíos
    }

    @Test
    public void camposCorrectos_DevuelveTrue() {
        boolean resultado = Validador.validarCampos("admin", "1234");
        assertTrue(resultado); // Esperamos que sea verdadero porque sí hay datos
    }
}