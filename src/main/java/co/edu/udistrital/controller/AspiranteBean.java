/*
 * Autor: Sergio David Morales
 * Proyecto: MoralesWebUD
 */
package co.edu.udistrital.controller;

import java.io.Serializable;

import co.edu.udistrital.dao.AspiranteDAO;
import co.edu.udistrital.dao.ProgramaDAO;
import co.edu.udistrital.model.AspiranteDTO;
import co.edu.udistrital.model.ProgramaDTO;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.List;

@Named
@SessionScoped
public class AspiranteBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private AspiranteDTO dto;

    private AspiranteDAO aspiranteDAO = new AspiranteDAO();
    private ProgramaDAO programaDAO = new ProgramaDAO();

    public AspiranteDTO getDto() {
        return dto;
    }

    public void setDto(AspiranteDTO dto) {
        this.dto = dto;
    }

    public List<ProgramaDTO> getProgramas() {
        return programaDAO.listar();
    }

    public String registrarAspirante() {
        aspiranteDAO.guardar(dto);

        // limpiar formulario
        dto = new AspiranteDTO();

        return "admin.xhtml?faces-redirect=true";
    }
}
