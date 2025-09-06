/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.htc.services.question.filter;

import java.util.List;

/**
 *
 * @author Admin
 */
public class LevelFilter implements QuestionFilterStrategy {
    private int idLevel;

    public LevelFilter(int idLevel) {
        this.idLevel = idLevel;
    }
     
    
    @Override
    public String apply(String sql, List<Object> params) {
        params.add(this.idLevel);
        return sql + " and level_id=?";
    }

    
}
