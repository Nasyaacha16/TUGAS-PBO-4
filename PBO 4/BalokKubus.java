public class BalokKubus {
    public static void main(String[]args){
        Balok bl = new Balok (2,5,8);
        Kubus kb = new Kubus (4);
        
        System.out.println("=====BALOK===== \n" +bl.getDetails());
        System.out.println("Volume : " + bl.volume());
        System.out.println("Luas : " + bl.luas());
        System.out.println("\t");
        
        System.out.println("=====KUBUS===== \n" +kb.getDetails());
        System.out.println("Volume : " + kb.volume());
        System.out.println("Luas : " + kb.luas());
    }
}
