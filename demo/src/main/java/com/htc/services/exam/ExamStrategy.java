/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.htc.services.exam;
import com.htc.pojo.Exam;
import com.htc.pojo.Question;
import com.htc.utils.MyConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.sql.SQLException;

/**
 *
 * @author admin
 */
public abstract class ExamStrategy {
    public abstract List<Question> getQuestions() throws SQLException;
    
    public void saveExam(List<Question> questions) throws SQLException{
        Connection conn = MyConnector.getInstance().connect();
        conn.setAutoCommit(false);
        Exam ex = new Exam(questions);
        
        PreparedStatement stm = conn.prepareCall("insert into exam(title, created_date) values(?,?)");
        stm.setString(1, ex.getTitle());
        stm.setString(2, ex.getCreateDate().toString());
        
        if(stm.executeUpdate() > 0){
            int exId = -1;
            
        }
    } 
}
