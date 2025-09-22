/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecadigital;

/**
 *
 * @author migue
 */
public class Comic extends Publicacion{
    
    private String ilustrador;
    
    public Comic(String titulo, String autor, int anio, int totalPaginas, String ilustrador){
        super(titulo, autor, anio, totalPaginas);
        this.ilustrador=ilustrador;
    }
    
    public String getIlustrador(){return ilustrador;}
    public void setIlustrador(String ilustrador){this.ilustrador=ilustrador;}
    
    @Override
    public String tipo(){
        return "Comic";
    }
    
    @Override
    public String toString(){
        return super.toString()+(ilustrador !=null && !ilustrador.isEmpty()? " Ilustrador "+ilustrador: " ");
    }
}
