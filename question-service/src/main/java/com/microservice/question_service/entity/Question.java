package com.microservice.question_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "question") 
public class Question {

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;

	    @Column(name = "category")
	    private String category;

	    @Column(name = "diffcultylevel")   // ✅ matches DB spelling
	    private String diffcultylevel;

	    @Column(name = "option1")
	    private String option1;

	    @Column(name = "option2")
	    private String option2;

	    @Column(name = "option3")
	    private String option3;

	    @Column(name = "option4")
	    private String option4;

	    @Column(name = "question_title")
	    private String questionTitle;

	    @Column(name = "right_answer")
	    private String rightAnswer;
	    
	    

		public Question() {
			super();
			// TODO Auto-generated constructor stub
		}

		public Question(Integer id, String category, String diffcultylevel, String option1, String option2,
				String option3, String option4, String questionTitle, String rightAnswer) {
			super();
			this.id = id;
			this.category = category;
			this.diffcultylevel = diffcultylevel;
			this.option1 = option1;
			this.option2 = option2;
			this.option3 = option3;
			this.option4 = option4;
			this.questionTitle = questionTitle;
			this.rightAnswer = rightAnswer;
		}

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getCategory() {
			return category;
		}

		public void setCategory(String category) {
			this.category = category;
		}

		public String getDiffcultylevel() {
			return diffcultylevel;
		}

		public void setDiffcultylevel(String diffcultylevel) {
			this.diffcultylevel = diffcultylevel;
		}

		public String getOption1() {
			return option1;
		}

		public void setOption1(String option1) {
			this.option1 = option1;
		}

		public String getOption2() {
			return option2;
		}

		public void setOption2(String option2) {
			this.option2 = option2;
		}

		public String getOption3() {
			return option3;
		}

		public void setOption3(String option3) {
			this.option3 = option3;
		}

		public String getOption4() {
			return option4;
		}

		public void setOption4(String option4) {
			this.option4 = option4;
		}

		public String getQuestionTitle() {
			return questionTitle;
		}

		public void setQuestionTitle(String questionTitle) {
			this.questionTitle = questionTitle;
		}

		public String getRightAnswer() {
			return rightAnswer;
		}

		public void setRightAnswer(String rightAnswer) {
			this.rightAnswer = rightAnswer;
		}

		@Override
		public String toString() {
			return "Question [id=" + id + ", category=" + category + ", diffcultylevel=" + diffcultylevel + ", option1="
					+ option1 + ", option2=" + option2 + ", option3=" + option3 + ", option4=" + option4
					+ ", questionTitle=" + questionTitle + ", rightAnswer=" + rightAnswer + "]";
		}
	    
	    

}
