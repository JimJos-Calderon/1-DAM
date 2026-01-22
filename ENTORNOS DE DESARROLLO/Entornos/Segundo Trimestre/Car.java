
public abstract class Car {
    String model;
    String brand;
    String registration;

    public abstract boolean validateRegistration();

}

class OldCar extends Car {
    @Override
    public boolean validateRegistration() {
        return registration.length() == 8;
    }
}

class NewCar extends Car {
    @Override
    public boolean validateRegistration() {

        return registration.length() == 7;
    }
}
