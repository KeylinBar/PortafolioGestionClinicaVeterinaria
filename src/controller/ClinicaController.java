package controller;

import dao.CitaDAO;
import dao.DuenoDAO;
import dao.MascotaDAO;
import dao.TratamientoDAO;
import dao.VeterinarioDAO;

import exception.CitaNoDisponibleException;
import exception.DatosInvalidosException;

import model.Cita;
import model.ClinicaVeterinaria;
import model.Dueno;
import model.Mascota;
import model.Tratamiento;
import model.Veterinario;

import view.ClinicaView;

import java.util.List;

/**
 * Controlador principal del sistema de la clínica veterinaria.
 *
 * Coordina la interacción entre el modelo, los DAO y la vista.
 */
public class ClinicaController {

    private final ClinicaVeterinaria clinica;

    private final DuenoDAO duenoDAO;
    private final VeterinarioDAO veterinarioDAO;
    private final MascotaDAO mascotaDAO;
    private final CitaDAO citaDAO;
    private final TratamientoDAO tratamientoDAO;

    private final ClinicaView view;

    /**
     * Constructor del controlador.
     */
    public ClinicaController(ClinicaVeterinaria clinica) {

        this.clinica = clinica;

        this.duenoDAO = new DuenoDAO();
        this.veterinarioDAO = new VeterinarioDAO();
        this.mascotaDAO = new MascotaDAO();
        this.citaDAO = new CitaDAO();
        this.tratamientoDAO = new TratamientoDAO();

        this.view = new ClinicaView();
    }

    /**
     * Carga la información almacenada en MySQL
     * dentro de la clínica.
     */
    public void cargarDatos() throws Exception {

        List<Dueno> duenos = duenoDAO.listarTodos();

        for (Dueno dueno : duenos) {
            clinica.agregarDueno(dueno);
        }

        List<Veterinario> veterinarios =
                veterinarioDAO.listarTodos();

        for (Veterinario veterinario : veterinarios) {
            clinica.agregarVeterinario(veterinario);
        }

        List<Mascota> mascotas =
                mascotaDAO.listarTodos();

        for (Mascota mascota : mascotas) {
            clinica.agregarMascota(mascota);
        }

        List<Cita> citas =
                citaDAO.listarTodos();

        for (Cita cita : citas) {
            clinica.agregarCita(cita);
        }
    }

    /**
     * Obtiene los tratamientos desde MySQL.
     *
     * @return lista de tratamientos.
     */
    public List<Tratamiento> obtenerTratamientos() {
        return tratamientoDAO.listarTodos();
    }

    /**
     * Muestra toda la información mediante la vista.
     */
    public void mostrarInformacion() {

        view.mostrarClinica(clinica);

        view.mostrarVeterinarios(
                clinica.getVeterinarios()
        );

        view.mostrarMascotas(
                clinica.getMascotas()
        );

        view.mostrarCitas(
                clinica.getCitas()
        );

        view.mostrarTratamientos(
                obtenerTratamientos()
        );
    }
}
