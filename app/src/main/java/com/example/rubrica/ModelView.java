package com.example.rubrica;

import androidx.lifecycle.ViewModel;

import java.util.ArrayList;

public class ModelView extends ViewModel
{
    private String name = "";
    private String cognome = "";
    private String telefono = "";
    private ArrayList<Contatto> contatti = new ArrayList<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Contatto> getContatti() {
        return contatti;
    }

    public void setContatti(ArrayList<Contatto> contatti) {
        this.contatti = contatti;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }
}
