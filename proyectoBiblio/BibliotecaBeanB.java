/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uvg.biblioteca.business.ejb.impl;

import com.uvg.biblioteca.api.entity.Autor;
import com.uvg.bliblioteca.api.ejb.BibliotecaBeanLocalB;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

/**
 *
 * @author cesar
 */
 @Stateless
public class BibliotecaBeanB implements BibliotecaBeanLocalB {

    @PersistenceContext (unitName="bibliotecaPU")
    private EntityManager em;
   
   
  @Override
   public List<Autor> obtenerAutores() {
    try {
        List<Autor> list = em.createNativeQuery("SELECT * FROM AUTOR", Autor.class).getResultList();
        return list;
    } catch (Exception ex) {
        System.out.println("Error al obtener autores: " + ex.getMessage());
        return null;
    }
}
}
    



