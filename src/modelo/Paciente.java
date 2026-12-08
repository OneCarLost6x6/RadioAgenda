package modelo;

import java.time.LocalDate;

public class Paciente {
    private int id;
    private String tipoIdentificacion; 
    private String numIdentificacion;
    private String nombre;
    private String apellidos;
    private String email;
    private String telefono;
    private LocalDate fechaNacimiento;
    private String seguro;
    private String observaciones;
    private boolean activo;

    // Constructor para leer desde MySQL
    public Paciente(int id, String tipoIdentificacion, String numIdentificacion, String nombre,
                    String apellidos, String email, String telefono, LocalDate fechaNacimiento,
                    String seguro, String observaciones, boolean activo) {
        this.id = id;
        this.tipoIdentificacion = tipoIdentificacion;
        this.numIdentificacion = numIdentificacion;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
        this.seguro = seguro;
        this.observaciones = observaciones;
        this.activo = activo;
    }

    // Constructor para crear uno nuevo antes de guardarlo 
    public Paciente(String tipoIdentificacion, String numIdentificacion, String nombre,
                    String apellidos, String email, String telefono, LocalDate fechaNacimiento,
                    String seguro, String observaciones) {
        this(0, tipoIdentificacion, numIdentificacion, nombre, apellidos, email, telefono,
             fechaNacimiento, seguro, observaciones, true);
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTipoIdentificacion() {
		return tipoIdentificacion;
	}

	public void setTipoIdentificacion(String tipoIdentificacion) {
		this.tipoIdentificacion = tipoIdentificacion;
	}

	public String getNumIdentificacion() {
		return numIdentificacion;
	}

	public void setNumIdentificacion(String numIdentificacion) {
		this.numIdentificacion = numIdentificacion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public String getSeguro() {
		return seguro;
	}

	public void setSeguro(String seguro) {
		this.seguro = seguro;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}
	
	public String getDocumentoFormateado() {
	    if (numIdentificacion == null || numIdentificacion.isBlank()) {
	        return "Sin documento (" + tipoIdentificacion + ")";
	    }
	    return numIdentificacion + " (" + tipoIdentificacion + ")";
	}
    
}