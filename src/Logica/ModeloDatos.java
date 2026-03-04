package Logica;

import java.util.HashMap;
import Entidades.Estudiantes;

public class ModeloDatos {

    private HashMap<String, Estudiantes> mapaEstudiantes;

    public ModeloDatos() {
        mapaEstudiantes = new HashMap<>();
    }

    // Registrar usando nombre como clave
    public void registrar(Estudiantes est) {
        mapaEstudiantes.put(est.getNombre(), est);
    }

    public Estudiantes consultar(String nombre) {
        return mapaEstudiantes.get(nombre);
    }

    public void eliminar(String nombre) {
        mapaEstudiantes.remove(nombre);
    }

    public void actualizar(Estudiantes est) {
        mapaEstudiantes.put(est.getNombre(), est);
    }

    public String listar() {

        String texto = "LISTA ESTUDIANTES\n\n";

        for (Estudiantes e : mapaEstudiantes.values()) {

            texto += "Nombre: " + e.getNombre() + "\n";
            texto += "Materia: " + e.getMateria() + "\n";
            texto += "Promedio: " + e.getPromedio() + "\n\n";
        }

        return texto;
    }
}