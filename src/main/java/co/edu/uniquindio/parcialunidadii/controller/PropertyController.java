package co.edu.uniquindio.parcialunidadii.controller;

import co.edu.uniquindio.parcialunidadii.Decorator.FurnishedDecorator;
import co.edu.uniquindio.parcialunidadii.Decorator.PoolDecorator;
import co.edu.uniquindio.parcialunidadii.Facade.PropertyFacade;
import co.edu.uniquindio.parcialunidadii.Builder.Property;
import co.edu.uniquindio.parcialunidadii.Builder.TypeProperty;
import co.edu.uniquindio.parcialunidadii.Decorator.IProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PropertyController {

    @FXML private ComboBox<TypeProperty> comboType;
    @FXML private TextField txtCity, txtRooms, txtFloors, txtPrice;
    @FXML private CheckBox chkFurnished, chkPool;
    @FXML private TableView<Property> tableProperties;
    @FXML private TableColumn<Property, String> colType, colCity;
    @FXML private TableColumn<Property, Integer> colRooms, colFloors;
    @FXML private TableColumn<Property, Double> colPrice;

    private final PropertyFacade facade = new PropertyFacade();
    private ObservableList<Property> propertyList;

    @FXML
    public void initialize() {
        // Configurar columnas de la tabla
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colCity.setCellValueFactory(new PropertyValueFactory<>("city"));
        colRooms.setCellValueFactory(new PropertyValueFactory<>("nRooms"));
        colFloors.setCellValueFactory(new PropertyValueFactory<>("nFloors"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));

        comboType.setItems(FXCollections.observableArrayList(TypeProperty.values()));

        // --- DATOS QUEMADOS usando el patrón FACTORY a través del FACADE ---
        propertyList = FXCollections.observableArrayList(
                facade.createAndSaveProperty(TypeProperty.HOME, "Armenia", 3, 2, 250_000_000),
                facade.createAndSaveProperty(TypeProperty.APARTMENT, "Pereira", 2, 5, 180_000_000),
                facade.createAndSaveProperty(TypeProperty.ESTATE, "Calarcá", 5, 1, 500_000_000)
        );

        tableProperties.setItems(propertyList);
    }

    @FXML
    private void onAddProperty() {
        try {
            TypeProperty type = comboType.getValue();
            String city = txtCity.getText();
            int rooms = Integer.parseInt(txtRooms.getText());
            int floors = Integer.parseInt(txtFloors.getText());
            double price = Double.parseDouble(txtPrice.getText());

            IProperty property = facade.createAndSaveProperty(type, city, rooms, floors, price);

            // Aplicar decoradores
            if (chkFurnished.isSelected()) property = facade.furnishedDecorator(property);
            if (chkPool.isSelected()) property = facade.poolDecorator(property);

            // Crear Property actualizado con el nuevo precio decorado
            Property finalProperty = new Property.Builder()
                    .setType(type)
                    .setCity(city)
                    .setNRooms(rooms)
                    .setNFloors(floors)
                    .setPrice(property.getPrice())
                    .build();

            propertyList.add(finalProperty);
            clearFields();

        } catch (Exception e) {
            showAlert("Error", "Verifique los datos ingresados.");
            e.printStackTrace();
        }
    }

    @FXML
    private void onDeleteProperty() {
        Property selected = tableProperties.getSelectionModel().getSelectedItem();
        if (selected != null) {
            propertyList.remove(selected);
        } else {
            showAlert("Atención", "Seleccione un inmueble para eliminar.");
        }
    }

    private void clearFields() {
        comboType.setValue(null);
        txtCity.clear();
        txtRooms.clear();
        txtFloors.clear();
        txtPrice.clear();
        chkFurnished.setSelected(false);
        chkPool.setSelected(false);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
