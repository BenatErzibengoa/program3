package com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.domain;

public class Usuario {
    private String usuario;
    private String contrasenya;

    public Usuario(String usuario, String contrasenya) {
        this.usuario = usuario;
        this.contrasenya = contrasenya;
    }

    public String getUsuario() { return usuario; }
    public String getContrasenya() { return contrasenya; }
}
