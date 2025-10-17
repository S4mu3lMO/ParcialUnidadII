package co.edu.uniquindio.parcialunidadii.Builder;

import co.edu.uniquindio.parcialunidadii.Decorator.IProperty;

public class Property implements IProperty {

    private TypeProperty type;
    private String city;
    private int nRooms;
    private int nFloors;
    private double price;


    private Property(Builder builder) {
        this.type = builder.type;
        this.city = builder.city;
        this.nRooms = builder.nRooms;
        this.nFloors = builder.nFloors;
        this.price = builder.price;
    }

    //Builder
    public static class Builder {
        private TypeProperty type;
        private String city;
        private int nRooms;
        private int nFloors;
        private double price;

        public Builder setType(TypeProperty type) {
            this.type = type;
            return this;
        }

        public Builder setCity(String city) {
            this.city = city;
            return this;
        }

        public Builder setNRooms(int nRooms) {
            this.nRooms = nRooms;
            return this;
        }

        public Builder setNFloors(int nFloors) {
            this.nFloors = nFloors;
            return this;
        }

        public Builder setPrice(double price) {
            this.price = price;
            return this;
        }

        public Property build() {
            return new Property(this);
        }
    }


    public TypeProperty getTypeEnum() {
        return type;
    }

    @Override
    public String getType() {
        return type != null ? type.name() : "";
    }

    public void setType(TypeProperty type) {
        this.type = type;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getNRooms() {
        return nRooms;
    }

    public void setNRooms(int nRooms) {
        this.nRooms = nRooms;
    }

    public int getNFloors() {
        return nFloors;
    }

    public void setNFloors(int nFloors) {
        this.nFloors = nFloors;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return "Propiedad tipo " + type + " en " + city + " con " + nRooms + " habitaciones y " + nFloors + " pisos.";
    }

    @Override
    public String toString() {
        return getDescription() + " - Precio: $" + price;
    }
}
