/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.htc.services.exam;
import com.htc.pojo.Question;
import com.htc.services.question.BaseQuestionServices;
import com.htc.services.question.LevelQuestionServiceDecorator;
import com.htc.services.question.LimitQuestionServiceDecorator;
import com.htc.utils.MyConfigs;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author admin
 */
public class FixedStrategy extends ExamStrategy{
    
    
    public List<Question> getQuestions() throws SQLException{
        List<Question> questions = new ArrayList<>();
        
        for(int i = 0; i < MyConfigs.RATES.length; i++){
            BaseQuestionServices s = new LimitQuestionServiceDecorator(
                    new LevelQuestionServiceDecorator(MyConfigs.quesService, i + 1),
                    (int)(MyConfigs.RATES[i] * MyConfigs.NUM_QUES));
            questions.addAll(s.list());
        }
        
        return questions;
    }
}
