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
import com.htc.services.FlyweightFactory;
import com.htc.services.LevelServices;
import com.htc.services.question.CategoryQuestionServiceDecorator;
import com.htc.services.question.KeywordQuestionServiceDecorator;
import com.htc.services.question.LevelQuestionServiceDecorator;
import com.htc.services.question.QuestionServices;
import com.htc.services.question.filter.CategoryFilter;
import com.htc.services.question.filter.KeywordFilter;
import com.htc.services.question.filter.LevelFilter;
import com.htc.services.question.filter.QuestionFilterStrategy;
import com.htc.utils.MyAlert;
import com.htc.utils.MyConfigs;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableCell;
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
    @FXML private ComboBox<Category> cbSearchCates;
    @FXML private ComboBox<Level> cbLevels;
    @FXML private ComboBox<Level> cbSearchLevels;
    @FXML private VBox vboxChoices;
    @FXML private TextArea txtContent;
    @FXML private ToggleGroup toggleChoices;
    @FXML private TableView<Question> tbQuestions;
    @FXML private TextField txtSearch;
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            this.cbCates.setItems(FXCollections.observableList(FlyweightFactory.getData(MyConfigs.cateService, "categories")));
            this.cbSearchCates.setItems(FXCollections.observableList(FlyweightFactory.getData(MyConfigs.cateService, "categories")));
            this.cbLevels.setItems(FXCollections.observableList(FlyweightFactory.getData(MyConfigs.levelService, "levels")));
            this.cbSearchLevels.setItems(FXCollections.observableList(FlyweightFactory.getData(MyConfigs.levelService, "levels")));
            this.loadColumns();
            this.tbQuestions.setItems(FXCollections.observableList(FlyweightFactory.getData(MyConfigs.quesService, "questions")));
        } catch (SQLException ex) {
             System.err.println(ex.getMessage());
        }
        
        // Gắn listener cho tất cả các control, tất cả đều gọi cùng một hàm
        txtSearch.textProperty().addListener(p -> loadQuestion());
        cbSearchCates.getSelectionModel().selectedItemProperty().addListener(p -> loadQuestion());
        cbSearchLevels.getSelectionModel().selectedItemProperty().addListener(p -> loadQuestion());

        // Tải dữ liệu lần đầu
        loadQuestion();
        
//        this.txtSearch.textProperty().addListener(p -> {
//            BaseServices s = new KeywordQuestionServiceDecorator(MyConfigs.quesService, this.txtSeatch.getText());
//            try {
//                this.tbQuestions.setItems(FXCollections.observableList(s.list()));
//            } catch (SQLException ex) {
//                Logger.getLogger(QuestionsController.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//            }
//        });
//        
//        this.cbSearchCates.getSelectionModel().selectedItemProperty().addListener(p ->{
//            BaseServices s = new CategoryQuestionServiceDecorator(MyConfigs.quesService, this.cbSearchCates.getSelectionModel().getSelectedItem().getId());
//            try {
//                this.tbQuestions.setItems(FXCollections.observableList(s.list()));
//            } catch (SQLException ex) {
//                Logger.getLogger(QuestionsController.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//            }
//        });
//        
//        this.cbSearchLevels.getSelectionModel().selectedItemProperty().addListener(p ->{
//            BaseServices s = new LevelQuestionServiceDecorator(MyConfigs.quesService, this.cbSearchLevels.getSelectionModel().getSelectedItem().getId());
//            try {
//                this.tbQuestions.setItems(FXCollections.observableList(s.list()));
//            } catch (SQLException ex) {
//                Logger.getLogger(QuestionsController.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//            }
//        });
    }
    
    public void loadQuestion(){
        try{
            List<QuestionFilterStrategy> filters = new ArrayList<>();

            String keyword = this.txtSearch.getText();
            if(!keyword.equals(""))
                filters.add(new KeywordFilter(keyword));

            Category c = this.cbSearchCates.getSelectionModel().getSelectedItem();
            if(c != null)
                filters.add(new CategoryFilter(c.getId()));

            Level l = this.cbSearchLevels.getSelectionModel().getSelectedItem();
            if(l != null)
                filters.add(new LevelFilter(l.getId()));

            QuestionServices q = new QuestionServices(filters);
            this.tbQuestions.setItems(FXCollections.observableList(q.list()));
        }catch(SQLException ex) {
        // Xử lý ngoại lệ cũng được viết MỘT LẦN ở đây
            MyAlert.getInstance().showMsg("Lỗi tải dữ liệu: " + ex.getMessage(), Alert.AlertType.ERROR);
        }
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
            
            MyConfigs.uQService.addQuestion(b.build());
            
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
        
        TableColumn colAction = new TableColumn();
        colAction.setCellFactory(p -> {
            TableCell cell = new TableCell();
            
            Button b = new Button("Xóa");
            
            b.setOnAction(event ->{
                Optional<ButtonType> t = MyAlert.getInstance().showMsg("Xóa câu hỏi thì sẽ xóa luôn câu trả lời ok ?",
                    Alert.AlertType.INFORMATION);
                
                if(t.isPresent() && t.get().equals(ButtonType.OK)){
                    Question q = (Question) cell.getTableRow().getItem();
                    try {
                        if (MyConfigs.uQService.deleteQuestion(q.getId()) == true) {
                            this.tbQuestions.getItems().remove(q);
                            MyAlert.getInstance().showMsg("Xóa câu hỏi thành công!", Alert.AlertType.INFORMATION);
                        } else
                            MyAlert.getInstance().showMsg("Xóa câu hỏi thất bại!", Alert.AlertType.WARNING);
                    } catch (SQLException ex) {
                        MyAlert.getInstance().showMsg("Hệ thống bị lỗi, lý do: " + ex.getMessage(), Alert.AlertType.ERROR);
                    }
                }
            });
            cell.setGraphic(b);
            return cell;
        });
        
        this.tbQuestions.getColumns().addAll(colId, colContent, colAction);
    }
}
