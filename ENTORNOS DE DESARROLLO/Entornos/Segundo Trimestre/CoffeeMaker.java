import java.lang.reflect.InaccessibleObjectException;

class InvalidCoffeParams extends RuntimeException{
    public InvalidCoffeParams(String msg){
        super(msg)
    }
}
enum coffeeTypes{
    EXPRESSO,AMERICANO,SOLO, MANCHADO, CON_LECHE
}
public class CoffeeMaker {
    final static int WATER_AMOUNT_MIN=10;
    final static int TEMP_MIN=0;
    final static int TEMP_MAX=100;
    private void validateInput(coffeeTypes coffeeType, float temp, float waterAmount) throws InvalidCoffeParams{
if (coffeeType.equals("")) throw new InvalidCoffeParams("Tipo de cafe incorrecto");
    }

    public boolean makeCoffee(coffeeTypes coffeeType, float temp, float waterAmount)throws InvalidCoffeParams {


                    // hacer café
               
               
    }
}