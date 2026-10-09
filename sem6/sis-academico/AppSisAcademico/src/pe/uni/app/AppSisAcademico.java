package pe.uni.app;

import java.util.Scanner;
import pe.uni.controlador.ControladorMenu;
import pe.uni.dominio.Alumno;
import pe.uni.dominio.Curso;
import pe.uni.dominio.Docente;
import pe.uni.dominio.Periodo;
import pe.uni.repositorio.MatriculaRepositorio;
import pe.uni.repositorio.RepositorioEnMemoria;
import pe.uni.servicio.SistemaAcademico;
import pe.uni.vista.VistaConsola;

/**
 * Punto de entrada: arma las dependencias (inyección manual) y arranca el menú.
 */
public class AppSisAcademico {

    public static void main(String[] args) {
        SistemaAcademico sistema = new SistemaAcademico(
                new RepositorioEnMemoria<Alumno, String>(Alumno::codigo, "alumno"),
                new RepositorioEnMemoria<Docente, String>(Docente::codigo, "docente"),
                new RepositorioEnMemoria<Curso, String>(Curso::codigo, "curso"),
                new RepositorioEnMemoria<Periodo, String>(Periodo::codigo, "período"),
                new MatriculaRepositorio());

        try (Scanner entrada = new Scanner(System.in)) {
            new ControladorMenu(sistema, new VistaConsola(entrada)).iniciar();
        }
    }
}
