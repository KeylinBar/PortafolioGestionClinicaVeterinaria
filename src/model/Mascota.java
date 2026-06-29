/**
 * representa a la mascota registrada en la lcinica
 */
package model;
public class Mascota {

    private int id;
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    //la mascota tiene dueño
    private Dueno dueno;
    //el historial medico que pertenece a la mascota
    private HistorialMedico historialMedico;

    /**
     * constructor de la clase
     * @param nombre Nombre de la mascota.
     * @param especie Especie (Perro, Gato, etc.).
     * @param raza Raza de la mascota.
     * @param edad Edad en años.
     * @param dueno Dueño de la mascota.
     */

    public Mascota(int id, String nombre, String especie, String raza, int edad, Dueno dueno) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.dueno = dueno;
        //cada mascota crea automaticamente el historial medico
        this.historialMedico = new HistorialMedico();
    }

    /**
     * getters
     */

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaza() {
        return raza;
    }

    public int getEdad() {
        return edad;
    }

    public Dueno getDueno() {
        return dueno;
    }

    public HistorialMedico getHistorialMedico() {
        return historialMedico;
    }

    /**
     * setters
     */

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public void setDueno(Dueno dueno) {
        this.dueno = dueno;
    }

    public void setHistorialMedico(HistorialMedico historialMedico) {
        this.historialMedico = historialMedico;
    }

    /**
     * devuelve la informacion de la mascota
     * @return Informacion de la mascota
     */

    @Override
    public String toString() {

        return "Mascota" +
                "\nID: " + id +
                "\nNombre: " + nombre +
                "\nEspecie: " + especie +
                "\nRaza: " + raza +
                "\nEdad: " + edad +
                "\nDueño: " + dueno.getNombre();
    }
}
