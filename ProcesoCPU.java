/*
CC2008 – Programación Orientada a Objetos
Semestre II, 2025 | Ejercicio 5 – Polimorfismo – Procesos
Autor: Juan Jose Herrarte | Fecha: 2025-10-03 | Últ. edición: 2025-10-03
*/

public class ProcesoCPU extends Proceso {
    public ProcesoCPU(int pid, String nombre) {
        super(pid, nombre);
    }

    @Override
    public void ejecutar() {
        long acc = 0;
        for (int i = 0; i < 10000; i++) {
            acc += i * 3L;
        }
    }
}
