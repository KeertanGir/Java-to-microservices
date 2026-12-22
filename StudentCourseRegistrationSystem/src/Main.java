import java.util.*;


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
//                System.out.println("Add Student");
                addStudent();
            }
            case 2 -> {
//                System.out.println("Add Course");
                addCourse();
            }
            case 3 -> {
//                System.out.println("Enroll Student in Course");
                enrollStudentInCourse();
            }
            case 4 -> {
//                System.out.println("Drop Student from Course");
                dropStudentFromCourse();
            }
            case 5 -> {
//                System.out.println("View Student Details");
                viewStudentDetails();
            }
            case 6 -> System.out.println("Thank you For Using Student Course Registration System");

            default -> System.out.println("Invalid Choice Please Choose Correct Answer.");


        }

    }




    private static void addStudent() {

        System.out.print("Enter Student Id : ");
        Long studentId = sc.nextLong();
        sc.nextLine();
        System.out.print("Enter Student Name : ");
        String studentName = sc.nextLine();

        Student newStudent = new Student();

        try {
            newStudent.setId(studentId);
            newStudent.setName(studentName);
        }catch (NumberFormatException ex){
            System.out.println("Enter Valid Number");
        }

        try {

            if (!students.isEmpty()) {
                students.forEach(student -> {
                    if(student.getId().equals(newStudent.getId())){
                        throw new StudentIdAlreadyUsedException("This Student Id is Used");
                    }
                });
                students.add(newStudent);
                System.out.println("Student Saved");
            }else {
                students.add(newStudent);
                System.out.println("Student Saved");
            }
        }catch (StudentAlreadyExistException | StudentIdAlreadyUsedException exceptions  ){
            System.out.println(exceptions.getMessage());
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

                newCourse.setCourseId(courseId);
                newCourse.setCourseName(courseName);
                newCourse.setTotalCapacity(totalCapacity);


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

        System.out.print("Enter Student Id : ");
        long studentId = sc.nextLong();
        System.out.print("Enter Course Id : ");
        long courseId = sc.nextLong();

        var ref = new Object() {
            Student finded = null;
            Course findedCourse = null;
        };

//        int stdIdx = 0 ;

        boolean isStudentExist = false;
        boolean isCourseExist = false;

        for (Student student1 : students) {
            if (student1.getId().equals(studentId)) {
                ref.finded = student1;
                isStudentExist = true;
            }
        }
        for(Course course : courses){
            if(course.getCourseId().equals(courseId)){
                ref.findedCourse = course;
                isCourseExist = true;
            }
        }

        try {
            if(!isStudentExist){
                throw new StudentNotFoundException("Student is Not Exist With This Id");
            }
            if(!isCourseExist){
                throw new CourseNotFoundException("Course Not Found By this Id");
            }

//            courses.forEach(course -> {
//                if(course.getStudents() != null) {
//                    if (course.getTotalCapacity() == course.getStudents().size()) {
//                        throw new CourseCapacityFullException("Course Capacity is Full Now");
//                    }
//                }
//            });

//            if(ref.findedCourse.getStudents() != null) {
//                if (ref.findedCourse.getTotalCapacity() == ref.findedCourse.getStudents().size()) {
//                    throw new CourseCapacityFullException("Course Capacity is Full Now");
//                }
//            }

            if(ref.findedCourse.getStudents() != null &&
                    ref.findedCourse.getStudents().size()
                            >= ref.findedCourse.getTotalCapacity()) {

                throw new CourseCapacityFullException(
                        "Course Capacity is Full Now"
                );
            }

//            students.forEach(student -> {
//                if(student.getEnrolledCourses() != null && student.getId().equals(studentId) ) {
//                    student.getEnrolledCourses().forEach(course -> {
//                        if (course.getCourseId().equals(courseId)) {
//                            throw new StudentAlreadyExistException("Student Is Already Enrolled In This Course");
//                        }
//                    });
//                }
//            });

            if(ref.finded.getEnrolledCourses() != null) {
                if (ref.finded.getEnrolledCourses().contains(ref.findedCourse)) {
                    throw new StudentAlreadyExistException("Student Is Already Enrolled In This Course");
                }
            }



//            System.out.println(ref.finded.getId());

            HashSet<Course> enrolledCourses = new HashSet<>();
            if(ref.finded.getEnrolledCourses() == null){
                enrolledCourses.add(ref.findedCourse);
            }else {
                enrolledCourses = ref.finded.getEnrolledCourses();
                enrolledCourses.add(ref.findedCourse);
            }


            ref.finded.setEnrolledCourses(enrolledCourses);

            System.out.println(ref.finded.getEnrolledCourses());


            HashSet<Student> courseStudents = new HashSet<>();
            if(ref.findedCourse.getStudents() == null) {
                ref.findedCourse.setStudents(new HashSet<>());
            }

            ref.findedCourse.getStudents().add(ref.finded);
//            courses.forEach(course -> {
//
//                if(course.getStudents() == null){
//                    courseStudents.add(ref.finded);
//                }else{
//                    courseStudents = course.getStudents();
//                    courseStudents.add(ref.finded);
//                }
//
//                course.setStudents(courseStudents);
//            });

            System.out.println("Student Enrolled Succesfully");

        }catch (StudentNotFoundException | CourseNotFoundException | CourseCapacityFullException | StudentAlreadyExistException  exception){
            System.out.println(exception.getMessage());
        }




    }

    private static void dropStudentFromCourse() {

        System.out.print("Enter Student Id : ");
        sc.nextLine();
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
    private HashSet<Course> enrolledCourses;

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

    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Student student = (Student) o;

        return Objects.equals(id, student.id)
                && Objects.equals(name, student.name)
                && Objects.equals(enrolledCourses, student.enrolledCourses);
    }

    public int hashCode() {
        return Objects.hash(id);
    }
}

// Courses Class
class Course{

    private Long courseId;
    private String courseName;
    private int totalCapacity;
    private HashSet<Student> students;

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(int totalCapacity) {
        this.totalCapacity = totalCapacity;
    }

    public HashSet<Student> getStudents() {
        return students;
    }

    public void setStudents(HashSet<Student> students) {
        if(students.size() == totalCapacity ){
            System.out.println("This Course is full");
        }else {
            this.students = students;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return totalCapacity == course.totalCapacity && Objects.equals(courseId, course.courseId) && Objects.equals(courseName, course.courseName) && Objects.equals(students, course.students);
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