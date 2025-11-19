/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_tp6_biblioteca;

/**
 *
 * @author emili
 */
public class Libro {

    private final String isbn;
    private final String titulo;
    private final int anio;
    private final Autor autor;

    public Libro(String isbn, String titulo, int anio, Autor autor) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.anio = anio;
        this.autor = autor;
    }

    // getters y setters
    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public int getAnio() { return anio; }
    public Autor getAutor() { return autor; }

    public void mostrarInfo() {
        System.out.println("ISBN: " + isbn + " | Título: " + titulo + 
                           " | Año: " + anio + " | Autor: " + autor.getNombre());
    }
}

