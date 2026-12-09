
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
    private ArrayList<Quiz> quizzes;
    private double averageScore;    
    
    //constructor
    public Student(String name) {
        this.name = name;
        averageScore = 0;
        quizzes = null;
    }

    //behaviours

    public String getName() {
        return name;
    }

    public Quiz getQuiz(int i) {
        return quizzes.get(i);
    }

    public double getAverageScore() {
        
        return averageScore;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addQuiz(Quiz q) {
        this.quizzes.add(q);
    }

    public void setAverageScore(double averageScore) {
        this.averageScore = averageScore;
    }
    
}
