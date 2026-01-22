package tres;

// Realiza una clase letras que almacene una letra y la convierta a mayusculas.
// La clase tendra los siguientes metrodos:
// getLetraO el cual devolvera la letra.
// printLetra el cual muesta la letra por pantalla
public class Letra {
    // atributo
    private char let;

    public Letra(char l) {
        this.let = l;
        // permite guardar solo mayusculas
        if (l >= 'a') {
            System.out.println(this.let);
            this.let -= 'a';
            System.out.println(this.let);
            this.let += 'A';
            System.out.println(this.let);
        }
    } //metodo

    public char getLet() {
        return let;
    }

    public void setLet(char let) {
        this.let = let;
    }

    @Override
    public String toString() {
        return "Letra [let=" + let + "]";
    }






    
}// class
