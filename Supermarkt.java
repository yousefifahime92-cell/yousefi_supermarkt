
public class Supermarkt
{
    //Eigenschaften
  private String             name;
  private int              kassen;
  private boolean       parkplatz;
  private int         mitarbeiter;
  private boolean selbstbedienung;  
  //Constructor*
  public Supermarkt(String name, int kassen, boolean parkplatz)
  {
    setname(name);
    setkassen(kassen);
    setParkplatz(parkplatz);
    

  }
 
  public void setname(String Name)
  {
      this.name=Name;
  }
  public void setkassen(int kassen)
  {
      this.kassen=kassen;
  }
  public void setParkplatz(boolean Parkplatz)
  {
      this.parkplatz =Parkplatz;
  }
  public String getname()
  {
      return name;
  }
  public int getkassen()
  {
      return kassen;
  }
  public boolean getparkplatz()
  {
      return parkplatz;
  }
  
  //Ort
  public String getStadt()
  {
      String stadt;
      int pos1;
      pos1=name.indexOf(" ");
      stadt=name.substring(0, pos1);
      return stadt;  
  }
  
  //Name
  public String getsupermarktname()
  {
      String supermarktname;
      int pos1;
      pos1=name.indexOf(" ");
      supermarktname=name.substring(pos1);
      return supermarktname;
      
  }
  
  public void printkassa()
  
  {
    if (parkplatz == true)
    {
         
          System.out.println( name+ " Supermarkt: "+ kassen+" Kassen" + " - " +" mit parkplatz");
    }
    else
    { 
          System.out.println( name+ " Supermarkt: "+ kassen+" Kassen" + " - " +" ohne parkplatz");
    }
  } 
    
      
  //Constructor 1
  public Supermarkt(String Name ,boolean Parkplatz,boolean Selbstbedienung,int Kassen,int Mitarbeiter)
  {
     setName(Name);
     setParkplatz(Parkplatz);
     setSelbstbedienung(Selbstbedienung);
     setKassen(Kassen);
     setMitarbeiter(Mitarbeiter);
  }
  public void setName(String Name)
  {
      this.name=Name;
  } 
  public void setParkplat(boolean Parkplatz)
  {
      this.parkplatz=Parkplatz;
  }
  public void setSelbstbedienung(boolean Selbstbedienung)
  {
      this.selbstbedienung=Selbstbedienung;
  }
  public void setKassen(int Kassen)
  {
      this.kassen=Kassen;
  }
  public void setMitarbeiter(int Mitarbeiter)
  {
      this.mitarbeiter=Mitarbeiter;
  }
  public void printsupermarkt()
  {
      System.out.println( name+ " Supermarkt: "+ "selbstbedienung:"+selbstbedienung + " - " + kassen+" Kassen" + " - " + "parkplatz:"+parkplatz+ " - " +mitarbeiter+ " mitarbeiter");
  
  }
  //Constructor3
  public Supermarkt(String Name,boolean Parkplatz)
  {
      setName(Name);
      setParkplatz(Parkplatz);
      setSelbstbedienung(false);
      setKassen(1);
      setMitarbeiter(20);
  }
  //Constructor4 war gleich Constructor2
  
  
  //Constructor5 war gleich Constructor*
 
  //Constructor6
  public Supermarkt(String Name)
  {
      setName(Name);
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


  