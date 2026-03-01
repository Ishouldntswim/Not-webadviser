package core;

import java.util.List;
/*
 * Pseudocode:
 *Call the service to get all courses.
 *Return that list.
 */

public class CourseController {

    private CourseService courseService = new CourseService();

    public List<Course> viewCourses() {


        return courseService.getAllCourses();
    }
}