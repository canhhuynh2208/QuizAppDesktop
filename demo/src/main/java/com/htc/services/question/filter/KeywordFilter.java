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
public class KeywordFilter implements QuestionFilterStrategy {
    private String kw;

    public KeywordFilter(String kw) {
        this.kw = kw;
    }
    
    
    @Override
    public String apply(String sql, List<Object> params) {
        params.add("%" + kw + "%");
        return sql + " and content like ?";
    }
    
}
