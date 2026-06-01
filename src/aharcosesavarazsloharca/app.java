package aharcosesavarazsloharca;

import java.util.Scanner;

public class app {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 2 karakter létrehozása
        Karakter harcos = new Karakter(18, 1);
        Karakter varazslo = new Karakter(10, 0);

        int kor = 1;

        // játék addig megy amíg mindkettő él
        while (harcos.getHp() > 0 && varazslo.getHp() > 0) {

            System.out.println("---- " + kor + ". kör ----");

            harc(harcos, varazslo);

            // állapot kiírás
            System.out.println("Harcos: " + harcos);
            System.out.println("Varázsló: " + varazslo);

            // várakozás user inputra
            System.out.println("Nyomj 1-et a következő körhöz:");

            int input = 0;
            while (input != 1) {
                input = sc.nextInt();
            }

            kor++;
        }
        if (harcos.getHp() == 0){
    System.out.println("\u001B[31mA harcos vesztett!\u001B[0m");
       } else {
    System.out.println("\u001B[31mA varázsló vesztett!\u001B[0m");
    
    }
        // vége
        System.out.println("Játék vége!");
    }

    
    
    public static void harc(Karakter harcos, Karakter varazslo) {
        // HA egy helyen vannak
        if (harcos.equals(varazslo)) {
            System.out.println("Találkoztak! Harc!");
            
            // 50% esély
            if (Math.random() < 0.5) {
                harcos.setHp(harcos.getHp() - 1);
                System.out.println("A harcos sebződött!");
            } else {
                varazslo.setHp(varazslo.getHp() - 1);
                System.out.println("A varázsló sebződött!");
            }
        }
    }
}
