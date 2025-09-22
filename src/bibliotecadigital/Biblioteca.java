/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecadigital;

/**
 *
 * @author migue
 */

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Biblioteca {
    
    private final List<Publicacion> catalogo= new ArrayList<>();
    
    public void agregar(Publicacion p){
        if(p!=null){
            catalogo.add(p);
        }
    }
    
    public void eliminar(Publicacion p){
        if(p!=null){
            catalogo.remove(p);
        }
    }
    
    public List<Publicacion> listar(){
        return new ArrayList<>(catalogo); //retorna una copia para que no se pueda acceder a la lista original 
    }
    
    public List<Publicacion> buscarPorTitulo(String q){
        String k=q==null?"":q.toLowerCase();
        List<Publicacion> r=new ArrayList<>();
        for (Publicacion p: catalogo){
            if(p.getTitulo().toLowerCase().contains(k)){
                r.add(p);
            }
        }
         
      return r;
          
        
    }
    
    public List<Publicacion> favoritos(){
        List <Publicacion> f=new ArrayList<>();
        
        for (Publicacion p: catalogo){
            if(p.isFavorito()){
                f.add(p);
            }
        }
        return f;
    }
}
