/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_tp6_biblioteca;

import java.util.ArrayList;

public class Biblioteca {

    private final String nombre;
    private final ArrayList<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();  // Inicializar lista
    }

  
    // Agregar libro
    public void agregarLibro(String isbn, String titulo, int anio, Autor autor) {
        libros.add(new Libro(isbn, titulo, anio, autor));
    }

    // Listar libros
    public void listarLibros() {
        System.out.println("\n LISTA DE LIBROS: ");
        for (Libro libro : libros) {
            libro.mostrarInfo();
        }
    }

    // Buscar por ISBN
    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }

    // Filtrar por año
    public void filtrarLibrosPorAnio(int anio) {
        System.out.println("\n LIBROS DEL AÑO " + anio + ": ");
        for (Libro libro : libros) {
            if (libro.getAnio() == anio) {
                libro.mostrarInfo();
            }
        }
    }

    // Cantidad total de libros
    public int obtenerCantidadLibros() {
        return libros.size();
    }

    // Mostrar autores disponibles
    public void mostrarAutoresDisponibles() {
        System.out.println("\n AUTORES DISPONIBLES: ");
        for (Libro libro : libros) {
            System.out.println(libro.getAutor().getNombre());
        }
    }

    // Eliminar libro por ISBN
    public void eliminarLibro(String isbn) {
        libros.removeIf(libro -> libro.getIsbn().equals(isbn));
    }

}
