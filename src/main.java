import java.util.Scanner;

public class main {
    public static double buscarMayor (double arr[]){
        double mayor = 0.0;
        int i=0;
        while (i< arr.length){

            if (arr[i]> mayor ){
                mayor= arr[i];
            }
            i++;
        }
        return mayor;
    }
    public static double buscarMenor (double arr[]){
        double menor = arr[0];
        int i=0;
        while (i< arr.length){

            if (arr[i]< menor ){
                menor= arr[i];
            }
            i++;
        }
        return menor;
    }
    public static float promedio (double arr[]){
        float promedio;
        int i =0 ;
        int suma=0;
        while (i < arr.length){
            suma += arr[i];
            i++;
        }
        promedio = (float)suma / arr.length;
        return promedio;
    }


    public static int sumarNaturales(int num){
        if(num>0){
            num += sumarNaturales(num-1);

        }

        return num;
    }
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);
        /* Realizar un programa Java que pida por teclado el nombre,
         edad y salario de una persona, y muestra el salario dependiendo de:
Si es menor de 16 no tiene edad para trabajar
Entre 19 y 50 años el salario es un 5 por ciento más
Entre 51 y 60 años el salario es un 10 por ciento más
Si es mayor de 60 el salario es un 15 por ciento más

        Scanner scanner  = new Scanner(System.in);
        System.out.println("Ingrese el nombre:");
        String nombre = scanner.nextLine();
        System.out.println("Ingrese el salario");
        int salario = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Ingrese la edad");
        int edad = scanner.nextInt();
        scanner.nextLine();
        if(edad<=16){
            System.out.println("ERROR no tiene mayoria de edad");
        }else if(19<=edad && edad<=50){
            salario += salario*0.05;
            System.out.println("Su salario es "+salario);
        }else if(51<= edad && edad<=60){
            salario += salario* 0.1;
            System.out.println("Su salario es "+salario);
        }else {
            salario += salario*0.15;
            System.out.println("Su salario es "+salario);
        }


        int a[]= new int[9];

        int i=0;
        int suma=0;
        while(i<9){
            System.out.println("Ingrese un num");
            a[i] = scanner.nextInt();
            scanner.nextLine();
            suma+= a[i];
            i++;
        }
        float promedio = (float)
                suma/a.length;
        System.out.println("El promedio es : " + promedio);



        System.out.println("Ingrese un numero");
        int num= scanner.nextInt();
        scanner.nextLine();
        num= sumarNaturales(num);
        System.out.println(num);
        */
        /*Realizar un programa Java que lea por teclado 20 temperaturas correspondientes a un
         mes y calcule el máximo, el mínimo y el promedio. Utilizar un array double.
         */
        double temp []= new double [20];
        int i=0;
        while (i < 20){
            System.out.println("ingrese temperatura del dia "+ (i+1));
            temp [i] = scanner.nextDouble();
            scanner.nextLine();
            i++;
        }
        System.out.println("Mayor: "+buscarMayor(temp));
        System.out.println("Menor: "+buscarMenor(temp));
        System.out.println("Promedio: "+promedio(temp));


    }

}


