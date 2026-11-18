package refatoracaointro;
import java.util.Scanner;

public class Calculadoratemp {
    public static void main(String[] args){
        for(;;){
            Scanner teclado = new Scanner(System.in);
            char escala1 = '.';
            char escala2 = '.';
            double valor1;
            double resultado = 0;
        
            System.out.println("* CONVERSOR DE TEMPERATURA *\n");
            System.out.println("Escolha a escala para ser convertida: ");
            System.out.println("f = Fahrenheit, c = Celcius, k = Kelvin");
        
            escala1 = teclado.next().charAt(0);
            
            System.out.println("Escolha a escala para converter: ");
            System.out.println("f = Fahrenheit, c = Celcius, k = Kelvin");

            escala2 = teclado.next().charAt(0);

            System.out.println("Escolha o valor da temperatura " + escala1 + "°");
            valor1 = teclado.nextDouble();

            if(escala1 == escala2){
                System.out.println("escolha escalas diferentes");
            }

            if(escala1 == 'f' && escala2 == 'c'){
                resultado = (valor1-32)*(5/9);
            }
            if(escala1 == 'f' && escala2 == 'k'){
                resultado = ((valor1-32)*(5/9)) + 273.15;
            }
            if(escala1 == 'c' && escala2 == 'f'){
                resultado = (valor1 * 9/5) + 32;
            }
            if(escala1 == 'c' && escala2 == 'k'){
                resultado = valor1+ 273.15; 
            }
            if(escala1 == 'k' && escala2 == 'f'){
                resultado = ((valor1 - 273.15) * 9/5) + 32;
            }
            if(escala1 == 'k' && escala2 == 'c'){
                resultado = valor1 - 273.15;
            }

            if(escala1 != escala2){
                System.out.println("RESULTADO: " + resultado + escala2 + "°");
            }
        }
    }  
}
