
public class Supermarkt
{
  private String       name;
  private int        kassen;
  private boolean parkplatz;
  
  public Supermarkt(String newname, int newkassen, boolean newparkplatz)
  {
    setname(newname);
    setkassen(newkassen);
    setParkplatz(newparkplatz);

  }
 
  public void setname(String newName)
  {
      name=newName;
  }
  public void setkassen(int newkassen)
  {
      kassen=newkassen;
  }
  public void setParkplatz(boolean newParkplatz) {
        parkplatz = newParkplatz;
    }
  public String getname()
  {
      return name;
  }
  public int getkassen(){
      return kassen;
  }
  public boolean getparkplatz(){
      return parkplatz;
  }
  public void printkassa(){
    System.out.println( name+ " Supermarkt: "+ kassen+" Kassen" + " - " +parkplatz);
  } 
} 