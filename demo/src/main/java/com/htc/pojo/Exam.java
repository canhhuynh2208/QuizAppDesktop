/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.htc.pojo;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author admin
 */
public class Exam {
    private int id;
    private String title;
    private LocalDate createDate;
    private List<Question> questions;

    public Exam(int id, String title, LocalDate createDate, List<Question> questions) {
        this.id = id;
        this.title = title;
        this.createDate = createDate;
        this.questions = questions;
    }

    public Exam(List<Question> questions) {
        this.title = String.format("Exam-%s", LocalDate.now().toString());
        this.createDate = LocalDate.now();
        this.questions = questions;
    }

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * @param title the title to set
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * @return the createDate
     */
    public LocalDate getCreateDate() {
        return createDate;
    }

    /**
     * @param createDate the createDate to set
     */
    public void setCreateDate(LocalDate createDate) {
        this.createDate = createDate;
    }

    /**
     * @return the questions
     */
    public List<Question> getQuestions() {
        return questions;
    }

    /**
     * @param questions the questions to set
     */
    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }
    
    
}
