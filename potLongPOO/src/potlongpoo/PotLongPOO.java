/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package potlongpoo;
import java.math.BigInteger;
/**
 *
 * @author Bryan Zambrano
 */
public class PotLongPOO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         long potLong;
        int base=10;
        for(int exp=15;exp<=25;exp++){
            potLong=(long)Math.pow(base, exp);
            System.out.println("La potenciacion usando long de:"+base+"  ^  "+exp+"  es  "+potLong);
        }
        BigInteger potBiginteger=new BigInteger(String.valueOf(base));
        for(int exp=15;exp<=25;exp++){
            System.out.println("La potenciaciob usando Binginteger de:"+base+"  ^  "+exp+"  es  "+potBiginteger.pow(exp));
        }
    }
    
}
