/*
 * Autor: Sergio David Morales
 * Proyecto: MoralesWebUD
 */
package co.edu.udistrital.dao;

import java.util.ArrayList;
import java.util.List;

import co.edu.udistrital.model.ProgramaDTO;

public class ProgramaDAO {

    public static final List<ProgramaDTO> PROGRAMAS = new ArrayList<>();

    static {
        PROGRAMAS.add(new ProgramaDTO(1, "Ingeniería de Sistemas"));
        PROGRAMAS.add(new ProgramaDTO(2, "Ingeniería Industrial"));
        PROGRAMAS.add(new ProgramaDTO(3, "Matemática"));
        PROGRAMAS.add(new ProgramaDTO(4, "Administración de empresas"));
        PROGRAMAS.add(new ProgramaDTO(5, "Derecho"));
        PROGRAMAS.add(new ProgramaDTO(6, "Ingeniería Temática"));
    }

    public List<ProgramaDTO> listar() {
        return PROGRAMAS;
    }
}