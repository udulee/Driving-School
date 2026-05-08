package lk.ijse.drivingschool.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.drivingschool.bo.BOFactory;
import lk.ijse.drivingschool.BO.custom.CourseBO;
import lk.ijse.drivingschool.dto.CourseDTO;
import lk.ijse.drivingschool.tm.CourseTM;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class CourseManageController implements Initializable {

    @FXML
    private Button btnSave;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<String> cmbStatus;

    @FXML
    private TableColumn<CourseTM, String> colCourseId;

    @FXML
    private TableColumn<CourseTM, String> colCourseName;

    @FXML
    private TableColumn<CourseTM, String> colDescription;

    @FXML
    private TableColumn<CourseTM, String> colDuration;

    @FXML
    private TableColumn<CourseTM, Double> colFee;

    @FXML
    private TableColumn<CourseTM, String> colStatus;

    @FXML
    private TableView<CourseTM> tblCourse;

    @FXML
    private TextField txtCourseId;

    @FXML
    private TextField txtCourseName;

    @FXML
    private TextArea txtDescription;

    @FXML
    private TextField txtDuration;

    @FXML
    private TextField txtFee;

    CourseBO courseBO = (CourseBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.COURSE);

    @FXML
    void handleClear(ActionEvent event) {
        txtCourseId.clear();
        txtCourseName.clear();
        txtDescription.clear();
        txtDuration.clear();
        txtFee.clear();
        cmbStatus.setValue(null);
    }

    @FXML
    void handleDeleteCourse(ActionEvent event) {
        try {
            String courseId = txtCourseId.getText();

            if (courseId.isEmpty()) {
                new Alert(Alert.AlertType.INFORMATION, "Please select a course to delete.").show();
                return;
            }

            boolean isDeleted = courseBO.deleteCourse(courseId);

            if (isDeleted) {
                loadTable();
                new Alert(Alert.AlertType.INFORMATION, "Course Deleted").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Course Not Deleted").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
        }
    }

    @FXML
    void handleSaveCourse(ActionEvent event) {
        try {
            String courseName = txtCourseName.getText();
            String description = txtDescription.getText();
            String duration = txtDuration.getText();
            String fee = txtFee.getText();

            if (courseName.isEmpty() || description.isEmpty() || duration.isEmpty() || fee.isEmpty()) {
                new Alert(Alert.AlertType.INFORMATION, "Please fill in all fields.").show(); // Fixed: added .show()
                return;
            }

            if (cmbStatus.getSelectionModel().getSelectedItem() == null) {
                new Alert(Alert.AlertType.INFORMATION, "Please select a status.").show();
                return;
            }

            String status = cmbStatus.getSelectionModel().getSelectedItem();

            CourseDTO course = new CourseDTO(courseName, duration, Double.parseDouble(fee), status, description);

            boolean isSave = courseBO.saveCourse(course);

            if (isSave) {
                loadTable();
                handleClear(event);
                new Alert(Alert.AlertType.INFORMATION, "Course Saved").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Course Not Saved").show();
            }
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Fee must be a valid number.").show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
        }
    }

    @FXML
    void handleSearchCourse(ActionEvent event) {
        // TODO: implement search
    }

    @FXML
    void handleUpdateCourse(ActionEvent event) {
        try {
            String courseId = txtCourseId.getText();
            String courseName = txtCourseName.getText();
            String description = txtDescription.getText();
            String duration = txtDuration.getText();
            String fee = txtFee.getText();

            if (courseId.isEmpty() || courseName.isEmpty() || description.isEmpty() || duration.isEmpty() || fee.isEmpty()) {
                new Alert(Alert.AlertType.INFORMATION, "Please fill in all fields.").show(); // Fixed: added .show()
                return;
            }

            if (cmbStatus.getSelectionModel().getSelectedItem() == null) {
                new Alert(Alert.AlertType.INFORMATION, "Please select a status.").show();
                return;
            }

            String status = cmbStatus.getSelectionModel().getSelectedItem();

            CourseDTO course = new CourseDTO(courseId, courseName, duration, Double.parseDouble(fee), status, description);

            boolean isUpdate = courseBO.updateCourse(course);

            if (isUpdate) {
                loadTable();
                handleClear(event);
                new Alert(Alert.AlertType.INFORMATION, "Course Updated").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Course Not Updated").show();
            }
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Fee must be a valid number.").show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
        }
    }

    @FXML
    void onTableClick(MouseEvent event) {
        CourseTM selectedItem = tblCourse.getSelectionModel().getSelectedItem();
        if (selectedItem == null) {
            return;
        }
        txtCourseId.setText(selectedItem.getCourseId());
        txtCourseName.setText(selectedItem.getCourseName());
        txtDescription.setText(selectedItem.getDescription());
        txtDuration.setText(selectedItem.getDuration());
        txtFee.setText(String.valueOf(selectedItem.getFree()));
        cmbStatus.getSelectionModel().select(selectedItem.getStatus());
    }

    @Override
    public void initialize(URL location, ResourceBundle resourceBundle) {
        try {
            // Populate status combo box
            cmbStatus.setItems(FXCollections.observableArrayList("Active", "Inactive"));
            setCellValueFactory();
            loadTable();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error initializing page: " + e.getMessage()).show();
        }
    }

    private void setCellValueFactory() {
        // Fixed: each column now maps to its own correct property
        colCourseId.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        colCourseName.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        colDuration.setCellValueFactory(new PropertyValueFactory<>("duration"));
        colFee.setCellValueFactory(new PropertyValueFactory<>("free"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
    }

    private void loadTable() {
        try {
            ArrayList<CourseDTO> courseList = (ArrayList<CourseDTO>) courseBO.getAllCourse();
            ArrayList<CourseTM> courseTMS = new ArrayList<>();
            for (CourseDTO c : courseList) {
                courseTMS.add(new CourseTM(
                        c.getCourseId(),
                        c.getCourseName(),
                        c.getDuration(),
                        c.getFee(),
                        c.getStatus(),
                        c.getDescription()
                ));
            }
            tblCourse.setItems(FXCollections.observableArrayList(courseTMS));
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load courses: " + e.getMessage()).show();
        }
    }
}