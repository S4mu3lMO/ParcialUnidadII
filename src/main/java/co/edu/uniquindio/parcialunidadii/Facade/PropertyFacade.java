package co.edu.uniquindio.parcialunidadii.Facade;

import co.edu.uniquindio.parcialunidadii.Builder.Property;
import co.edu.uniquindio.parcialunidadii.Decorator.FurnishedDecorator;
import co.edu.uniquindio.parcialunidadii.Decorator.PoolDecorator;
import co.edu.uniquindio.parcialunidadii.Factory.ConcretePropertyFactory;
import co.edu.uniquindio.parcialunidadii.Singleton.Database;
import co.edu.uniquindio.parcialunidadii.Decorator.IProperty;
import co.edu.uniquindio.parcialunidadii.Factory.PropertyFactory;
import co.edu.uniquindio.parcialunidadii.Builder.TypeProperty;

import java.util.List;
//Aqui implementa FACADE, es una clase intermediaria que oculta la complejidad interna del sistema.

public class PropertyFacade {

    private final Database database;
    private final PropertyFactory factory;

    public PropertyFacade() {
        this.database = Database.getInstance();
        this.factory = new ConcretePropertyFactory();
    }


    public Property createAndSaveProperty(TypeProperty type, String city, int nRooms, int nFloors, double price) {
        Property property = factory.createProperty(type, city, nRooms, nFloors, price);
        database.addProperty(property);
        return property;
    }


    public IProperty furnishedDecorator(IProperty property) {
        return new FurnishedDecorator(property);
    }

    public IProperty poolDecorator(IProperty property) {
        return new PoolDecorator(property);
    }


    public List<Property> obtenerPropiedades() {
        return database.getProperties();
    }


    public void limpiarBase() {
        database.clear();
    }
}
