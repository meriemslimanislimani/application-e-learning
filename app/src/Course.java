public class Course {
    private String title;
    private String description;
    private String teacher;

    public Course(String title, String description, String teacher) {
        this.title = title;
        this.description = description;
        this.teacher = teacher;
    }

    public String getTitle()       { return title; }
    public String getDescription() { return description; }
    public String getTeacher()     { return teacher; }

    @Override
    public String toString() {
        return title + " — " + teacher;
    }
}
