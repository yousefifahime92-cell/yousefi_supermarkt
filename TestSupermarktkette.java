
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class TestSupermarktkette
{
    //supermarkt anz
    @Test
    void testanzsupermarkt()
    {
     Supermarktkette kette = new Supermarktkette("Wien Kette");
        assertEquals("Wien Kette", kette.getName());
        assertEquals(0, kette.anzsupermarkt());

        kette.hinzufugen(new Supermarkt("Wien Spar", 5, true));
        assertEquals(1, kette.anzsupermarkt());

        kette.hinzufugen(new Supermarkt("Innsbruck Billa", 8, false));
        assertEquals(2, kette.anzsupermarkt());

        kette.hinzufugen(new Supermarkt("Linz Hofer", 4, true));
        assertEquals(3, kette.anzsupermarkt());
        
        //ein viertes Objekt hinzuzufügen
        kette.hinzufugen(new Supermarkt("Graz Penny", 45, false));
        assertEquals(3, kette.anzsupermarkt());
    }
    
    //parkplatzanz
    @Test
    void testAnzParkplatz0() {
        Supermarktkette kette = new Supermarktkette();
        kette.hinzufugen(new Supermarkt("Wien Spar", 4, false));
        kette.hinzufugen(new Supermarkt("Graz Billa", 6, false));
        kette.hinzufugen(new Supermarkt("Linz Hofer", 3, false));
        assertEquals(0, kette.anzParkplatz());
    }

    @Test
    void testAnzParkplatz1() {
        Supermarktkette kette = new Supermarktkette();
        kette.hinzufugen(new Supermarkt("Wien Spar", 4, true));
        kette.hinzufugen(new Supermarkt("Innsbruck Billa", 6, false));
        kette.hinzufugen(new Supermarkt("Linz Hofer", 3, false));
        assertEquals(1, kette.anzParkplatz());
    }

    @Test
    void testAnzParkplatz2() {
        Supermarktkette kette = new Supermarktkette();
        kette.hinzufugen(new Supermarkt("Wien Spar", 4, true));
        kette.hinzufugen(new Supermarkt("Innsbruck Billa", 6, false));
        kette.hinzufugen(new Supermarkt("Linz Hofer", 3, true));
        assertEquals(2, kette.anzParkplatz());
    }

    @Test
    void testAnzParkplatz3() {
        Supermarktkette kette = new Supermarktkette();
        kette.hinzufugen(new Supermarkt("Wien Spar", 4, true));
        kette.hinzufugen(new Supermarkt("Innsbruck Billa", 6, true));
        kette.hinzufugen(new Supermarkt("Linz Hofer", 3, true));
        assertEquals(3, kette.anzParkplatz());
    }
    //min an 1 Stelle
    @Test
    void testMinUndMaxKassenAnErstenStelle()
    {
        Supermarktkette ketteMin = new Supermarktkette();
        ketteMin.hinzufugen(new Supermarkt("Wien Spar", 3, true));
        ketteMin.hinzufugen(new Supermarkt("Innsbruck Billa", 17, false));
        ketteMin.hinzufugen(new Supermarkt("Linz Hofer", 19, true));
        assertEquals(3, ketteMin.minkassen());
        
        //max an 1 Stelle
        Supermarktkette ketteMax = new Supermarktkette();
        ketteMax.hinzufugen(new Supermarkt("Wien Spar", 20, true));
        ketteMax.hinzufugen(new Supermarkt("Innsbruck Billa", 7, true));
        ketteMax.hinzufugen(new Supermarkt("Linz Hofer", 15, true));
        assertEquals(19, ketteMax.maxkassen());
    }
    
    //2 Stelle
    @Test
    void testMinUndMaxKassenAnZweitenStelle()
    {
        Supermarktkette ketteMin = new Supermarktkette();
        ketteMin.hinzufugen(new Supermarkt("Wien Spar", 8, true));
        ketteMin.hinzufugen(new Supermarkt("Innsbruck Billa", 3, false));
        ketteMin.hinzufugen(new Supermarkt("Linz Hofer", 12, true));
        assertEquals(3, ketteMin.minkassen());

        Supermarktkette ketteMax = new Supermarktkette();
        ketteMax.hinzufugen(new Supermarkt("Wien Spar", 8, true));
        ketteMax.hinzufugen(new Supermarkt("Innsbruck Billa", 19, true));
        ketteMax.hinzufugen(new Supermarkt("Linz Hofer", 12, true));
        assertEquals(19, ketteMax.maxkassen());
    }
    
    //3 Stelle
    @Test
    void testMinUndMaxKassenAnDrittenStelle()
    {
        
        Supermarktkette ketteMin = new Supermarktkette();
        ketteMin.hinzufugen(new Supermarkt("Wien Spar", 8, true));
        ketteMin.hinzufugen(new Supermarkt("Innsbruck Billa", 3, false));
        ketteMin.hinzufugen(new Supermarkt("Linz Hofer", 1, true));
        assertEquals(3, ketteMin.minkassen());

        Supermarktkette ketteMax = new Supermarktkette();
        ketteMax.hinzufugen(new Supermarkt("Wien Spar", 8, true));
        ketteMax.hinzufugen(new Supermarkt("Innsbruck Billa", 7, true));
        ketteMax.hinzufugen(new Supermarkt("Linz Hofer", 19, true));
        assertEquals(19, ketteMax.maxkassen());

    }
}
