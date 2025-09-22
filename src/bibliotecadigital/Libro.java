/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecadigital;

/**
 *
 * @author migue
 */
public class Libro extends Publicacion{

    private String isbn;
    
    public Libro(String titulo, String autor, int anio, int totalPaginas, String isbn){
        super(titulo, autor, anio, totalPaginas);
        this.isbn=isbn;
    }
    
    public String getIsbn(){return isbn;}
    public void setIsbn(String isbn){this.isbn=isbn;}
    
    @Override
    public String tipo(){return "Libro";}
    
    @Override
    public String toString(){
        return super.toString()+(isbn!=null && !isbn.isEmpty()? " ISBN: "+isbn : " ");
    }
    
    
    
}
