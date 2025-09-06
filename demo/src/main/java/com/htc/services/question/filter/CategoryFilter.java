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
public class CategoryFilter implements QuestionFilterStrategy{
    private int idCate;

    public CategoryFilter(int idCate) {
        this.idCate = idCate;
    }
    
    
    
    @Override
    public String apply(String sql, List<Object> params) {
        params.add(this.idCate);
        return sql + " and category_id=?";
    }
    
}
