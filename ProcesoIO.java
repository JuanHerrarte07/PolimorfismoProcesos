/*
CC2008 – Programación Orientada a Objetos
Semestre II, 2025 | Ejercicio 5 – Polimorfismo – Procesos
Autor: Juan Jose Herrarte | Fecha: 2025-10-03 | Últ. edición: 2025-10-03
*/

public class ProcesoIO extends Proceso {
    public ProcesoIO(int pid, String nombre) {
        super(pid, nombre);
    }

    @Override
    public void ejecutar() {
        int waitCounter = 0;
        for (int i = 0; i < 5000; i++) {
            waitCounter += (i % 7);
        }
    }
}
