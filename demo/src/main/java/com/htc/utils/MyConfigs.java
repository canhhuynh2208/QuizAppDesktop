/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.htc.utils;

import com.htc.services.BaseServices;
import com.htc.services.CategoryServices;
import com.htc.services.LevelServices;
import com.htc.services.question.BaseQuestionServices;
import com.htc.services.question.QuestionServices;
import com.htc.services.question.UpdateQuestionServices;

/**
 *
 * @author admin
 */
public class MyConfigs {

    public static final BaseServices cateService = new CategoryServices();
    public static final BaseQuestionServices quesService = new QuestionServices();
    public static final BaseServices levelService = new LevelServices();
    public static final UpdateQuestionServices uQService = new UpdateQuestionServices();
    
    public static final int NUM_QUES = 10;
    public static final double[] RATES = {0.4, 0.4, 0.2};
}
