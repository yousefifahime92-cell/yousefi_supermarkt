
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
    setParkplatz(parkplatz);
    setKassen(kassen);
    
    

  }
 
  public void setname(String Name)
  {
      this.name=Name;
  }
  public void setParkplatz(boolean Parkplatz)
  {
      this.parkplatz =Parkplatz;
  }
  //mit parkplatz: kassen (1,20)
  //ohne parkplatz kassen(2,100)
  public void setKassen(int kassen)
  {
      if(parkplatz==true)
      {
       if ((kassen>=1) && (kassen<=20))
       {
           this.kassen=kassen;
       }
       else
       {if (kassen<1)
        
        {
         System.out.println("Fehler:Kassen min=1");
         this.kassen=1;
        }
        if(kassen>20)
        {
            System.out.println("Fehler:Kassen max=20");
            this.kassen=20;
            
        }
       }
      } 
      else
      {
        if((kassen>=2)&& (kassen<=100))
        {
          this.kassen=kassen;  
        }
        else
        {if (kassen<2)
         {
            System.out.println("Fehler: min kassen=2");
            this.kassen=2;
         }
        if(kassen>100)
        {
            System.out.println("Fehler: max kassen=100");
            this.kassen=100;
        }
      
        }
      }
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
      
      if (name== null || !name.contains(" "))
      {
      System.out.println("Fehler:"+name +"enthält kein Stadt und Supermarktname");
      return "Fehler: enthält kein Stadt";
      }
      
      pos1=name.indexOf(" ");
      stadt=name.substring(0, pos1);
      return stadt;
  }
  
  //Name
  public String getsupermarktname()
  {
      String supermarktname;
      int pos1;
       if (name== null || !name.contains(" "))
      {
      System.out.println("Fehler:" + name + "enthält kein Stadt und Supermarktname");
      return "Fehler: enthält kein Supermarktname";
      }
      
      pos1=name.indexOf(" ");
      supermarktname=name.substring(pos1+1);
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
    //Object Reference
  public void printsupermarkt2()
  {
    String parkplatzText = parkplatz ? "mit Parkplatz" : "ohne Parkplatz";
    System.out.println(name + " - Kassen: " + kassen + " - " + parkplatzText);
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




  