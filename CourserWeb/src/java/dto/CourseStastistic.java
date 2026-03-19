package dto;

public class CourseStastistic {
    private String courseName;
    private int totalRegistrations;

    public CourseStastistic(String courseName, int totalRegistrations) {
        this.courseName = courseName;
        this.totalRegistrations = totalRegistrations;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getTotalRegistrations() {
        return totalRegistrations;
    }

    public void setTotalRegistrations(int totalRegistrations) {
        this.totalRegistrations = totalRegistrations;
    }
}
