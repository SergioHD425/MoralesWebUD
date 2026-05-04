/*
 * Autor: Sergio David Morales
 * Proyecto: MoralesWebUD
 */
package co.edu.udistrital.model;

import java.io.Serializable;

import jakarta.enterprise.context.Dependent;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Dependent
public class AspiranteDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "La identificación es obligatoria")
    @Pattern(regexp = "^[0-9]{6,15}$", message = "La identificación debe contener solo números")
    private String identificacion;

    @NotBlank(message = "Los nombres son obligatorios")
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    private String apellidos;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no tiene un formato válido")
    private String correo;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "^[0-9]{7,15}$", message = "El teléfono debe contener solo números")
    private String telefono;

    @NotBlank(message = "El programa académico es obligatorio")
    private String programaAcademico;

    public AspiranteDTO() {
    }

    public AspiranteDTO(String identificacion, String nombres, String apellidos, String correo, String telefono,
            String programaAcademico) {
        this.identificacion = identificacion;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.telefono = telefono;
        this.programaAcademico = programaAcademico;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getProgramaAcademico() {
        return programaAcademico;
    }

    public void setProgramaAcademico(String programaAcademico) {
        this.programaAcademico = programaAcademico;
    }
}
