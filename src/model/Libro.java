/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author 
 */


public abstract class Libro {

    protected String titulo;
    protected String autor;
    protected String issn;
    protected int anioPublicacion;
    protected String editorial;
    protected int copias;

    public Libro(String titulo, String autor, String issn,
            int anioPublicacion, String editorial, int copias) {

        this.titulo = titulo;
        this.autor = autor;
        this.issn = issn;
        this.anioPublicacion = anioPublicacion;
        this.editorial = editorial;
        this.copias = copias;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIssn() {
        return issn;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public String getEditorial() {
        return editorial;
    }

    public int getCopias() {
        return copias;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setIssn(String issn) {
        this.issn = issn;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public void setCopias(int copias) {
        this.copias = copias;
    }
    
    
    
}