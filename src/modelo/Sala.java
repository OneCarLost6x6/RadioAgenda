package modelo;

import java.time.LocalTime;

public class Sala {
    private int id;
    private String nombre;
    private String modalidad;
    private LocalTime horaApertura;
    private LocalTime horaCierre;
    private boolean activa;

    public Sala(int id, String nombre, String modalidad, LocalTime horaApertura, LocalTime horaCierre, boolean activa) {
        this.id = id;
        this.nombre = nombre;
        this.modalidad = modalidad;
        this.horaApertura = horaApertura;
        this.horaCierre = horaCierre;
        this.activa = activa;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getModalidad() {
		return modalidad;
	}

	public void setModalidad(String modalidad) {
		this.modalidad = modalidad;
	}

	public LocalTime getHoraApertura() {
		return horaApertura;
	}

	public void setHoraApertura(LocalTime horaApertura) {
		this.horaApertura = horaApertura;
	}

	public LocalTime getHoraCierre() {
		return horaCierre;
	}

	public void setHoraCierre(LocalTime horaCierre) {
		this.horaCierre = horaCierre;
	}

	public boolean isActiva() {
		return activa;
	}

	public void setActiva(boolean activa) {
		this.activa = activa;
	}

   
}