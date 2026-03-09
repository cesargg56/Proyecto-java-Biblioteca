/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.uvg.bliblioteca.api.ejb;
import com.uvg.biblioteca.api.entity.Autor;
import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author cesar
 */
    @Local
public interface BibliotecaBeanLocalB {

    List<Autor> obtenerAutores();
}

