import java.util.Scanner;

public class CalculadoraCientifica {

    public static void main(String[] args){
        Scanner sc = new 

        Scanner(System.in);
        int opcion;
        double num1,num2,rseultado {
            System.out.println(" ===CALCULADORA CIENTIFICA===")
            System.out.println("1 suma");
            System.out.println("2 resta");
            System.out.println("3 multiplicacion");
            System.out.println("4 divicion");
            System.out.println("5 potencia");
            System.out.println("6 raiz");
            System.out.println("7 seno");
            System.out.println("8 coseno");
            System.out.println("9 tangente");
            System.out.println("10 area de un triangulo");
            System.out.println("11 area de un circulo");
            System.out.println("0 salir");
            System.out.println("elija una opcion");
            opcion = sc.next();


            switch(opcion ){

                case 1: 
                System.out.print("ingrese el primer numero");
                num1 = sc.nexDouble();
                System.out.print("ingrese el segundo nuemro");
                num2 = sc.nexDouble();
                resultado = num1 + num2;

                System.out.println("este es el resultado de la suma: "+ resultado);
                break;



                case 2: 
                System.out.print("ingrese el primer numero");
                num1 = sc.nexDouble();
                System.out.print("ingrese el segundo nuemro");
                num2 = sc.nexDouble();
                resultado = num1 - num2;

                System.out.println("este es el resultado de la resta: "+ resultado);
                break;


                case 3: 
                System.out.print("ingrese el primer numero");
                num1 = sc.nexDouble();
                System.out.print("ingrese el segundo nuemro");
                num2 = sc.nexDouble();
                resultado = num1 * num2;

                System.out.println("este es el resultado de la multiplicacion: "+ resultado);
                break;



                case 4: 
                System.out.print("ingrese el primer numero");
                num1 = sc.nexDouble();
                System.out.print("ingrese el segundo nuemro");
                num2 = sc.nexDouble();
                resultado = num1 / num2;

                System.out.println("este es el resultado de la division: "+ resultado);
                break;




                case 5:
                    System.out.print("ingrese base: ");
                    num1.sc.nextDouble();
                    System.out.print("ingrese exponente: ");
                    num2.sc.nexDouble();
                    resultado = Math.pow(num1,num2);

                    System.out.println("este es el resultado: "+ resultado);
                    break;


                case 6:
                    System.out.print("ingrese el numero");
                    num1 = sc.netDouble();
                    resultado = Math.sqrt(num1);

                    System.out.println("este es el resultado: ");
                    break;



                case 7:
                    System.out.print("ingrese angulo: ");
                    num1 = sc.netDouble();
                    resultado = Math.sin(Math.toRadians(num1));

                    System.out.println(" este es el resltado de seno: " + resultado);
                    break;    




                case 8:
                    System.out.print("ingrese angulo: ");
                    num1 = sc.netDouble();
                    resultado = Math.cos(Math.toRadians(num1));

                    System.out.println(" este es el resltado de coseno: " + resultado);
                    break;      



                case 9:
                    System.out.print("ingrese angulo: ");
                    num1 = sc.netDouble();
                    resultado = Math.tan(Math.toRadians(num1));

                    System.out.println(" este es el resltado de tangente: " + resultado);
                    break; 



                case 10:
                    System.out.print(" ingrese la base");
                    num1 = sc.out.nextDouble();
                    System.out.print("ingrese la altura");
                    num2 = sc.out.nextDouble();
                    resultado = num1 * num2 / 2;


                    System.out.println("el area del traingulo es: " + resltado );
                    break;


                case 11:
                    System.out.print("ingrese elradio");
                    num1 = sc.nexDouble();
                    resltado = Math.PI * num1 * num1;

                    System.out.println("este es el area del circulo: ")
                    break;  


                case 0:
                    System.out.println("saliendo______:")
                    break;

                    default:
                        System.out.println("error opcion no valida") 
          }


        } while(opcion !=0);
        sc.close();

    }
}