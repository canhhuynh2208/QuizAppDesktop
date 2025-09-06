/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.htc.services.question.filter;

import java.util.List;

/**
 *
 * @author Admin
 */
public interface QuestionFilterStrategy {
    String apply(String sql, List<Object> params);
}
