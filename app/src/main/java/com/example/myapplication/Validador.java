package com.example.myapplication;
public class Validador {
    // Retorna true si ambos campos tienen texto, false si alguno está vacío
    public static boolean validarCampos(String usuario, String password) {
        if (usuario == null || password == null) return false;
        return !usuario.trim().isEmpty() && !password.trim().isEmpty();
    }
}