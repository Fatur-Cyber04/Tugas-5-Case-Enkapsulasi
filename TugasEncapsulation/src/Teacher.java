public class Teacher extends Person {
    private int numCourses;
    private String[] courses;
    private static final int MAX_COURSES = 5; 

    public Teacher(String name, String address) {
        super(name, address);
        numCourses = 0;
        courses = new String[MAX_COURSES];
    }

    public boolean addCourse(String course) {
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                return false; 
            }
        }
        if (numCourses < MAX_COURSES) {
            courses[numCourses] = course;
            numCourses++;
            return true;
        }
        return false;
    }

    public boolean removeCourse(String course) {
        int foundIndex = -1;
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex == -1) {
            return false; 
        } else {
            
            for (int i = foundIndex; i < numCourses - 1; i++) {
                courses[i] = courses[i + 1];
            }
            courses[numCourses - 1] = null;
            numCourses--;
            return true;
        }
    }

    @Override
    public String toString() {
        return "Teacher: " + super.toString();
    }
}