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
public class CategoryQuestionServiceDecorator extends QuestionDecorator{
    private int idCate;
    public CategoryQuestionServiceDecorator(BaseQuestionServices decorator, int idCate) {
        super(decorator);
        this.idCate = idCate;
    }
    
    @Override
    public String getSQL(List<Object> params) {
        String sql = this.decorator.getSQL(params) + " and category_id=?";
        params.add(this.idCate);
        return sql;
    }
    
}
