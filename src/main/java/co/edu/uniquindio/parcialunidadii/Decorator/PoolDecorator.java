package co.edu.uniquindio.parcialunidadii.Decorator;

public class PoolDecorator extends PropertyDecorator {

    public PoolDecorator(IProperty property) {
        super(property);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 80_000_000;
    }

    @Override
    public String getType() {
        return super.getType() + " (Piscina)";
    }
}
