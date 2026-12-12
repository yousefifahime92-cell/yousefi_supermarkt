
public class Supermarkt
{
    //Eigenschaften
  private String             name;
  private int              kassen;
  private boolean       parkplatz;
  private int         mitarbeiter;
  private boolean selbstbedienung;  
  //Constructor*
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
  //Constructor 1
  public Supermarkt(String neuName ,boolean neuParkplatz,boolean neuSelbstbedienung,int neuKassen,int neuMitarbeiter)
  {
     setName(neuName);
     setParkplatz(neuParkplatz);
     setSelbstbedienung(neuSelbstbedienung);
     setKassen(neuKassen);
     setMitarbeiter(neuMitarbeiter);
  }
  public void setName(String neuName)
  {
      name=neuName;
  } 
  public void setParkplat(boolean neuParkplatz)
  {
      parkplatz=neuParkplatz;
  }
  public void setSelbstbedienung(boolean neuSelbstbedienung)
  {
      selbstbedienung=neuSelbstbedienung;
  }
  public void setKassen(int neuKassen)
  {
      kassen=neuKassen;
  }
  public void setMitarbeiter(int neuMitarbeiter)
  {
      mitarbeiter=neuMitarbeiter;
  }
  //Constructor2
  public Supermarkt(String neuName, boolean neuParkplatz, int neuKassen)
  {
      setName(neuName);
      setParkplatz(neuParkplatz);
      setSelbstbedienung(false);
      setMitarbeiter(20);
      setKassen(neuKassen);
  }
  //Constructor3
  public Supermarkt(String neuName,boolean neuParkplatz)
  {
      setName(neuName);
      setParkplatz(neuParkplatz);
      setSelbstbedienung(false);
      setKassen(1);
      setMitarbeiter(20);
  }
  //Constructor4 war gleich Constructor2
  
  
  //Constructor5 war gleich Constructor*
 
  //Constructor6
  public Supermarkt(String neuName)
  {
      setName(neuName);
      setParkplatz(false);
      setSelbstbedienung(false);
      setKassen(1);
      setMitarbeiter(20);
  }
  //Constructor7
  public Supermarkt()
  {
      setName("UNKN");
      setParkplatz(false);
      setSelbstbedienung(false);
      setKassen(1);
      setMitarbeiter(20);
  }
  
} 


  