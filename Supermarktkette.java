public class Supermarktkette
{
    private String name;
    private Supermarkt supermarkt0;
    private Supermarkt supermarkt1;
    private Supermarkt supermarkt2;
    
  public Supermarktkette()
  {
      this.name="Supersupermarktkette";
      this.supermarkt0=null;
      this.supermarkt1=null;
      this.supermarkt2=null;
      
      
  }
  public Supermarktkette(String name)
  {
      this.name=name;
      this.supermarkt0=null;
      this.supermarkt1=null;
      this.supermarkt2=null;
      
  }
  public void setname()
  {
      this.name=name;
  }
  public  String getName()
  {
     return name; 
  }
  public void hinzufugen(Supermarkt neu)
  {
      if( supermarkt0==null)
      {
          supermarkt0= neu;
          
      }
      
      if (supermarkt1==null)
      {
          supermarkt1= neu;
      }
      if (supermarkt2== null)
      {
          supermarkt2=neu;
      }
      else
      {
          System.out.println("Fehler: Sie konnen kein mehr Supermarkt hinzufugen.");
      }
    }
  public void printSupermarktkette()
  {
      System.out.println(name);
      if(supermarkt0!=null)
      {
          supermarkt0.printsupermarkt();
      }
      if (supermarkt1!=null)
      {
          supermarkt1.printsupermarkt();
      }
      if (supermarkt2 !=null)
      {
          supermarkt2.printsupermarkt();
      }   
  }
  public int anzsupermarkt()
  {
      int anz=0;
      if (supermarkt0!=null)
      {
          anz++;
      }
      if (supermarkt1 !=null)
      {
          anz++;
      }
      if (supermarkt2 !=null)
      {
          anz++;
      }
      return anz;
  }
  
  public  int anzParkplatz()
  {
      int anz=0;
      if ((supermarkt0 !=null) && (supermarkt0.getparkplatz()==true))
      {
        anz++;  
      }
      if ((supermarkt1 !=null) && (supermarkt1.getparkplatz()==true))
      {
          anz++;
      }
      if ((supermarkt2 !=null) && (supermarkt2.getparkplatz()==true))
      {
          anz++;
      }
      return anz;
  }
    public int minkassen()
    {
        int minkassen=999999;
        if ( supermarkt0.getkassen()<minkassen)
        {
            minkassen=supermarkt0.getkassen();
            
        }
        if (supermarkt1.getkassen()< minkassen)
         {
             minkassen=supermarkt1.getkassen();
         }
        if (supermarkt2.getkassen()< minkassen)
        {
            minkassen=supermarkt2.getkassen();
        }
        return minkassen;
    }
    public int maxkassen()
    {
        int maxkassen=-9999;
        if (supermarkt0.getkassen()> maxkassen)
        {
            maxkassen=supermarkt0.getkassen();
        }
        if (supermarkt1.getkassen()> maxkassen)
        {
            maxkassen=supermarkt1.getkassen();
        }
        if (supermarkt2.getkassen()>maxkassen)
        {
            maxkassen=supermarkt2.getkassen();
        }
        return maxkassen;
    
    }
    
    public int maxkassenOhneparkplatz()
    {
        int maxkassenOhneparkplatz=-9999;
        
        if ((supermarkt0.getparkplatz())==false)
        {
           if (supermarkt0.getkassen()> maxkassenOhneparkplatz)
           {
               maxkassenOhneparkplatz= supermarkt0.getkassen();
           }
           if (supermarkt1.getkassen()> maxkassenOhneparkplatz)
           {
               maxkassenOhneparkplatz=supermarkt1.getkassen();
           }
           if (supermarkt2.getkassen()> maxkassenOhneparkplatz)
           {
               maxkassenOhneparkplatz= supermarkt2.getkassen();
           }
        }
        return maxkassenOhneparkplatz;
    }
    
    
  
  
}