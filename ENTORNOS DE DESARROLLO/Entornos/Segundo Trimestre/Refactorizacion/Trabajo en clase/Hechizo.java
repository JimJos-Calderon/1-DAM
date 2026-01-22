import java.util.ArrayList;

class Hechicero{
    String nombre;
    int nivel;
    float destreza;
    float mana;

    ArrayList<Hechizo> hechizos  = new ArrayList<Hechizo>();
}

public abstract class Hechizo {
    
    String nombre = "default"; // nombre del hechizo
    String descripcion; // Breve descripción del hechizo
    private boolean preparado = true; // Determina si está preparado para lanzar el hechizo
  
    // constructor
    public Hechizo(Hechicero hechicero){
        this.hechicero = hechicero;
    }

    // El hechicero que lanza el hechizo
    Hechicero hechicero;
  
    boolean puedeLanzarHechizo() {
       return preparado && hechicero.mana > 0;
    }
 
    // Calcula el daño de una carta
    abstract float calcularDanno();
  }

 class HechizoTransformacion extends Hechizo{
    public HechizoTransformacion(Hechicero hechicero){
        super(hechicero);
    }
    @Override
    float calcularDanno() {
        return hechicero.nivel * 2 + hechicero.destreza;
    }
 }
 class HechizoEncantimiento extends Hechizo{
    public HechizoEncantimiento(Hechicero hechicero){
        super(hechicero);
    }
    @Override
    float calcularDanno() {
        return hechicero.nivel * 1 + hechicero.destreza;
    }
 }
 class HechizoEmbrujo extends Hechizo{
    public HechizoEmbrujo(Hechicero hechicero){
        super(hechicero);
    }
    @Override
    float calcularDanno() {
        return hechicero.nivel / 2 + hechicero.destreza;
    }
 }
 class HechizoMalefico extends Hechizo{
    public HechizoMalefico(Hechicero hechicero){
        super(hechicero);
    }
    @Override
    float calcularDanno() {
        return hechicero.nivel * 2;
    }
 }
 

 class Principal{

    public Principal(){
        Hechicero h1 = new Hechicero(); 

        Hechizo c1 = new HechizoEncantimiento( h1 );
        Hechizo c2 = new HechizoMalefico( h1 );

        h1.hechizos.add(c1);
        h1.hechizos.add(c2);

        c1.hechicero.nivel=2;
        c1.hechicero.destreza=3;
        c1.hechicero.mana=10;
        System.out.println(c1.calcularDanno());
    }
    public static void main(String[] args) {
        new Principal();
    }
 }