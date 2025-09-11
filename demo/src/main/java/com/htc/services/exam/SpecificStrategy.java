/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.htc.services.exam;
import com.htc.services.question.BaseQuestionServices;
import com.htc.services.question.LimitQuestionServiceDecorator;
import com.htc.utils.MyConfigs;
import java.sql.SQLException;
import java.util.List;
import com.htc.pojo.Question;

/**
 *
 * @author admin
 */
public class SpecificStrategy extends ExamStrategy{
    private int num;
    
    public SpecificStrategy(int num){
        this.num = num;
    }
    
    
    
    public List<Question> getQuestions() throws SQLException{
        BaseQuestionServices s = new LimitQuestionServiceDecorator(MyConfigs.quesService, this.num);
        return s.list();
    }
}
