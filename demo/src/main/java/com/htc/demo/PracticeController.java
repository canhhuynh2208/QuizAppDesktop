/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.htc.demo;

import com.htc.pojo.Question;
import com.htc.services.BaseServices;
import com.htc.services.question.ChoiceServices;
import com.htc.services.question.LimitQuestionServiceDecorator;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

/**
 * FXML Controller class
 *
 * @author admin
 */
public class PracticeController implements Initializable {
    @FXML private TextField txtNum;
    @FXML Text txtContent;
    @FXML Text txtResult;
    @FXML VBox vboxChoices;
    /**
     * Initializes the controller class.
     */
    
    private int position;
    private List<Question> questions;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    
    public void handleStart(ActionEvent event) throws SQLException{
        int num = Integer.parseInt(this.txtNum.getText());
        
        BaseServices lQuestions = new LimitQuestionServiceDecorator(num);
        this.questions = lQuestions.list();
        position = 0;
        loadQuestion();
    }
    
    private void loadQuestion(){
        Question q = this.questions.get(position);
        this.txtContent.setText(q.getContent());
        this.txtContent.setStyle("-fx-fill: white");
        ToggleGroup tg = new ToggleGroup();
        this.vboxChoices.getChildren().clear();
        for(var c : q.getChoices()){
            RadioButton rdo = new RadioButton(c.getContent());
            rdo.setStyle("-fx-text-fill: white");
            rdo.setToggleGroup(tg);
            
            this.vboxChoices.getChildren().add(rdo);
        }
        
    }
    
    public void handleCheck(ActionEvent event){
        Question q = this.questions.get(position);
        for(int i = 0; i < q.getChoices().size(); i++){
            if(q.getChoices().get(i).isCorrect()){
                RadioButton r = (RadioButton)this.vboxChoices.getChildren().get(i);
                if(r.isSelected())
                {
                    this.txtResult.setText("Chính xác");
                    this.txtResult.setStyle("-fx-fill: blue");
                }
                else{
                    this.txtResult.setText("Ngu như bò");
                    this.txtResult.setStyle("-fx-fill: red");
                }
                
            }
        }
    }
    
    public void handleNext(ActionEvent event){
        if(this.position < this.questions.size() -1){
            this.txtContent.setText("");
            this.position++;
            this.loadQuestion();
        }
    }
    
    public void handlePrev(ActionEvent event){
        if(this.position >= 0){
            this.txtContent.setText("");
            this.position--;
            this.loadQuestion();
        }
    }
}
