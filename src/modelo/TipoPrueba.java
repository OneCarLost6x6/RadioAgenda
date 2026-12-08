package modelo;

public class TipoPrueba {
    private int id;
    private String nombre;
    private String modalidad;
    private int duracionMinutos;
    private String preparacion;
    private boolean activa;

    public TipoPrueba(int id, String nombre, String modalidad, int duracionMinutos, String preparacion, boolean activa) {
        this.id = id;
        this.nombre = nombre;
        this.modalidad = modalidad;
        this.duracionMinutos = duracionMinutos;
        this.preparacion = preparacion;
        this.activa = activa;
    }

    //Para cuando pueda incluir la opcion de añadir pruebas adicionales, tengo que crear un constructor acorde, como en paciente
    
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

	public int getDuracionMinutos() {
		return duracionMinutos;
	}

	public void setDuracionMinutos(int duracionMinutos) {
		this.duracionMinutos = duracionMinutos;
	}

	public String getPreparacion() {
		return preparacion;
	}

	public void setPreparacion(String preparacion) {
		this.preparacion = preparacion;
	}

	public boolean isActiva() {
		return activa;
	}

	public void setActiva(boolean activa) {
		this.activa = activa;
	}

    
}