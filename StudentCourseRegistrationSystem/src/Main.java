import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.Scanner;


public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static HashSet<Course> courses = new HashSet<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = 0;

        do {
            showMenu();
            System.out.print( "Enter Your Choice : " );
            try {
                choice = Integer.parseInt( sc.nextLine());
            }catch(NumberFormatException ex){
                System.out.println("Please Enter Valid Number");
                continue;
            }

            handleChoice(choice);

        }while (choice !=6);

    }

    private static void handleChoice(int choice) {

        switch(choice){
            case 1 -> {
                addStudent();
            }
            case 2 -> {
                addCourse();
            }
            case 3 -> {
                enrollStudentInCourse();
            }
            case 4 -> {
                dropStudentFromCourse();
            }
            case 5 -> {
                viewStudentDetails();
            }
            case 6 -> System.out.println("Thank you For Using Student Course Registration System");

            default -> System.out.println("Invalid Choice Please Choose Correct Answer.");


        }

    }




    private static void addStudent() {
    try {
        System.out.print("Enter Student Id : ");
        Long studentId = Long.parseLong(sc.nextLine());
        System.out.print("Enter Student Name : ");
        String studentName = sc.nextLine();

        Student newStudent = new Student();

        try {
            newStudent.setId(studentId);
            newStudent.setName(studentName);
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
            return;
        }

        try {

            if (!students.isEmpty()) {
                students.forEach(student -> {
                    if (student.getId().equals(newStudent.getId())) {
                        throw new StudentIdAlreadyUsedException("This Student Id is Used");
                    }
                });
                students.add(newStudent);
                System.out.println("Student Saved");
            } else {
                students.add(newStudent);
                System.out.println("Student Saved");
            }
        } catch (StudentAlreadyExistException | StudentIdAlreadyUsedException exceptions) {
            System.out.println(exceptions.getMessage());
        }
    }catch (NumberFormatException exception){
        System.out.println("Please Enter Valid Number");
    }

    }

    private static void addCourse() {

        try {
            System.out.print("Enter Course id : ");
            Long courseId = Long.parseLong(sc.nextLine());
            System.out.print("Enter Course Name : ");
            String courseName = sc.nextLine();
            System.out.print("Enter Maximum Capacity of Course : ");
            int totalCapacity = Integer.parseInt(sc.nextLine());

            Course newCourse = new Course();
            try {
                newCourse.setCourseId(courseId);
                newCourse.setCourseName(courseName);
                newCourse.setTotalCapacity(totalCapacity);
            }catch (IllegalArgumentException ex){
                System.out.println(ex.getMessage());
                return;
            }


            try {
                if (!courses.isEmpty()) {

                    courses.forEach(course -> {
                        if (course.getCourseId().equals(newCourse.getCourseId())) {
                            throw new CourseIdAlreadyUsedException("This Course Id Already Used!");
                        }
                    });

                    courses.add(newCourse);
                    System.out.println("Course Added Successfully");
                } else {
                    courses.add(newCourse);
                    System.out.println("Course Added Successfully");
                }
            } catch (CourseAlreadyExistException | CourseIdAlreadyUsedException exception) {
                System.out.println(exception.getMessage());
            }
            courses.forEach(course -> {
                System.out.println(course.getCourseId() + " ->  " + course.getCourseName());
            });
        }catch (NumberFormatException exception){
            System.out.println("Use Valid Numbers");
        }

    }

    private static void enrollStudentInCourse() {
    try {
        System.out.print("Enter Student Id : ");
        long studentId = Long.parseLong(sc.nextLine());
        System.out.print("Enter Course Id : ");
        long courseId = Long.parseLong(sc.nextLine());

        var ref = new Object() {
            Student finded = null;
            Course findedCourse = null;
        };


        boolean isStudentExist = false;
        boolean isCourseExist = false;

        for (Student student1 : students) {
            if (student1.getId().equals(studentId)) {
                ref.finded = student1;
                isStudentExist = true;
            }
        }
        for (Course course : courses) {
            if (course.getCourseId().equals(courseId)) {
                ref.findedCourse = course;
                isCourseExist = true;
            }
        }

        try {
            if (!isStudentExist) {
                throw new StudentNotFoundException("Student is Not Exist With This Id");
            }
            if (!isCourseExist) {
                throw new CourseNotFoundException("Course Not Found By this Id");
            }

            if (ref.findedCourse.getStudents() != null &&
                    ref.findedCourse.getStudents().size()
                            >= ref.findedCourse.getTotalCapacity()) {

                throw new CourseCapacityFullException(
                        "Course Capacity is Full Now"
                );
            }

            if (ref.finded.getEnrolledCourses() != null) {
                if (ref.finded.getEnrolledCourses().contains(ref.findedCourse)) {
                    throw new StudentAlreadyExistException("Student Is Already Enrolled In This Course");
                }
            }


            HashSet<Course> enrolledCourses = new HashSet<>();
            if (ref.finded.getEnrolledCourses() == null) {
                enrolledCourses.add(ref.findedCourse);
            } else {
                enrolledCourses = ref.finded.getEnrolledCourses();
                enrolledCourses.add(ref.findedCourse);
            }


            ref.finded.setEnrolledCourses(enrolledCourses);

            System.out.println(ref.finded.getEnrolledCourses());


            HashSet<Student> courseStudents = new HashSet<>();
            if (ref.findedCourse.getStudents() == null) {
                ref.findedCourse.setStudents(new HashSet<>());
            }

            ref.findedCourse.getStudents().add(ref.finded);
            System.out.println("Student Enrolled Succesfully");

        } catch (StudentNotFoundException | CourseNotFoundException | CourseCapacityFullException |
                 StudentAlreadyExistException exception) {
            System.out.println(exception.getMessage());
        }


    }catch (NumberFormatException numberFormatException){
        System.out.println("Please Use Correct Number Format");
    }
    }

    private static void dropStudentFromCourse() {

        System.out.print("Enter Student Id : ");
        String studentId = sc.nextLine();
        System.out.print("Enter Course Id : ");
        String courseId = sc.nextLine();

        var ref = new Object() {
            Student finded = null;
            Course findedCourse = null;
        };

        try {
            long stdId = Long.parseLong(studentId);
            long crsId = Long.parseLong(courseId);

            for (Student student1 : students) {
                if (student1.getId().equals(stdId)) {
                    ref.finded = student1;

                }
            }
            for(Course course : courses){
                if(course.getCourseId().equals(crsId)){
                    ref.findedCourse = course;
                }
            }

            if (ref.finded == null) {
                System.out.println("Student Not Found");
                return;
            }

            if (ref.findedCourse == null) {
                System.out.println("Course Not Found");
                return;
            }

            if(ref.findedCourse.getStudents() == null || ref.finded.getEnrolledCourses() == null){
                System.out.println("Student is not enrolled in this course");
                return;
            }

            if(ref.finded.getEnrolledCourses().contains(ref.findedCourse) && ref.findedCourse.getStudents().contains(ref.finded)){
                ref.finded.getEnrolledCourses().remove(ref.findedCourse);
                ref.findedCourse.getStudents().remove(ref.finded);
                System.out.println("Course Removed SucessFulyy From Student");
            }


        }catch (NumberFormatException exception){
            System.out.println("Please Ender in Numbers ");
        }
    }


    private static void viewStudentDetails() {

        System.out.println("View Student Details");

        students.forEach(student -> {
            System.out.printf( "\tStudent id : %d  ||  Student Name : %s %n%n"  ,student.getId(), student.getName());
            System.out.print("\t ******* Enrolled Courses  *******   \n\n");
            System.out.printf("| %-12s | %-30s |%n", "Course ID", "Course Name");
            if(student.getEnrolledCourses() != null && !student.getEnrolledCourses().isEmpty() ) {
                student.getEnrolledCourses().forEach(course -> {
                    System.out.printf("| %10d | %-25s |%n", course.getCourseId(), course.getCourseName());
                });
            }else {
                System.out.println("Student id not enrolled in any class");
            }
        });

    }

    static void showMenu(){
        System.out.println("Welcome to BrightPath");
        System.out.println("1. Add Student");
        System.out.println("2. Add Course");
        System.out.println("3. Enroll Student in Course");
        System.out.println("4. Drop Student from Course");
        System.out.println("5. View Student Details");
        System.out.println("6. Exit");

    }


}
//   Student Class
class Student{

