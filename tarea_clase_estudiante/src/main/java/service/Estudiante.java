package service;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class Estudiante {
    private int carnet;

    private String nombre;

    private String apellidos;

    public Estudiante(int carnet, String nombre, String apellidos) {
        setCarnet(carnet);
        setNombre(nombre);
        setApellidos(apellidos);
    }

    public Estudiante() {
        this(13161, "Rudy", "Choc");
    }
}
