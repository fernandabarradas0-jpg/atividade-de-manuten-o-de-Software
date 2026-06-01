import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ControleAcademicoServiceTest {

    @Test
    public void testCalcularMediaComum() {
        ControleAcademicoService service = new ControleAcademicoService();
        double resultado = service.calcularMedia(7.0, 9.0);
        assertEquals(8.0, resultado, 0.001);
    }

    @Test
    public void testCalcularMediaNotasIguais() {
        ControleAcademicoService service = new ControleAcademicoService();
        double resultado = service.calcularMedia(6.0, 6.0);
        assertEquals(6.0, resultado, 0.001);
    }

    @Test
    public void testCalcularMediaComNotaZero() {
        ControleAcademicoService service = new ControleAcademicoService();
        double resultado = service.calcularMedia(0.0, 10.0);
        assertEquals(5.0, resultado, 0.001);
    }

    @Test
    public void testCalcularMediaNotasDecimais() {
        ControleAcademicoService service = new ControleAcademicoService();
        double resultado = service.calcularMedia(5.5, 7.5);
        assertEquals(6.5, resultado, 0.001);
    }
}