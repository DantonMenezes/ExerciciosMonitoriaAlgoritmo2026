package refatoracaointro;
import java.util.Scanner;

public class Calculadoratemp {
    public static void main(String[] args){
        for(;;){
            Scanner teclado = new Scanner(System.in);
            char esc1 = '.';
            char esc2 = '.';
            double v1;
            double v2;
            double res = 0;
        
            System.out.println("* CONVERSOR DE TEMPERATURA *\n");
            System.out.println("Escolha a escala para ser convertida: ");
            System.out.println("f = Fahrenheit, c = Celcius, k = Kelvin");
            esc1 = teclado.next().charAt(0);
            System.out.println("Escolha a escala para converter: ");
            System.out.println("f = Fahrenheit, c = Celcius, k = Kelvin");
            esc2 = teclado.next().charAt(0);
            System.out.println("Escolha o valor da temperatura " + esc1 + "°");
            v1 = teclado.nextDouble();
            if(esc1 == esc2){
                System.out.println("escolha escalas diferentes");
            }
            if(esc1 == 'f' && esc2 == 'c'){
                res = (v1-32)*(5/9);
            }
            if(esc1 == 'f' && esc2 == 'k'){
                res = ((v1-32)*(5/9)) + 273.15;
            }
            if(esc1 == 'c' && esc2 == 'f'){
                res = (v1 * 9/5) + 32;
            }
            if(esc1 == 'c' && esc2 == 'k'){
                res = v1+ 273.15; 
            }
            if(esc1 == 'k' && esc2 == 'f'){
                res = ((v1 - 273.15) * 9/5) + 32;
            }
            if(esc1 == 'k' && esc2 == 'c'){
                res = v1 - 273.15;
            }
            if(esc1 != esc2){
                System.out.println("RESULTADO: " + res + esc2 + "°");
            }
        }
    }  
}
