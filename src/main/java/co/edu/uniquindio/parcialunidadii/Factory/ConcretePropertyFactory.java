package co.edu.uniquindio.parcialunidadii.Factory;

import co.edu.uniquindio.parcialunidadii.Builder.Property;
import co.edu.uniquindio.parcialunidadii.Builder.TypeProperty;

public class ConcretePropertyFactory implements PropertyFactory {
    // Aqui implentamos factory, me sirve para centralizar la creación de objetos sin que el código que los usa tenga que conocer cómo se crean internamente.

    @Override
    public Property createProperty(TypeProperty type, String city, int nRooms, int nFloors, double price) {
        return new Property.Builder()
                .setType(type)
                .setCity(city)
                .setNRooms(nRooms)
                .setNFloors(nFloors)
                .setPrice(price)
                .build();
    }
}
