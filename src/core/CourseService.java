package core;

import java.util.ArrayList;
import java.util.List;
/*
 * Pseudocode:
 *Create a list to hold courses.
 *Add some sample courses to the list.
 *Return the list.
 */
public class CourseService {

    public List<Course> getAllCourses() {



        List<Course> courses = new ArrayList<>();

        courses.add(new Course(1L, "Math 101", "Dr. Smith"));
        courses.add(new Course(2L, "CS 201", "Prof. Lee"));

        return courses;
    }
}