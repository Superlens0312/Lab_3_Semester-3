/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab_3;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;


/**
 *
 * @author 2488638
 */
public class Lab_3 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {    
       launch(args);
    }

    @Override
    public void start(Stage stage) {
        BorderPane bp = new BorderPane();
        
        
        GridPane gp = new GridPane();
        gp.setAlignment(Pos.TOP_LEFT);
        gp.setHgap(10);
        gp.setVgap(10);
        gp.setPadding(new Insets(25, 25, 25, 25));
        
        bp.setTop(gp);
        
        Label FirstName = new Label("First Name: ");
        gp.add(FirstName, 0, 0);
        
        Label LastName = new Label("Last Name: ");
         gp.add(LastName, 0, 1);
         
        Label Email = new Label("Email: ");
         gp.add(Email, 0, 2);
         
         Label Password = new Label("Password: ");
         gp.add(Password, 0, 3);
         
        TextField FirstnameTextField = new TextField();
        gp.add(FirstnameTextField, 1, 0);
        TextField LastNameTextField = new TextField();
        gp.add(LastNameTextField, 1, 1);
        TextField EmailTextField = new TextField();
        gp.add(EmailTextField, 1, 2);

        PasswordField PasswordBox = new PasswordField();
        gp.add(PasswordBox, 1, 3);
        
        Button register = new Button("Register");
        register.setDisable(true);
        
        Button Clear = new Button("Clear");
        gp.add(register, 0, 4);
        gp.add(Clear, 1, 4);
        
        final Text actiontarget = new Text();
        gp.add(actiontarget, 1, 6); 
        
     
        
        FirstnameTextField.setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent t) {
                if(!FirstnameTextField.getText().isEmpty() && 
                        !LastNameTextField.getText().isEmpty() &&
                        !EmailTextField.getText().isEmpty()&&
                        !PasswordBox.getText().isEmpty()) {
                    register.setDisable(false);
                }
            }
        }); {
        
    }
        LastNameTextField.setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent t) {
                if(!FirstnameTextField.getText().isEmpty() && 
                        !LastNameTextField.getText().isEmpty() &&
                        !EmailTextField.getText().isEmpty()&&
                        !PasswordBox.getText().isEmpty()) {
                    register.setDisable(false);
                }
               
            }
        }); {
        
    }
        EmailTextField.setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent t) {
                if(!FirstnameTextField.getText().isEmpty() && 
                        !LastNameTextField.getText().isEmpty() &&
                        !EmailTextField.getText().isEmpty()&&
                        !PasswordBox.getText().isEmpty()) {
                    register.setDisable(false);
                }
               
            }
        }); {
        
    }
        PasswordBox.setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent t) {
                if(!FirstnameTextField.getText().isEmpty() && 
                        !LastNameTextField.getText().isEmpty() &&
                        !EmailTextField.getText().isEmpty()&&
                        !PasswordBox.getText().isEmpty()) {
                    register.setDisable(false);
                }
               
            }
        }); {
        
    }
        
        register.setOnAction(new EventHandler<ActionEvent>() {
        @Override
        public void handle(ActionEvent t) {
        if(EmailTextField.getText().contains("@") && EmailTextField.getText().contains(".") &&
            PasswordBox.getText().matches(".*[a-zA-Z].*") && PasswordBox.getText().matches(".*\\d.*")){
            actiontarget.setFill(Color.SPRINGGREEN);
            actiontarget.setText("Welcome!");
        } else {
            actiontarget.setFill(Color.CRIMSON);
            actiontarget.setText("Invalid Email/Password");
         }
        }
    }); 
        
        Clear.setOnAction(new EventHandler<ActionEvent>() {
        @Override
        public void handle(ActionEvent t) {
         FirstnameTextField.clear();
         LastNameTextField.clear();
         EmailTextField.clear();
         PasswordBox.clear();
         register.setDisable(true);
        }
    });
        
        Scene scene = new Scene(bp, 350, 275);
        stage.setScene(scene);    
        stage.setTitle("User Registration Form");
        stage.show(); 
    }
    
}
