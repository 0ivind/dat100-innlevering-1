

import java.util.Scanner;

public class Fakultet {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
    for (int j=1; j<=5; j++){
        System.out.print("Skriv inn et heltall større enn 0: ");
        int n = in.nextInt();
        int fakultet = 1;

        for (int i = 1; i <= n; i++) {
            fakultet *= i;
        }

        System.out.println(n + "! = " + fakultet);
    }
    }
}

