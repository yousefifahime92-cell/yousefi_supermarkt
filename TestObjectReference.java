public class TestObjectReference
{
    public void testen()
    {
        Supermarkt a, b, c, d, e;

        d = new Supermarkt("Markt am Platz", 4, false);
        a = new Supermarkt("Citymarkt", 6, false);
        b = d;
        b.setKassen(5);
        c = new Supermarkt("Frischemarkt", 10, true);
        e = a;

        d = c;
        d.setKassen(12);
        a.setParkplatz(true);
        e.setName("Nordmarkt");

        c = b;
        c.setName("Donau-Markt");
        c.setParkplatz(true);
        b = new Supermarkt("Nahmarkt", 2, false);
        b.setKassen(3);

        a = d;
        a.setName("Westmarkt");
        e.setKassen(7);
        d.setParkplatz(false);

        c = e;
        c.setKassen(8);
        e = new Supermarkt("Markt am Park", 14, true);
        e.setName("Suedmarkt");

        
        a.printsupermarkt2();
        
        b.printsupermarkt2();
       
        c.printsupermarkt2();
        
        d.printsupermarkt2();
       
        e.printsupermarkt2();
    }
}