/*
 * Autor: Sergio David Morales
 * Proyecto: MoralesWebUD
 */
package co.edu.udistrital.controller;

import java.io.Serializable;
import java.util.List;

import co.edu.udistrital.dao.AspiranteDAO;
import co.edu.udistrital.model.AspiranteDTO;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named
@RequestScoped
public class AdminBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private AspiranteDAO aspiranteDAO = new AspiranteDAO();

    public List<AspiranteDTO> getAspirantes() {
        return aspiranteDAO.listar();
    }
}