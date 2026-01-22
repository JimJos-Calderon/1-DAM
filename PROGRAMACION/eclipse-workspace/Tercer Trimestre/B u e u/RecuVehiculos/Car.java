package RecuVehiculos;

public class Car implements Multable{

	protected int velocidad;
	protected double PrecioNormal;
	protected String color;
    protected int multa = 0;


	public Car(int velocidad, double precioNormal, String color) {
		super();
		this.velocidad = velocidad;
		PrecioNormal = precioNormal;
		this.color = color;
	}

	public int getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(int velocidad) {
		this.velocidad = velocidad;
	}
	public double getPrecioNormal() {
		return PrecioNormal;
	}

	public void setPrecioNormal(double precioNormal) {
		PrecioNormal = precioNormal;
	}
	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getPrecioVenta() {
		return 20000.0;
	}
	

    @Override
    public String aumentarMulta(int cantidad) {
        if (multa + cantidad > MULTA_MAX) {
            return "No se puede superar la multa máxima de " + MULTA_MAX;
        }
        multa += cantidad;
        return "Multa aumentada. Nueva multa: " + multa;
    }

    @Override
    public String disminuirMulta(int cantidad) {
        if (multa - cantidad < 0) {
            return "La multa no puede ser inferior a 0";
        }
        multa -= cantidad;
        return "Multa disminuida. Nueva multa: " + multa;
    }

    public int getMulta() {
        return multa;
    }


	@Override
	public String toString() {
		return "Car [velocidad=" + velocidad + ", PrecioNormal=" + PrecioNormal + ", color=" + color + "]";
	}

}
