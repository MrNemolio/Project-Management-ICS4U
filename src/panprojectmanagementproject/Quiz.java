/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
Phoenix, Naman, Aikam
Quiz class
Dec 8, 2026
*/
package panprojectmanagementproject;

import java.util.Arrays;
import java.util.Objects;

/**
 *
 * @author phoenixcudney
 */
public class Quiz {
    //private attributes
    private static String question[];
    private String answer[];
    private String userAnswer[];
    private int correctAnswers;
    private int incorrectAnswers;
    private double percentScore;
    
    //constructor
    /**
     * creates a new quiz object
     * sets correct and incorrect answer counters = 0
     */
    public Quiz() {
        this.correctAnswers = 0;
        this.incorrectAnswers = 0;
        this.percentScore = 0;
    }

    
    //Behaviours
    
    public String[] getAnswer(int r, int c) {
        return answer;
    }

    public String getUserAnswer(int i) {
        return userAnswer[i];
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getIncorrectAnswers() {
        return incorrectAnswers;
    }
    
       
    /**
     * getter for question
     * @param i the index for the question array
     * @return the element in the array, the question as a string
     */
    public String getQuestion(int i) {
        return question[i];
    }

    public static void setQuestion(String[] question) {
        Quiz.question = question;
    }

    public void setAnswer(String[] answer) {
        this.answer = answer;
    }

    public void setUserAnswer(String userAnswer, int i) {
        this.userAnswer[i] = userAnswer;
    }

    public void setCorrectAnswers(int correctAnswers) {
        this.correctAnswers = correctAnswers;
    }

    public void setIncorrectAnswers(int incorrectAnswers) {
        this.incorrectAnswers = incorrectAnswers;
    }

    
   public Quiz clone(){
       Quiz newQuiz = new Quiz();
       newQuiz.setAnswer(answer);
       newQuiz.setCorrectAnswers(correctAnswers);
       newQuiz.setIncorrectAnswers(incorrectAnswers);
       for (int i = 0; i < question.length; i++) {
           newQuiz.setUserAnswer(getUserAnswer(i), i);
       }
       return newQuiz;
   }
    

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Quiz other = (Quiz) obj;
        if (!Objects.equals(this.userAnswer, other.userAnswer)) {
            return false;
        }
        return Arrays.deepEquals(this.answer, other.answer);
    }

    
    
    
    
    public String toString() {
        return "Quiz{" + "answer=" + answer + ", userAnswer=" + userAnswer + ", correctAnswers=" + correctAnswers + ", incorrectAnswers=" + incorrectAnswers + '}';
    }
    
    
    
    
    
}
