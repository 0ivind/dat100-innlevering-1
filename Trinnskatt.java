import java.util.Scanner;


public class Trinnskatt {
    public static void main(String args[]) {
       Scanner in = new Scanner(System.in);
       
       String melding = "inntekt:";
       
       double skatt = 0;
       double rest = 0;
    
    
       
       System.out.println(melding);
       double inn = in.nextInt();
       
       
       
       
       if (inn > 1410750){
            
                 rest = inn - 1410850;
                 inn = 1410750;
                 skatt = rest*0.177;
                 rest = 0;
                 
             }
        if (inn > 942400){
                rest = inn - 942400;
                inn = 942400;
                skatt = (rest*0.167)+skatt;
                rest = 0;
        }
        if (inn > 697150){
                rest = inn - 697150;
                inn = 697150;
                skatt = (rest*0.137)+skatt;
                rest = 0;
        }
        if (inn > 306050){
                rest = inn - 306050;
                inn = 306050;
                skatt = (rest*0.04)+skatt;
                rest = 0;
        }
        if (inn > 217400){
                rest = inn - 217400;
                inn = 217400;
                skatt = (rest*0.017)+skatt;
                rest = 0;
        }
        
        double skattRounded = Math.round(skatt*100.00)/100.00;
        
        
        
      
     
       
       System.out.println("skatt: " + skattRounded + " kr");
    }
}
