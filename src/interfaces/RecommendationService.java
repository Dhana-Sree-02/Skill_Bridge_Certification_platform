package interfaces;

import java.util.List;
import models.Course;
import models.Student;

public interface RecommendationService {

    List<Course> recommendCourses(
            Student student);
}