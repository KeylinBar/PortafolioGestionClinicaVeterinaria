package model;

import exception.CitaNoDisponibleException;
import exception.DatosInvalidosException;
import exception.MascotaNoEncontradaException;
import exception.VeterinarioNoEncontradoException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa la clínica veterinaria y administra
 * los dueños, mascotas, veterinarios y citas.
 *
 * La clínica mantiene una relación de agregación
 * con estas entidades.
 */
public class ClinicaVeterinaria {

    private String nombre;
    private String direccion;

    private final List<Dueno> duenos;
    private final List<Mascota> mascotas;
    private final List<Veterinario> veterinarios;
    private final List<Cita> citas;

    /**
     * Constructor de la clínica.
     */
    public ClinicaVeterinaria(String nombre, String direccion)
            throws DatosInvalidosException {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El nombre de la clínica no puede estar vacío.");
        }

        if (direccion == null || direccion.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "La dirección de la clínica no puede estar vacía.");
        }

        this.nombre = nombre;
        this.direccion = direccion;

        duenos = new ArrayList<>();
        mascotas = new ArrayList<>();
        veterinarios = new ArrayList<>();
        citas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public List<Dueno> getDuenos() {
        return Collections.unmodifiableList(duenos);
    }

    public List<Mascota> getMascotas() {
        return Collections.unmodifiableList(mascotas);
    }

    public List<Veterinario> getVeterinarios() {
        return Collections.unmodifiableList(veterinarios);
    }

    public List<Cita> getCitas() {
        return Collections.unmodifiableList(citas);
    }

    /**
     * Registra un dueño.
     */
    public void agregarDueno(Dueno dueno)
            throws DatosInvalidosException {

        if (dueno == null) {
            throw new DatosInvalidosException(
                    "No se puede registrar un dueño nulo.");
        }

        duenos.add(dueno);
    }

    /**
     * Registra una mascota.
     */
    public void agregarMascota(Mascota mascota)
            throws DatosInvalidosException {

        if (mascota == null) {
            throw new DatosInvalidosException(
                    "No se puede registrar una mascota nula.");
        }

        mascotas.add(mascota);
    }

    /**
     * Registra un veterinario.
     */
    public void agregarVeterinario(Veterinario veterinario)
            throws DatosInvalidosException {

        if (veterinario == null) {
            throw new DatosInvalidosException(
                    "No se puede registrar un veterinario nulo.");
        }

        veterinarios.add(veterinario);
    }

    /**
     * Registra una cita verificando que sus participantes
     * estén registrados en la clínica.
     */
    public void agregarCita(Cita cita)
            throws CitaNoDisponibleException {

        if (cita == null) {
            throw new CitaNoDisponibleException(
                    "No se puede registrar una cita nula.");
        }

        try {

            // Verificar que exista una mascota con el mismo ID
            buscarMascotaPorId(cita.getMascota().getId());

            // Verificar que exista un veterinario con el mismo ID
            buscarVeterinarioPorId(cita.getVeterinario().getId());

            // Si ambos existen, se registra la cita
            citas.add(cita);

        } catch (MascotaNoEncontradaException e) {

            throw new CitaNoDisponibleException(
                    "La mascota de la cita no está registrada en la clínica.");

        } catch (VeterinarioNoEncontradoException e) {

            throw new CitaNoDisponibleException(
                    "El veterinario de la cita no está registrado en la clínica.");
        }
    }

    /**
     * Busca una mascota por su ID.
     */
    public Mascota buscarMascotaPorId(int id)
            throws MascotaNoEncontradaException {

        for (Mascota mascota : mascotas) {

            if (mascota.getId() == id) {
                return mascota;
            }
        }

        throw new MascotaNoEncontradaException(
                "No se encontró una mascota con el ID: " + id);
    }

    /**
     * Busca un veterinario por su ID.
     */
    public Veterinario buscarVeterinarioPorId(int id)
            throws VeterinarioNoEncontradoException {

        for (Veterinario veterinario : veterinarios) {

            if (veterinario.getId() == id) {
                return veterinario;
            }
        }

        throw new VeterinarioNoEncontradoException(
                "No se encontró un veterinario con el ID: " + id);
    }

    public void mostrarMascotas() {

        System.out.println("===== MASCOTAS REGISTRADAS =====");

        if (mascotas.isEmpty()) {
            System.out.println("No hay mascotas registradas.");
            return;
        }

        for (Mascota mascota : mascotas) {
            System.out.println(mascota);
            System.out.println("------------------------------");
        }
    }

    public void mostrarVeterinarios() {

        System.out.println("===== VETERINARIOS =====");

        if (veterinarios.isEmpty()) {
            System.out.println("No hay veterinarios registrados.");
            return;
        }

        for (Veterinario veterinario : veterinarios) {
            System.out.println(veterinario.mostrarInformacion());
            System.out.println("------------------------------");
        }
    }

    public void mostrarCitas() {

        System.out.println("===== CITAS =====");

        if (citas.isEmpty()) {
            System.out.println("No hay citas registradas.");
            return;
        }

        for (Cita cita : citas) {
            System.out.println(cita);
            System.out.println("------------------------------");
        }
    }
}