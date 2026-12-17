package ru.eclipsenetworks.model;

import jakarta.persistence.*;

@Entity @Table(name="scenarios")
public class Scenario {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,length=140) private String title;
    @Column(nullable=false,length=60) private String category;
    @Column(nullable=false,columnDefinition="text") private String description;
    @Column(name="question_text",nullable=false,columnDefinition="text") private String questionText;
    @Column(name="option_a",nullable=false,length=300) private String optionA;
    @Column(name="option_b",nullable=false,length=300) private String optionB;
    @Column(name="option_c",nullable=false,length=300) private String optionC;
    @Column(name="correct_option",nullable=false,length=1) private String correctOption;
    @Column(name="explanation",nullable=false,columnDefinition="text") private String explanation;
    public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;} public String getCategory(){return category;} public void setCategory(String v){category=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;} public String getQuestionText(){return questionText;} public void setQuestionText(String v){questionText=v;}
    public String getOptionA(){return optionA;} public void setOptionA(String v){optionA=v;} public String getOptionB(){return optionB;} public void setOptionB(String v){optionB=v;} public String getOptionC(){return optionC;} public void setOptionC(String v){optionC=v;}
    public String getCorrectOption(){return correctOption;} public void setCorrectOption(String v){correctOption=v;} public String getExplanation(){return explanation;} public void setExplanation(String v){explanation=v;}
}
