package co.edu.uniquindio.parcialunidadii.Singleton;

import co.edu.uniquindio.parcialunidadii.Builder.Property;

import java.util.ArrayList;
import java.util.List;

//Aqui utilizamos SINGLETON como una database
public class Database {

    private static Database instance;
    private List<Property> properties;

    private Database() {
        properties = new ArrayList<>();
    }

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public void addProperty(Property property) {
        properties.add(property);
    }

    public List<Property> getProperties() {
        return properties;
    }

    public void clear() {
        properties.clear();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(" Listado de Propiedades:\n");
        for (Property p : properties) {
            sb.append(p).append("\n");
        }
        return sb.toString();
    }
}
