package com.example.myapplication;

public class Usuario {
    private String Nombre;
    private String Apellido;
    private String Contrasena;
    private String Email;
    private int Telefono;

    public Usuario(String nombre, String apellido, String contrasena, String email, int telefono) {
        Nombre = nombre;
        Apellido = apellido;
        Contrasena = contrasena;
        Email = email;
        Telefono = telefono;
    }


    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String apellido) {
        Apellido = apellido;
    }

    public String getContrasena() {
        return Contrasena;
    }

    public void setContrasena(String contrasena) {
        Contrasena = contrasena;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public int getTelefono() {
        return Telefono;
    }

    public void setTelefono(int telefono) {
        Telefono = telefono;
    }
}
