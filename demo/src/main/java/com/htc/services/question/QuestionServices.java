/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.htc.services.question;

import com.htc.pojo.Level;
import com.htc.pojo.Question;
import com.htc.services.BaseServices;
import com.htc.services.question.filter.QuestionFilterStrategy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 */
public class QuestionServices extends BaseQuestionServices{
    private List<QuestionFilterStrategy> filters;

    public QuestionServices() {
        this.filters = new ArrayList<>();
    }

    public QuestionServices(List<QuestionFilterStrategy> filters) {
        this.filters = filters;
    }
    
    
    
    @Override
    public String getSQL(List<Object> params) {
        String baseSQL = "select * from question where 1=1";
        
        for(QuestionFilterStrategy q : filters)
            baseSQL = q.apply(baseSQL, params);
        
        return baseSQL;
    }

    
    
}
