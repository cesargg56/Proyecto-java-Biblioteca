/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.entity.Autor;
import com.uvg.bliblioteca.api.ejb.BibliotecaBeanLocalB;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author cesar
 */

@Named("BuzonMB")
@ViewScoped
public class BuzonMB implements Serializable{
    
     @EJB 
   private BibliotecaBeanLocalB BibliotecaBeanB;
   
           private List<Autor> listaAutores;

   public void loadData(){
        listarAutores();  
   }

   
   public void listarAutores() {
        setListaAutores(BibliotecaBeanB.obtenerAutores());
          
    }
   

    /**
     * @return the listaAutores
     */
    public List<Autor> getListaAutores() {
        return listaAutores;
    }

    /**
     * @param listaAutores the listaAutores to set
     */
    public void setListaAutores(List<Autor> listaAutores) {
        this.listaAutores = listaAutores;
    }

}
    
    

