
package aharcosesavarazsloharca.teszt;

import aharcosesavarazsloharca.Karakter;
import aharcosesavarazsloharca.app;


public class teszt {
    public static void main(String[] args) {
        karakterPalyaTeszt();
        karakterHpTeszt();
        karakterHarcTeszt();
    }
    
    
    
    public static void karakterPalyaTeszt(){
        Karakter teszt=new Karakter(1,-3);
        if (teszt.getHely()==-3){
            System.out.println("a karakter ki tudmenni a pályárol");
        }
}

    private static void karakterHpTeszt() {
        Karakter teszt=new Karakter(-5,2);
        if (teszt.getHely()==-5){
            System.out.println("a karakter élete minuszba is tud menni");
        }
    }

    private static void karakterHarcTeszt() {
        Karakter harcos=new Karakter(1,2);
        Karakter varazslo=new Karakter(1,2);

        
        app.harc(harcos, varazslo);
        if (harcos.getHp()==1 && varazslo.getHp()==1){
            System.out.println("A karakterek nem sebződnek");
        }
        
    }
    
}
