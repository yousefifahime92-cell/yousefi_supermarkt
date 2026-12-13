import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestSupermarktJunit 
{

    @Test
    public void testKlein() 
    {
        Supermarkt hofer = new Supermarkt("Hofer", 0, true);
        assertEquals(1, hofer.getkassen());
    }

    @Test
    public void testGross() 
    {
        Supermarkt billa = new Supermarkt("Billa", 201, false);
        assertEquals(1, billa.getkassen());
    }

    @Test
    public void testOK() 
    {
        Supermarkt spar = new Supermarkt("Spar", 38, true);
        assertEquals(38, spar.getkassen());
    }
}