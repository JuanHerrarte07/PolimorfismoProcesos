/*
CC2008 – Programación Orientada a Objetos
Semestre II, 2025 | Ejercicio 5 – Polimorfismo – Procesos
Autor: Juan Jose Herrarte | Fecha: 2025-10-03 | Últ. edición: 2025-10-03
*/

import java.util.ArrayList;
import java.util.List;

public class Planificador {
    private final List<Proceso> procesos;

    public Planificador() {
        this.procesos = new ArrayList<>();
    }

    public void agregarProceso(Proceso p) {
        if (p != null) {
            procesos.add(p);
        }
    }

    public void ejecutarProcesos() {
        for (Proceso p : procesos) {
            p.ejecutar();
        }
    }

    public List<Proceso> getProcesos() {
        return new ArrayList<>(procesos);
    }
}
