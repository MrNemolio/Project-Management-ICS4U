/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package panprojectmanagementproject;
import java.util.ArrayList;
/*
Phoenix, Naman, Aikam
Student class
*/
/**
 *
 * @author phoenixcudney
 */
public class Student {
    //attributes
    private String name;
    private ArrayList<Quiz> Quizzes;
    private double averageScore;
    private int lessonsCompleted;
    
    
    //constructor
    public Student(String name) {
        this.name = name;
    }
    
    
    
    //behaviours

    public String getName() {
        return name;
    }

    public Quiz getQuiz(int i) {
        return Quizzes.get(i);
    }

    public double getAverageScore() {
        return averageScore;
    }

    public int getLessonsCompleted() {
        return lessonsCompleted;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addQuiz(Quiz q) {
        this.Quizzes.add(q);
    }

    public void setAverageScore(double averageScore) {
        this.averageScore = averageScore;
    }

    public void addLessonsCompleted(int lessonsCompleted) {
        this.lessonsCompleted = lessonsCompleted;
    }
    
    
    
    
}
