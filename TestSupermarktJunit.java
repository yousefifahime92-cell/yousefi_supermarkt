import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestSupermarktJunit 
{
    //mit parkplatz (1,20)
    //ohne parkplatz (2,100)
    @Test
    public void testMitparkplatzKlein() 
    {
        Supermarkt hofer = new Supermarkt("Hofer", 0, true);
        assertEquals(1, hofer.getkassen());
    }

    @Test
    public void testMitparkplatzGross() 
    {
        Supermarkt billa = new Supermarkt("Billa", 21, true);
        assertEquals(20, billa.getkassen());
    }

    @Test
    public void testMitparkplatzOK() 
    {
        Supermarkt spar = new Supermarkt("Spar", 15, true);
        assertEquals(15, spar.getkassen());
    }
    @Test
    public void testOhneparkplatzKlein()
    {
        Supermarkt lidl= new Supermarkt("Lidl", 1, false);
        assertEquals(2, lidl.getkassen());
    }
    @Test
    public void testOhneparkplatzGross()
    {
        Supermarkt penny= new Supermarkt("Penny", 101, false);
        assertEquals( 100, penny.getkassen());
    }
    @Test
    public void testOhneparkplatzOK()
    {
        Supermarkt bilaplus= new Supermarkt("Bilaplus", 40, false);
        assertEquals( 40, bilaplus.getkassen());
    }
}
