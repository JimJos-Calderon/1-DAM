public class Propuesto2 {
private int numero;
Propuesto2 (int num) {
    this.numero=num;
}
public int getNumero() {
    return numero;
}
public void setNumero(int numero) {
    this.numero = numero;
}

@Override
public String toString() {
    return "Propuesto2 [numero=" + numero + "]";
}
//metodos propios pedidos en el enunciado 
public int doble(){
    return 2*this.numero;
}
public int triple(){
    return 3*this.numero;
}
public int cuadruple(){
    return 4*this.numero;
}

//metodo añade que permite sumarle un numero al tributo
public void aniade(int tremendo){
    this.numero+=tremendo;
    }
//metodo resta que resta un numero al atributo
public void resta(int parametro){
    this.numero-=parametro;
}


}//fin class
