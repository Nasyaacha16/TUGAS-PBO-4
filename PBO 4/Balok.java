public class Balok {
    
    private double p;
    private double l;
    private double t;
         
    protected Balok(double p, double l, double t){
        this.p=p;
        this.l=l;
        this.t=t;
    }
    
    protected String getDetails(){
        return "Panjang: " + p +
                "\nLebar: " + l +
                "\nTinggi: " + t;
    }
    
    public double volume(){
    return p*l*t;
    }
    
    public double luas(){
    return 2*(p*l + p*t + l*t);
    }
}

