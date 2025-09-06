/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.htc.demo;

import com.htc.pojo.Category;
import com.htc.pojo.Level;
import com.htc.pojo.Question;
import com.htc.services.BaseServices;
import com.htc.services.FlyweightFactory;
import com.htc.services.question.BaseQuestionServices;
import com.htc.services.question.CategoryQuestionServiceDecorator;
import com.htc.services.question.LevelQuestionServiceDecorator;
import com.htc.services.question.LimitQuestionServiceDecorator;
import com.htc.utils.MyConfigs;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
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
    @FXML private ComboBox<Category> cbCates;
    @FXML private ComboBox<Level> cbLevels;
    /**
     * Initializes the controller class.
     */
    
    private int position;
    private List<Question> questions;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            this.cbCates.setItems(FXCollections.observableList(FlyweightFactory.getData(MyConfigs.cateService, "categories")));
            this.cbLevels.setItems(FXCollections.observableList(FlyweightFactory.getData(MyConfigs.levelService, "levels")));
        } catch (SQLException ex) {
            Logger.getLogger(PracticeController.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
            
    }    
    
    
    public void handleStart(ActionEvent event) throws SQLException{
        int num = Integer.parseInt(this.txtNum.getText());
        
        BaseQuestionServices lQuestions = MyConfigs.quesService;
        
        Category c = this.cbCates.getSelectionModel().getSelectedItem();
        if(c != null)
            lQuestions = new CategoryQuestionServiceDecorator(lQuestions, c.getId());
        Level l = this.cbLevels.getSelectionModel().getSelectedItem();
        if(l != null)
            lQuestions = new LevelQuestionServiceDecorator(lQuestions, l.getId());
        
        lQuestions = new LimitQuestionServiceDecorator(lQuestions, num);
        this.questions = lQuestions.list();
        position = 0;
        loadQuestion();
    }
    
    private void loadQuestion(){
        Question q = this.questions.get(position);
        this.txtContent.setText(q.getContent());
        this.txtContent.getStyleClass().add("text");
        ToggleGroup tg = new ToggleGroup();
        this.vboxChoices.getChildren().clear();
        for(var c : q.getChoices()){
            RadioButton rdo = new RadioButton(c.getContent());
            rdo.getStyleClass().add("custom-radio-button");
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
                    this.txtResult.setStyle("-fx-fill: #3CB371");
                }
                else{
                    this.txtResult.setText("Ngu như bò");
                    this.txtResult.setStyle("-fx-fill: #DC143C");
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
        if(this.position > 0){
            this.txtContent.setText("");
            this.position--;
            this.loadQuestion();
        }
    }
}
