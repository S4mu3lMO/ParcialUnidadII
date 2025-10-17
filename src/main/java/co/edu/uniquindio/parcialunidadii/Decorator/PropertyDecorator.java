package co.edu.uniquindio.parcialunidadii.Decorator;

public abstract class PropertyDecorator implements IProperty {
    protected IProperty decoratedProperty;

    public PropertyDecorator(IProperty property) {
        this.decoratedProperty = property;
    }

    @Override
    public String getType() {
        return decoratedProperty.getType();
    }

    @Override
    public double getPrice() {
        return decoratedProperty.getPrice();
    }
}
