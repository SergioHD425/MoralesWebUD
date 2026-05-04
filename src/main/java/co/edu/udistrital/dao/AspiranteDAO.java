/*
 * Autor: Sergio David Morales
 * Proyecto: MoralesWebUD
 */
package co.edu.udistrital.dao;

import java.util.ArrayList;
import java.util.List;

import co.edu.udistrital.model.AspiranteDTO;

public class AspiranteDAO {

    public static final List<AspiranteDTO> ASPIRANTES = new ArrayList<>();

    public void guardar(AspiranteDTO aspirante) {
        ASPIRANTES.add(aspirante);
    }

    public List<AspiranteDTO> listar() {
        return ASPIRANTES;
    }
}
