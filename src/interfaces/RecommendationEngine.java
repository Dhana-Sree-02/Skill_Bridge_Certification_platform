package interfaces;

import java.util.List;
import models.Course;
import models.Student;

public interface RecommendationEngine {

    List<Course> recommendCourses(Student student);

    void displayRecommendations(Student student);
}