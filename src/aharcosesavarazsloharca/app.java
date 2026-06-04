package aharcosesavarazsloharca;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class app {

    public static Random Rnd = new Random();

    private static final String MENTES_FILE = "mentes.txt";



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        int penz = 5; 
        

        
        System.out.println("=== Harcos vs Varázsló Főmenü ===");
        System.out.println("1 - Új játék (Kezdés 5 érmével)");
        System.out.println("2 - Folytatás (Mentés betöltése)");
        System.out.print("Választásod (1-2): ");

        int jatekMod = 0;
        while (jatekMod != 1 && jatekMod != 2) {
            if (sc.hasNextInt()) {
                jatekMod = sc.nextInt();
                if (jatekMod != 1 && jatekMod != 2) {
                    System.out.print("Hibás input! 1-et vagy 2-t adj meg: ");
                }
            } else {
                System.out.print("Kérlek számot adj meg (1 vagy 2): ");
                sc.next();
            }
        }

        // betöltés

        if (jatekMod == 2) {
            penz = betoltes();
            // Ha betöltés után 0 (vagy mínusz) a pénz, adunk neki 5-öt, hogy tudjon játszani
            if (penz <= 0) {
                System.out.println("A mentésben nincs elég pénzed a játékhoz. Kezdés 5 érmével!");
                penz = 5;
            }
        } else {
            
            mentes(penz);
        }



        
        while (true) {
            if (penz <= 0) {
                System.out.println("\n\u001B[31mElfogyott a pénzed! Vége a játéknak.\u001B[0m");
                mentes(0); 
                break;
            }

            // fogadás

            System.out.println("\n=== Új Játék ===");
            System.out.println("Egyenleged: " + penz + " érme");
            System.out.println("Kérlek válaszd ki, kire fogadsz (Ára: 1 érme):");
            System.out.println("1 - Harcos");
            System.out.println("2 - Varázsló");
            System.out.println("3 - Kilépés (Mentés és kilépés)");
            System.out.print("Választásod (1-3): ");



            int tipp = 0;

            while (tipp < 1 || tipp > 3) {
                if (sc.hasNextInt()) {
                    tipp = sc.nextInt();
                    if (tipp < 1 || tipp > 3) {
                        System.out.print("Hibás input! Kérlek 1, 2 vagy 3-at adj meg: ");
                    }
                } else {
                    System.out.print("Kérlek számot adj meg (1, 2, 3): ");
                    sc.next();
                }
            }

            if (tipp == 3) {
                System.out.println("\nKiléptél a játékból. Végső egyenleged (" + penz + " érme) elmentve. Viszlát!");
                mentes(penz); // Biztonsági mentés kilépéskor
                break;
            }

            penz--;
            System.out.println("Tét levonva. Új egyenleg: " + penz + " érme. A harc elkezdődik...\n");

            Karakter harcos = new Karakter(18, 1);
            Karakter varazslo = new Karakter(10, 0);

            int kor = 1;

            while (harcos.getHp() > 0 && varazslo.getHp() > 0) {
                harc(harcos, varazslo);
                harcos.setHely(Rnd.nextInt(3));
                varazslo.setHely(Rnd.nextInt(3));
                kor++;
            }

            System.out.println("\n---- " + kor + ". kör (Harc vége) ----");
            System.out.println("Harcos: " + harcos);
            System.out.println("Varázsló: " + varazslo);

            // --- EREDMÉNY HIRDETÉS ---
            System.out.println("\n=======================");
            int nyertes = 0;

            if (harcos.getHp() <= 0 && varazslo.getHp() <= 0) {
                System.out.println("\u001B[33mMindkét karakter elesett! Döntetlen!\u001B[0m");
                nyertes = 3;
            } else if (harcos.getHp() <= 0) {
                System.out.println("\u001B[31mA harcos vesztett! A Varázsló győzött!\u001B[0m");
                nyertes = 2;
            } else {
                System.out.println("\u001B[31mA varázsló vesztett! A Harcos győzött!\u001B[0m");
                nyertes = 1;
            }

            if (tipp == nyertes) {
                penz += 2;
                System.out.println("\u001B[32mGratulálunk! Eltaláltad a nyertest! Nyertél 2 érmét!\u001B[0m");
            } else if (nyertes == 3) {
                penz += 1;
                System.out.println("A játék döntetlen lett, a tétedet visszakaptad.");
            } else {
                System.out.println("\u001B[35mSajnos nem találtad el. Elbuktad a tétet!\u001B[0m");
            }

            // Automatikus mentés 
            mentes(penz);
        }

        sc.close();
    }

  
    public static void mentes(int penz) {
        try {
            
            FileWriter myWriter = new FileWriter(MENTES_FILE);
            myWriter.write(String.valueOf(penz));
            myWriter.close();
        } catch (IOException e) {
            System.out.println("Hiba történt a fájl mentésekor: " + e.getMessage());
        }
    }

    public static int betoltes() {
        try {
            File myFile = new File(MENTES_FILE);
            

            if (myFile.exists()) {
                Scanner fileReader = new Scanner(myFile);
                if (fileReader.hasNextInt()) {
                    int beolvasottPenz = fileReader.nextInt();
                    fileReader.close();
                    System.out.println("\n\u001B[32mSikeres betöltés! Talált mentés.\u001B[0m");
                    return beolvasottPenz;
                }
                fileReader.close();
            }
        } catch (Exception e) {
            System.out.println("Hiba történt a fájl olvasásakor.");
        }
        
       
        System.out.println("\n\u001B[33mNem találtam érvényes mentést. Új játék indul 5 érmével.\u001B[0m");
        return 5;
    }

    public static void harc(Karakter harcos, Karakter varazslo) {
        if (harcos.equals(varazslo)) {
            if (Math.random() < 0.5) {
                harcos.sebzodes();
            } else {
                varazslo.sebzodes();
            }
        }
    }
}