
package practicas.tarea04_calculadora;
import java.lang.Math;

public class Operaciones {
   double numeroA=0;double numeroB=0;double resultado=0;

    double suma(double a, double b){
        resultado=a+b;
        return resultado;
    }
    double resta(double a, double b){
        resultado=a-b;
        return resultado;
    }
    double multiplicacion(double a, double b){
        resultado=a*b;
        return resultado;
    }
    double division(double a, double b){
        try {
            resultado = a/b;
            return resultado;
        } catch (ArithmeticException e) {
            System.out.println("error de sintaxis");
            return 0;
        }
        //return resultado;
    }
    double raiz(double a, double b){
        b=1/b;
        resultado=Math.pow(a, b);
        return resultado;
    }
    double potencia(double a, double b){
        resultado=Math.pow(a, b);
        return resultado;
    }
    
   
}
