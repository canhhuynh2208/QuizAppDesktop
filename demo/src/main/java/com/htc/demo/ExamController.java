/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.htc.demo;

import com.htc.pojo.Choice;
import com.htc.pojo.Question;
import com.htc.services.exam.ExamStrategy;
import com.htc.services.exam.ExamTypes;
import com.htc.services.exam.FixedStrategy;
import com.htc.services.exam.SpecificStrategy;
import com.htc.utils.MyAlert;
import java.net.URL;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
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
public class ExamController implements Initializable {

    @FXML
    ComboBox<ExamTypes> cbTypes;
    @FXML
    ListView<Question> lvQues;
    @FXML
    TextField txtNum;
    private Map<Integer, Choice> answers = new HashMap<>();
    private List<Question> questions;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.cbTypes.setItems(FXCollections.observableArrayList(ExamTypes.values()));
        txtNum.setVisible(false);
        this.cbTypes.getSelectionModel().selectedItemProperty().addListener(e -> {
            if (this.cbTypes.getSelectionModel().getSelectedItem() == ExamTypes.SPECIFIC) {
                this.txtNum.setVisible(true);
            } else {
                this.txtNum.setVisible(false);
            }
        });
        this.lvQues.setCellFactory(param -> new ListCell<Question>() {

            @Override
            protected void updateItem(Question q, boolean empty) {
                super.updateItem(q, empty);
                if (q == null || empty == true) {
                    setGraphic(null);
                } else {
                    VBox v = new VBox(5);
                    v.setStyle("-fx-border-width:1;-fx-border-color:gray;-fx-padding:6;");
                    Text t = new Text(q.getContent());
                    v.getChildren().add(t);
                    ToggleGroup tg = new ToggleGroup();
                    for (var c : q.getChoices()) {
                        RadioButton r = new RadioButton(c.getContent());
                        r.setToggleGroup(tg);
                        
                        if(answers.get(q.getId()) == c)
                            r.setSelected(true);
                        
                        r.setOnAction(p ->{
                            if(r.isSelected())
                                answers.put(q.getId(), c);
                        });
                                
                        v.getChildren().add(r);
                    }
                    setGraphic(v);
                }
            }
        });
    }

    public void handleStart(ActionEvent event) {
        ExamStrategy es = new FixedStrategy();

        if (this.cbTypes.getSelectionModel().getSelectedItem() == ExamTypes.SPECIFIC) {
            es = new SpecificStrategy(Integer.parseInt(this.txtNum.getText()));
        }
        try {
            this.questions = es.getQuestions();
            Collections.shuffle(questions);
            this.lvQues.setItems(FXCollections.observableList(this.questions));
        } catch (SQLException e) {
            Logger.getLogger(ExamController.class.getName()).log(Level.SEVERE, null, e);
        }

    }
    
    public void handleMark(ActionEvent event){
        int cnt = 0;
        for(var c: answers.values()){
            if(c.isCorrect() == true)
                cnt++;
        }
        
        MyAlert.getInstance().showMsg(String.format("Bạn làm đúng %d/%d", cnt, answers.size()));
    }
}
