import java.util.Scanner;


public class KarakterskalaB {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        
        
        for (int i=1; i <= 10; i++){
        
        String melding = "Poeng for elev " + i +":";
        
        System.out.println(melding);
        int poeng = in.nextInt();
        
        String karakter;
        
        if (poeng > 100){
            System.out.println("error: For høy poengsum.");
            i = i-1;
        }
        else if (poeng < 0){
            System.out.println("error: For lav poengsum.");
            i = i-1;
        }
        else{
        poeng = poeng/10;
        
        switch(poeng){
            case 10: 
                karakter = "A"; break;
            case 9: 
                karakter = "A"; break;
            case 8: 
                karakter = "B"; break;
            case 7: 
                karakter = "C"; break;
            case 6: 
                karakter = "D"; break;
            case 5: 
                karakter = "D"; break;
            case 4: 
                karakter = "E"; break;
            default:
                karakter = "F"; break; 
        } 
        System.out.println("Karakter for elev " + i + ":" + karakter);
        
        }
        }
        
    }
}
        
        
        
          
        
        