/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.htc.services.question;

import java.util.List;

/**
 *
 * @author admin
 */
public class LevelQuestionServiceDecorator extends QuestionDecorator{
    private int idLevel;

    public LevelQuestionServiceDecorator(BaseQuestionServices decorator, int idLevel) {
        super(decorator);
        this.idLevel = idLevel;
    }

    @Override
    public String getSQL(List<Object> params) {
        String sql = this.decorator.getSQL(params) + " and level_id=?";
        params.add(idLevel);
        return sql;
    }
    
    
}
