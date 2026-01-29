import java.util.Scanner;
import java.util.Random;

public class stepTracker {
    //GLOBAL VARIABLES
    
    int steps = 0;
    int days = 0;
    int activDays = 0;
    boolean isActive = false;
    double average = 0;
    
    //CONSTRUCTORS
    
    public stepTracker(int steps) {
        if (steps>=10000) {
            isActive = true;
        }
        else {
            isActive = false;
        }
        this.steps = steps;
    }
    public stepTracker() {
        isActive = false;
        steps = 0;
    }
    
    //METHODS
    
    public int activeDays() {
        if (steps>=10000) {
            activDays++;
            days++;
        }
        else  {
            days++;
        }
    }
    
    public double averageSteps() {
        if (days>0) {
            average = steps/days;
            return average;
        }
        else {
            return average;
        }
    }
    
    public void addDailySteps(int newSteps) {
        steps = steps + newSteps;
        activeDays();
    }
    
    
    
}