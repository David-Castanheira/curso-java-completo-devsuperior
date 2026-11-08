package entities;

import java.util.Objects;

public class Course {
    private String name;
    private Integer numberOfStudents;

    User user;

    public Course(String name, User user) {
        this.name = name;
        this.numberOfStudents = 0;
        this.user = user;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getNumberOfStudents() {
        return numberOfStudents;
    }

    public void setNumberOfStudents(Integer numberOfStudents) {
        this.numberOfStudents = numberOfStudents;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(numberOfStudents, course.numberOfStudents);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numberOfStudents);
    }
}
