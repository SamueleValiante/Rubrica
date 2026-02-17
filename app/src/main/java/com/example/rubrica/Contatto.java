package com.example.rubrica;

import android.graphics.drawable.Drawable;

public class Contatto
{
    private String nome;
    private String cognome;
    private Long telefono;
    private Drawable img;

    public Contatto(String nome, String cognome, Long telefono, Drawable img)
    {
        this.nome = nome;
        this.cognome = cognome;
        this.telefono = telefono;
        this.img = img;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public Long getTelefono() {
        return telefono;
    }

    public void setTelefono(Long telefono) {
        this.telefono = telefono;
    }

    public Drawable getImg() {
        return img;
    }

    public void setImg(Drawable img) {
        this.img = img;
    }
}
