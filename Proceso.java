/*
CC2008 – Programación Orientada a Objetos
Semestre II, 2025 | Ejercicio 5 – Polimorfismo – Procesos
Autor: Juan Jose Herrarte | Fecha: 2025-10-03 | Últ. edición: 2025-10-03
*/

public abstract class Proceso {
    private final int pid;
    private final String nombre;

    public Proceso(int pid, String nombre) {
        this.pid = pid;
        this.nombre = nombre;
    }

    public abstract void ejecutar();

    public int getPid() { return pid; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return "PID=" + pid + ", nombre=" + nombre + ", tipo=" + getClass().getSimpleName();
    }
}
