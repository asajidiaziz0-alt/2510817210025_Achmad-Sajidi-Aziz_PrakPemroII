package com.example.module06;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class StudentController {
    @FXML
    private TableView<Student> studentTable;

    @FXML
    private TableColumn<Student, String> studentIdCol;

    @FXML
    private TableColumn<Student, String> nameCol;

    @FXML
    public void initialize() {
        studentIdCol.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        ObservableList<Student> studentList = FXCollections.observableArrayList(
                new Student(1,"Achmad Sajidi Aziz", "2510817210025"),
                new Student(2,"Gusti Muhammad Andra Kurniawan", "2510912310037"),
                new Student(3,"Muhammad Rifqi Rahman", "2510817310003"),
                new Student(4,"Muhammad Noor Rezannanda", "2510912210004"),
                new Student(5,"Xiuhcoatl", "0000817010001"),
                new Student(6,"Creed Exequy", "2510817110011"),
                new Student(7,"The Arbitrators", "2510817010001"),
                new Student(8,"Embryo of Philosophy: Madness", "2210817310001"),
                new Student(9,"Qlipoth", "9910817110011"),
                new Student(10,"Terminus", "0000000000000")
        );

        studentTable.setItems(studentList);
    }
}
