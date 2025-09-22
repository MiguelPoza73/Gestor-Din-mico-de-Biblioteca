/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecadigital;

/**
 *
 * @author migue
 */
public class Revista extends Publicacion{
    
    private int numero;
    
    
    public Revista(String titulo, String autor, int anio, int totalPaginas,int numero){
        super(titulo, autor, anio, totalPaginas);
        this.numero=numero;
    }
    
    public int getNumero(){return numero;}
    public void setNumero(int numero){this.numero=numero;}
    
    @Override
    public String tipo(){return "Revista";}
    
    @Override
    public String toString(){
        return super.toString()+ " Numero: "+numero;
    }
            
    
}
