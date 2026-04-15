package com.mycompany.app;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class App extends Application {

    // 🔹 Job class
    public static class Job {
        private String company;
        private String role;
        private String status;

        public Job(String company, String role, String status) {
            this.company = company;
            this.role = role;
            this.status = status;
        }

        public String getCompany() { return company; }
        public String getRole() { return role; }
        public String getStatus() { return status; }

        public void setStatus(String status) { this.status = status; }
    }

    // 🔹 Data list
    private final ObservableList<Job> jobList = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {

        // 🔹 Table
        TableView<Job> table = new TableView<>();

        TableColumn<Job, String> companyCol = new TableColumn<>("Company");
        companyCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCompany()));

        TableColumn<Job, String> roleCol = new TableColumn<>("Role");
        roleCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getRole()));

        TableColumn<Job, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getStatus()));

        table.getColumns().addAll(companyCol, roleCol, statusCol);
        table.setItems(jobList);

        // 🔹 Input fields
        TextField companyField = new TextField();
        companyField.setPromptText("Company");

        TextField roleField = new TextField();
        roleField.setPromptText("Role");

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Applied", "Interview", "Rejected", "Selected");
        statusBox.setValue("Applied");

        // 🔹 Buttons
        Button addBtn = new Button("Add");
        Button updateBtn = new Button("Update Status");
        Button deleteBtn = new Button("Delete");

        // 🔹 Add action
        addBtn.setOnAction(e -> {
            if (!companyField.getText().isEmpty() && !roleField.getText().isEmpty()) {
                jobList.add(new Job(
                        companyField.getText(),
                        roleField.getText(),
                        statusBox.getValue()
                ));
                companyField.clear();
                roleField.clear();
            }
        });

        // 🔹 Update action
        updateBtn.setOnAction(e -> {
            Job selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setStatus(statusBox.getValue());
                table.refresh();
            }
        });

        // 🔹 Delete action
        deleteBtn.setOnAction(e -> {
            Job selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                jobList.remove(selected);
            }
        });

        // 🔹 Layouts
        HBox inputBox = new HBox(10, companyField, roleField, statusBox, addBtn);
        HBox actionBox = new HBox(10, updateBtn, deleteBtn);

        VBox root = new VBox(15, inputBox, table, actionBox);
        root.setPadding(new Insets(15));

        // 🔹 Scene
        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Job Application Tracker");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
