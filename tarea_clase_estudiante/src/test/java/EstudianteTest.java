package service;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class EstudianteTest {

    private Estudiante estudiante;

    @Before
    public void before() throws Exception {
        estudiante = new Estudiante(13161, "Rudy", "Choc");
    }

    @Test
    public void testToString() {
        String esperado = "Estudiante(carnet=13161, nombre=Rudy, apellidos=Choc)";
        String obtenido = estudiante.toString();

        assertEquals(esperado, obtenido);
    }
}