    private Long id;
    private String name;
    private HashSet<Course> enrolledCourses = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        if(id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Student ID must be greater than zero"
            );
        }

        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Student name cannot be blank"
            );
        }

        this.name = name.trim();
    }

    public HashSet<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(HashSet<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (!(o instanceof Student student)) return false;

        return Objects.equals(id, student.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

// Courses Class
class Course{

    private Long courseId;
    private String courseName;
    private int totalCapacity;
    private HashSet<Student> students = new HashSet<>();

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        if (courseId == null || courseId <= 0) {
            throw new IllegalArgumentException(
                    "Course ID must be greater than zero"
            );
        }

        this.courseId = courseId;

    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.isBlank()) {
            throw new IllegalArgumentException(
                    "Course name cannot be blank"
            );
        }

        this.courseName = courseName.trim();
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(int totalCapacity) {
        if(totalCapacity <= 0) {
            throw new IllegalArgumentException(
                    "Course capacity must be greater than zero"
            );
        }

        this.totalCapacity = totalCapacity;
    }

    public HashSet<Student> getStudents() {
        return students;
    }

    public void setStudents(HashSet<Student> students) {
        if (students.size() == totalCapacity) {
            System.out.println("This Course is full");
        } else {
            this.students = students;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course course)) return false;
        return Objects.equals(courseId, course.courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }
}

//Exceptions
class StudentAlreadyExistException extends RuntimeException {
    public StudentAlreadyExistException(String message) {
        super(message);
    }
}


class StudentIdAlreadyUsedException extends RuntimeException {
    public StudentIdAlreadyUsedException(String message) {
        super(message);
    }
}

class CourseAlreadyExistException extends RuntimeException {
    public CourseAlreadyExistException(String message) {
        super(message);
    }
}


class CourseIdAlreadyUsedException extends RuntimeException {
    public CourseIdAlreadyUsedException(String message) {
        super(message);
    }
}

class CourseCapacityFullException extends RuntimeException {
    public CourseCapacityFullException(String message) {
        super(message);
    }
}

class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(String message){
        super(message);
    }
}

class CourseNotFoundException extends RuntimeException {
    public CourseNotFoundException(String message){
        super(message);
    }
}