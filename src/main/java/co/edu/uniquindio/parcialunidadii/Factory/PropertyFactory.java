package co.edu.uniquindio.parcialunidadii.Factory;
// Interfaz de mi factory

import co.edu.uniquindio.parcialunidadii.Builder.Property;
import co.edu.uniquindio.parcialunidadii.Builder.TypeProperty;

public interface PropertyFactory {
    Property createProperty(TypeProperty type, String city, int nRooms, int nFloors, double price);
}
