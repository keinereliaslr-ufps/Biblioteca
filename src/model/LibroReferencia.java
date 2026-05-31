/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author 
 */

public class LibroReferencia extends Libro {

    public LibroReferencia(String titulo, String autor,
            String issn, int anioPublicacion, String editorial) {

        super(titulo, autor, issn, anioPublicacion, editorial, 2);
    }
}