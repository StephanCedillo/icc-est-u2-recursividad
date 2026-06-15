public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("======Ejercicio 1======");
        System.out.println("El resultado de " + 5 + " es " + runEjercicio1(5));

        System.out.println("======Ejercicio 2======");
        System.out.println("Resultado: " + 2 + "^" + 5 + " = "+runEjercicio2(2,5));
        System.out.println("Resultado: " + 2 + "^" + 40+ " = "+runEjercicio2(2,40));
    }

    // Escriba una funcion recursiva que
    // calcule los numeros enteros consecutivos
    // desde 1 hasta un numero dado n
    // por ejemplo, si n es igual a 5
    // la funcion debe devolver 1+2+3+4+5 = 15

   
    public static int runEjercicio1(int n) {
        if (n == 1) {
            return 1;
        }
        int res = n + runEjercicio1(n - 1);
        
        return res;

    }

    // Potencia de un numero
     private static long runEjercicio2(int b,int e) {
        if (e==1) {
            return b;
        }else if(e<=0){
            return 1;
        }
       return  b * runEjercicio2(b,e-1);
    }



}
