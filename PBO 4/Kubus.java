public class Kubus extends Balok{
    private double s;
    
    public Kubus (double s){
    super (s,s,s);
    this.s=s;
    }
    
    public double getS(){
        return s;
    }
    
    public String getDetails(){
        return "Sisi : "+ getS();
    }
   
    public double volume(){
    return s*s*s;
    }
  
    public double luas(){
    return 6*s*s;
    }
}
