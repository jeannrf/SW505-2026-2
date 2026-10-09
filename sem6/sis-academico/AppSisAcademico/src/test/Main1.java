package test;

import pe.uni.dominio.Alumno;
import pe.uni.dominio.Curso;
import pe.uni.dominio.Docente;
import pe.uni.dominio.Matricula;
import pe.uni.dominio.Nota;
import pe.uni.dominio.Periodo;

/**
 * Prueba rápida del dominio sin menú.
 *
 * @author JHERENCIA
 */
public class Main1 {
    public static void main(String[] args) {
        Alumno alu1 = new Alumno("202500100", "Abel", "Abad Quispe", 15, "Ing. Sistemas");
        Docente doc1 = new Docente("1111", "Leandro", "Arias", "Matemáticas");
        Curso cur1 = new Curso("SW101", "Introduccion a la Computación", 4, true);
        Periodo per1 = new Periodo("2025-3", "Ciclo de verano 2025-3, llevados en el verano del 2026");
        Matricula mat1 = new Matricula(1, alu1, per1, cur1, doc1);
        mat1.registrarNota(new Nota(14));
        mat1.registrarNota(new Nota(17));

        System.out.println("Datos de la matricula:");
        System.out.println("Id_Matricula       : " + mat1.id());
        System.out.println("Codigo Periodo     : " + mat1.codigoPeriodo());
        System.out.println("Descripcion Periodo: " + mat1.descripcionPeriodo());
        System.out.println("Nomb y apell alumno: " + mat1.nombreAlumno());
        System.out.println("Codigo del curso   : " + mat1.codigoCurso());
        System.out.println("Codigo del docente : " + mat1.codigoDocente());
        System.out.println("Estado matricula   : " + mat1.estado().descripcion());
        System.out.println("Promedio           : " + mat1.promedio().orElse(0));
    }
}
