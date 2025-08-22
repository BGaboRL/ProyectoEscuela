package interfaces;

import entity.Alumnos;

public interface MetodosA {
    public void guardar(Alumnos alumno);
    public void mostrar();
    public Alumnos buscar(String matricula);
    public void editar(Alumnos alumno);
    public void eliminar(String matricula);
}
