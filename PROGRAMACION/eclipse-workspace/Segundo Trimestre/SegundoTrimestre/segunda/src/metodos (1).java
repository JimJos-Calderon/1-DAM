package cosas;

public class metodos {

    // Inversor de numeros
    public static int inversor(int n) {

        //Variables
        int mov = 0;

        while (n > 0) {
            int num = n % 10; // Saca el resto que es el numero a usar
            mov = mov * 10 + num; // Mueve a la izquierda el numero y le suma el resto
            n = n / 10; // Elimina el primer numero por la izquierda
        }
        return mov;
    } //Fin metodo

    // Conversor de decimal a binario
    public static int MBinario(int n) {

        //Variables
        int r;
        int bin = 0; // almacen
        int mov = 1;
        int cont = 0;

        //Inicio bucle
        while (n > 0) {

            r = n % 2; // Saca el 0 o 1
            bin += r * mov; // Agrega el resto al número final
            mov *= 10; // Mueve los numeros uno a la derecha al multiplicarlo por 10

            //Testeo: System.out.println("resto: " + r);

            n = n / 2; //Divide el numero
        }
        return bin;
    } //Fin metodo

    // Comprobador de numeros primos
    public static boolean primo(int n) {

        //Variables
        boolean primo = true;
        int i = 2;

        //Inicio bucle
        while (i < n && primo) { // Si i es menor que n y que primo

            if (n % i == 0) { // Si el resto de n entre i es igual a 0
                primo = false; // Convierte primo a false
            }
            i++; // Le suma 1 a i
        }
        return primo;
    } //Fin metodo

    // Contador de digitos
    public static int ContadorD(int n) {

        // Variables
        int d = 0;

        //Inicio bucle
        do {
            n = n / 10; //elimina un numero por bucle
            d++; //suma un numero a d por bucle
        } while (n > 0); //se ejecuta hasta que n sea 0
        return d;
    }// Fin metodo

    // Obtener el factorial de un numero
    public static int factorialfor(int num) {

        //variables
        int fac = 1;

        //bucle
        for (int i = num; i >= 1; i--) { //i es igual a num, y si i es mayor o igual a 1 le resta uno a cada vuelta
            fac = fac * i; //para obtener el fac lo multiplica por i y lo guarda en fac en cada ronda

        }//Fin de bucle
        return fac;
    }// Fin metodo
    public static int factorialwhile(int num) {

        //variables
        int fac = 1;

        while (num > 1) { //mientras num sea mayor a 1 sigue
            fac = fac * num; //multiplica fac por el numero en cada vuelta
            num--; //resta uno a num en cada vuelta
        }
        return fac;
    }// Fin metodo
    public static int factorialrecursivo(int num) {

        if (num == 1)
            return 1;
        else
            return num * factorialrecursivo(num - 1);
        //esta mierda es jodida de explicar, no creo ser capaz
        //Mejor preguntar a pepe que lo explique otra vez o explicarlo en persona
    }// Fin metodo

    // Potencia de dos numero
    public static int potenciawhile(int base, int exp) {

        //Variables
        int res = 1, i = 0;

        //Bucle
        while (i < exp) { //mientras i sea menor que exp
            res *= base; //multiplica res por base y lo guarda en el propio res
            i++; // cada pasada suma 1 a i
        }//Fin bucle
        return res;

    }// Fin metodo
    public static int potenciafor(int base, int exp) {

        //Variables
        int res = 1;

        for (int i = 0; i < exp; i++) { //mientras que este sea menor que exp sigue, le suma 1 en cada ciclo
            res *= base; //Multiplica el resto por la base y lo guarda en res

        }

        return res;
    }// Fin metodo
    public static int potenciarecur(int base, int exp) {

        if (exp == 0)
            return 1;
        else
            return base * potenciarecur(base, exp - 1);

    }// Fin metodo

    //Maximo comun divisor
    public static int MCD(int a, int b) {

        int r = a % b; //Le da a R el resto de a entre b
        //Esto debe hacerse una vez para darle a r un valor

        while (r != 0) { //Mientras r no sea 0 se ejecuta

            //reasigna los valores
            a = b;
            b = r;

            //r es el resto de a entre b
            r = a % b;

        }
        return b;
    }// Fin metodo

    //Minimo comun multiplo
    public static int MCM(int a, int b) {

        int p = a * b; // p es la multiplicacion de ambos

        return p / MCD(a,b); //divide p entre el minumo comun multiplo (metodo de arriba)
    }// Fin metodo


} //Fin del class