package org.example.atividadeavaliativajavafx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private TextField tNome, tEmail, tPeso, tAltura;

    @FXML
    private TableView tabela;

    @FXML
    private TableColumn cNome, cEmail, cIMC;

    ObservableList lista;

    @FXML
    public void initialize(){
        cNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        cEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        cIMC.setCellValueFactory(new PropertyValueFactory<>("IMC"));

        lista = FXCollections.observableArrayList();
        tabela.setItems(lista);

    }

    @FXML
    protected void onHelloButtonClick() {
        String nome, email;
        double IMC, peso, altura;

        try {
            nome = tNome.getText();
            email = tEmail.getText();
            peso = Double.parseDouble(tPeso.getText());
            altura = Double.parseDouble(tAltura.getText());

            tNome.clear();
            tEmail.clear();
            tPeso.clear();
            tAltura.clear();


            if (altura <= 0) {
                return; //Evita que a possível divisão por zero aconteça

            }

            IMC = peso / (altura * altura);

            lista.add(new Usuario(nome, email, IMC));

        } catch (NumberFormatException e){
            return; //Evita do código dar erro caso o usuário digite letras em vez de numeros

        }
    }
}
