package pe.uni.vista;

import java.util.List;
import java.util.OptionalDouble;
import java.util.Scanner;
import pe.uni.dominio.Alumno;
import pe.uni.dominio.Curso;
import pe.uni.dominio.Docente;
import pe.uni.dominio.Matricula;
import pe.uni.dominio.Nota;

/**
 * Todo lo que se lee o se imprime en la terminal pasa por aquí.
 */
public class VistaConsola {

    private static final String LINEA = "-".repeat(60);

    private final Scanner entrada;

    public VistaConsola(Scanner entrada) {
        this.entrada = entrada;
    }

    // ---------- Lectura ----------

    public String leerTexto(String etiqueta) {
        System.out.print(etiqueta + ": ");
        return entrada.nextLine().trim();
    }

    public int leerEntero(String etiqueta) {
        while (true) {
            String texto = leerTexto(etiqueta);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                mostrarError("Ingrese un número entero válido");
            }
        }
    }

    public double leerDecimal(String etiqueta) {
        while (true) {
            String texto = leerTexto(etiqueta).replace(',', '.');
            try {
                return Double.parseDouble(texto);
            } catch (NumberFormatException e) {
                mostrarError("Ingrese un número válido");
            }
        }
    }

    public boolean leerSiNo(String etiqueta) {
        while (true) {
            String texto = leerTexto(etiqueta + " (s/n)").toLowerCase();
            if (texto.equals("s")) {
                return true;
            }
            if (texto.equals("n")) {
                return false;
            }
            mostrarError("Responda s o n");
        }
    }

    // ---------- Mensajes ----------

    public void mostrarTitulo(String titulo) {
        System.out.println();
        System.out.println(LINEA);
        System.out.println("  " + titulo);
        System.out.println(LINEA);
    }

    public void mostrarLinea(String texto) {
        System.out.println(texto);
    }

    public void mostrarExito(String mensaje) {
        System.out.println("[OK] " + mensaje);
    }

    public void mostrarError(String mensaje) {
        System.out.println("[ERROR] " + mensaje);
    }

    // ---------- Listados ----------

    public void mostrarAlumnos(List<Alumno> alumnos) {
        if (avisarSiVacio(alumnos, "No hay alumnos registrados")) {
            return;
        }
        System.out.printf("%-12s %-30s %-5s %s%n", "CÓDIGO", "NOMBRE", "EDAD", "CARRERA");
        for (Alumno a : alumnos) {
            System.out.printf("%-12s %-30s %-5d %s%n", a.codigo(), a.nombreCompleto(), a.edad(), a.carrera());
        }
    }

    public void mostrarDocentes(List<Docente> docentes) {
        if (avisarSiVacio(docentes, "No hay docentes registrados")) {
            return;
        }
        System.out.printf("%-10s %-30s %s%n", "CÓDIGO", "NOMBRE", "ESPECIALIDAD");
        for (Docente d : docentes) {
            System.out.printf("%-10s %-30s %s%n", d.codigo(), d.nombreCompleto(), d.especialidad());
        }
    }

    public void mostrarCursos(List<Curso> cursos) {
        if (avisarSiVacio(cursos, "No hay cursos registrados")) {
            return;
        }
        System.out.printf("%-10s %-35s %-8s %s%n", "CÓDIGO", "NOMBRE", "CRÉD.", "ESTADO");
        for (Curso c : cursos) {
            System.out.printf("%-10s %-35s %-8d %s%n",
                    c.codigo(), c.nombre(), c.creditos(), c.activo() ? "Activo" : "Inactivo");
        }
    }

    public void mostrarMatriculas(List<Matricula> matriculas) {
        if (avisarSiVacio(matriculas, "No hay matrículas para mostrar")) {
            return;
        }
        System.out.printf("%-4s %-10s %-24s %-8s %-22s %-10s %s%n",
                "ID", "PERIODO", "ALUMNO", "CURSO", "DOCENTE", "ESTADO", "PROMEDIO");
        for (Matricula m : matriculas) {
            System.out.printf("%-4d %-10s %-24s %-8s %-22s %-10s %s%n",
                    m.id(), m.codigoPeriodo(), m.nombreAlumno(), m.codigoCurso(),
                    m.nombreDocente(), m.estado().descripcion(), formatearPromedio(m.promedio()));
        }
    }

    public void mostrarDetallePromedio(Matricula matricula) {
        System.out.println("Matrícula : " + matricula.id() + " (" + matricula.estado().descripcion() + ")");
        System.out.println("Alumno    : " + matricula.codigoAlumno() + " - " + matricula.nombreAlumno());
        System.out.println("Curso     : " + matricula.codigoCurso() + " - " + matricula.nombreCurso());
        System.out.println("Periodo   : " + matricula.codigoPeriodo());
        List<Nota> notas = matricula.notas();
        if (notas.isEmpty()) {
            System.out.println("Notas     : (sin notas)");
            return;
        }
        StringBuilder detalle = new StringBuilder();
        for (Nota nota : notas) {
            detalle.append(String.format("%.2f  ", nota.calificacion()));
        }
        System.out.println("Notas     : " + detalle.toString().trim());
        double promedio = matricula.promedio().getAsDouble();
        System.out.printf("Promedio  : %.2f (%s)%n", promedio, new Nota(promedio).esAprobatoria() ? "APROBADO" : "DESAPROBADO");
    }

    private String formatearPromedio(OptionalDouble promedio) {
        return promedio.isPresent() ? String.format("%.2f", promedio.getAsDouble()) : "-";
    }

    private boolean avisarSiVacio(List<?> lista, String mensaje) {
        if (lista.isEmpty()) {
            System.out.println(mensaje);
            return true;
        }
        return false;
    }
}
