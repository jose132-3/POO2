
package test;

import controlador.controladorcontenido;
import modelo.contenidoaudiovisual;
import modelo.pelicula;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class pruebacontenido {

    private controladorcontenido c;

    @BeforeEach
    public void setup() {
        c = new controladorcontenido();
    }

    @Test
    public void verificaragregado() {
        c.agregarpelicula("batman", 2008, "nolan");

        assertEquals(1, c.getlista().size(), "deberia haber una pelicula en la lista");

        contenidoaudiovisual item = c.getlista().get(0);
        assertTrue(item instanceof pelicula, "el elemento debe ser una instancia de pelicula");

        pelicula p = (pelicula) item;
        assertEquals("batman", p.gettitulo(), "el titulo debe ser batman");
    }
}
