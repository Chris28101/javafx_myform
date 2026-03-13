package com.example.myformjavafx;

import java.sql.SQLException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Window;



public class RegisterController {
    @FXML
    private TextField fName;

    @FXML
    private TextField lName;

    @FXML
    private TextField phoneNum;

    @FXML
    private TextField emailAddy;

    @FXML
    private TextField streetAddy;

    @FXML
    private TextField streetAddy2;

    @FXML
    private TextField city;

    @FXML
    private TextField state;

    @FXML
    private TextField postal;

    @FXML
    private Button subButton;

    @FXML
    public void register(ActionEvent event) throws SQLException {

        Window owner = subButton.getScene().getWindow();


        if (fName.getText().isEmpty()){
            showAlert(Alert.AlertType.ERROR, owner, "Form Error!", "Plz enter your first name");
            return;
        }

        if(lName.getText().isEmpty()){
            showAlert(Alert.AlertType.ERROR, owner, "Form Error", "Plz enter your last name");
            return;
        }

        if(phoneNum.getText().isEmpty()){
            showAlert(Alert.AlertType.ERROR, owner, "Form Error", "Plz enter your PHONE NUMBER");
            return;
        }

        if(emailAddy.getText().isEmpty()){
            showAlert(Alert.AlertType.ERROR, owner, "Form Error", "Plz enter your email address");
            return;
        }

        if(streetAddy.getText().isEmpty()){
            showAlert(Alert.AlertType.ERROR, owner, "Form Error", "Plz enter your Street address");
            return;
        }

        if(city.getText().isEmpty()){
            showAlert(Alert.AlertType.ERROR, owner, "Form Error", "Plz enter the city you reside in");
            return;
        }

        if(state.getText().isEmpty()){
            showAlert(Alert.AlertType.ERROR, owner, "Form Error", "Plz enter the state you reside in");
            return;
        }


        if(postal.getText().isEmpty()){
            showAlert(Alert.AlertType.ERROR, owner, "Form Error", "Plz enter your postal code");
            return;
        }

        String first = fName.getText();
        String last = lName.getText();
        String email = emailAddy.getText();
        String phone = phoneNum.getText();

        JdbcDao jdbcDao = new JdbcDao();
        jdbcDao.insertRecord(first,last,email,phone);

        showAlert(Alert.AlertType.CONFIRMATION,owner, "Registration Successful!","Welcome" + first + "  " + last + " and your email is: " + email);

    }





    private static void showAlert(Alert.AlertType alertType, Window owner, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initOwner(owner);
        alert.show();
    }

}