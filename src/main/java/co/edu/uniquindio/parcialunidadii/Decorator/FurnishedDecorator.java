package co.edu.uniquindio.parcialunidadii.Decorator;

public class FurnishedDecorator extends PropertyDecorator {

    public FurnishedDecorator(IProperty property) {
        super(property);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 50_000_000;
    }

    @Override
    public String getType() {
        return super.getType() + " (Amoblada)";
    }
}
