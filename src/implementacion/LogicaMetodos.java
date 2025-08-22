package implementacion;

import entity.Alumnos;
import interfaces.MetodosA;

import java.util.HashMap;

public class LogicaMetodos implements MetodosA {
    private HashMap<String, Alumnos> hashMap = new HashMap<>();
    @Override
    public void guardar(Alumnos alumno) {
        hashMap.put(alumno.getMatricula(), alumno);
    }

    @Override
    public void mostrar() {
        System.out.println(hashMap);
    }

    @Override
    public Alumnos buscar(String matricula) {
        return hashMap.get(matricula);
    }

    @Override
    public void editar(Alumnos alumno) {
        hashMap.put(alumno.getMatricula(), alumno);
    }

    @Override
    public void eliminar(String matricula) {
        hashMap.remove(matricula);
    }
}
