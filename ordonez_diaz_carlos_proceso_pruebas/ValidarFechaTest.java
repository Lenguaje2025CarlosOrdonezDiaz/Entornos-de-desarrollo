public class ValidarFechaTest {

    @Test
    public void testFechaCorrecta() {
        ValidarFecha vf = new ValidarFecha();
        assertEquals(true, vf.esValida(10, 2, 2024));
    }

    private void assertEquals(boolean b, boolean esValida) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'assertEquals'");
    }

    @Test
    public void testMesIncorrecto() {
        ValidarFecha vf = new ValidarFecha();
        assertEquals(false, vf.esValida(1, 13, 2024));
    }

    @Test
    public void testDiaDeMas() {
        ValidarFecha vf = new ValidarFecha();
        assertFalse(vf.esValida(31, 11, 2024));
    }

    private void assertFalse(boolean esValida) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'assertFalse'");
    }

    @Test
    public void testbisiesto() {
        ValidarFecha vf = new ValidarFecha();
        assertFalse(vf.esValida(29, 2, 2024));
    }

    @Test
    public void testNobisiesto() {
        ValidarFecha vf = new ValidarFecha();
        assertFalse(vf.esValida(29, 2, 2023));
    }

    @Test
    public void testanioFueraRango() {
        ValidarFecha vf = new ValidarFecha();
        assertEquals(false, vf.esValida(1, 1, 1940));
    }

    @Test
    public void testFechaFutura() {
        ValidarFecha vf = new ValidarFecha();
        assertEquals(false, vf.esValida(21, 4, 2026));
    }
}

// No tengo muy claro si esto está bien.