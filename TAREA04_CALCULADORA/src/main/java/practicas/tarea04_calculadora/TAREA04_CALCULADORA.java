package practicas.tarea04_calculadora;


public class TAREA04_CALCULADORA {
    
    
    public static void main(String[] args) {
        LecturaDeDatos leerEntrada= new LecturaDeDatos();
        Operaciones operacion= new Operaciones();
        
        int Opcion=0;
        double a=0; double b=0;
        a=leerEntrada.leerDouble("Ingrese el numero a: ");
        b=leerEntrada.leerDouble("Ingrese el numero b: ");
        do{
            System.out.println("MENU");
            System.out.println("1.SUMA");
            System.out.println("2.RESTA");
            System.out.println("3.MULTIPLICACION");
            System.out.println("4.DIVISION");
            System.out.println("5.RAIZ");
            System.out.println("6.POTENCIA");
            System.out.println("7.SALIR");
            Opcion=leerEntrada.leerEntero("Ingrese opcion");
            switch(Opcion){
                case 1://suma
                    System.out.println("EL RESTULTADO ES:");
                    System.out.println(operacion.suma(a,b));
                    
                break;
                case 2://resta
                    System.out.println("EL RESTULTADO ES:");
                    System.out.println(operacion.resta(a,b));
                break;
                case 3://multiplicacion
                    System.out.println("EL RESTULTADO ES:");
                    System.out.println(operacion.multiplicacion(a,b));
                break;
                case 4://division
                    System.out.println("EL RESTULTADO ES:");
                    System.out.println(operacion.division(a,b));
                break;
                case 5://raiz
                    System.out.println("EL RESTULTADO ES:");
                    System.out.println(operacion.raiz(a,b));
                break;
                case 6://potencia
                    System.out.println("EL RESTULTADO ES:");
                    System.out.println(operacion.potencia(a,b));
                break;
                case 7:
                    System.out.println("Saliendo...");
                break;
                default:
                    System.out.println("ERROR: Opcion fuera de rango");
                    
            }
        
        }while(Opcion!=7);
        
    }
}
