/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.htc.demo;
import com.htc.services.question.UpdateQuestionServices;
import com.htc.pojo.Level;
import com.htc.pojo.Category;
import com.htc.pojo.Choice;
import com.htc.pojo.Question;
import com.htc.services.BaseServices;
import com.htc.services.CategoryServices;
import com.htc.services.LevelServices;
import com.htc.services.question.KeywordQuestionServiceDecorator;
import com.htc.services.question.QuestionServices;
import com.htc.utils.MyAlert;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


/**
 * FXML Controller class
 *
 * @author admin
 */
public class QuestionsController implements Initializable {
    @FXML private ComboBox<Category> cbCates;
    @FXML private ComboBox<Level> cbLevels;
    @FXML private VBox vboxChoices;
    @FXML private TextArea txtContent;
    @FXML private ToggleGroup toggleChoices;
    @FXML private TableView<Question> tbQuestions;
    @FXML private TextField txtSeatch;
    
    
    private final static BaseServices cateService = new CategoryServices();
    private final static BaseServices levelService = new LevelServices();
    private final static BaseServices quesService = new QuestionServices();
    private final static UpdateQuestionServices uQService = new UpdateQuestionServices();
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            this.cbCates.setItems(FXCollections.observableList(cateService.list()));
            this.cbLevels.setItems(FXCollections.observableList(levelService.list()));
            this.loadColumns();
            this.tbQuestions.setItems(FXCollections.observableList(quesService.list()));
        } catch (SQLException ex) {
             System.err.println(ex.getMessage());
        }
        
        this.txtSeatch.textProperty().addListener(p -> {
            BaseServices s = new KeywordQuestionServiceDecorator(this.txtSeatch.getText());
            try {
                this.tbQuestions.setItems(FXCollections.observableList(s.list()));
            } catch (SQLException ex) {
                Logger.getLogger(QuestionsController.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }

        });
    }
    
    public void addChoice(ActionEvent event){
        HBox h = new HBox();
        h.getStyleClass().add("Main");
        
        RadioButton rdo = new RadioButton();
        rdo.setToggleGroup(toggleChoices);
        rdo.getStyleClass().add("custom-radio-button");
        TextField txt = new TextField();
        txt.getStyleClass().add("Input");
        txt.setPromptText("Nội dung lựa chọn.");
        h.getChildren().addAll(rdo, txt);
        this.vboxChoices.getChildren().add(h);
   }
    
    public void handleAddQuestion(ActionEvent event){
        try {
            Question.Builder b = new Question.Builder(this.txtContent.getText(),
                    this.cbCates.getSelectionModel().getSelectedItem(),
                    this.cbLevels.getSelectionModel().getSelectedItem());
            for (var c: this.vboxChoices.getChildren()) {
                HBox h = (HBox) c;
                
                b.addChoice(new Choice(((TextField)h.getChildren().get(1)).getText(),
                            ((RadioButton)h.getChildren().get(0)).isSelected()));
            }
            
            uQService.addQuestion(b.build());
            
            MyAlert.getInstance().showMsg("Thêm câu hỏi thành công!");
        } catch (SQLException ex) {
            MyAlert.getInstance().showMsg("Thêm câu hỏi thất bị, lý do: " + ex.getMessage(), Alert.AlertType.ERROR);
        } catch (Exception ex) {
            MyAlert.getInstance().showMsg("Dữ liệu bị lỗi!", Alert.AlertType.ERROR);
        }
    }
    
    public void loadColumns(){
        TableColumn colId = new TableColumn("Id");
        colId.setCellValueFactory(new PropertyValueFactory("id"));
        colId.setPrefWidth(100);
        
        TableColumn colContent = new TableColumn("Nội dung câu hỏi");
        colContent.setCellValueFactory(new PropertyValueFactory("content"));
        colContent.setPrefWidth(300);
        
        this.tbQuestions.getColumns().addAll(colId, colContent);
    }
}
