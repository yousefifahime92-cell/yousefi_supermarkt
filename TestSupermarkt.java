public class TestSupermarkt
{
  public void testKlein()
  {
      Supermarkt Hofer;
      Hofer=new Supermarkt("Hofer",0,true);
      System.out.println(Hofer.getkassen());
  }
  public void testGross()
  {
      Supermarkt Bila;
      Bila= new Supermarkt("Bila", 201, false);
      System.out.println(Bila.getkassen());
  }
  public void testOk()
  {
      Supermarkt Spar;
      Spar= new Supermarkt("Spar", 38, true);
      System.out.println(Spar.getkassen());
  }
}
