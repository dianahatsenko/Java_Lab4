package ua.onlinecourses;

import ua.onlinecourses.model.*;
import ua.onlinecourses.repository.GenericRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.logging.Level;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        demonstrateStudentRepository();
        demonstrateCourseRepository();
        demonstrateInstructorRepository();
        demonstrateModuleRepository();
    }

    private static void demonstrateStudentRepository() {

        GenericRepository<Student> studentRepo = new GenericRepository<>(
                Student::email,
                "Student"
        );


        Student student1 = new Student("Yuriy", "Vasuluk", "yuriy.vasuluk@chnu.edu.ua", LocalDate.of(2023, 9, 1));
        Student student2 = new Student("Alice", "Rotar", "alice.rotar@chnu.edu.ua", LocalDate.of(2023, 9, 1));
        Student student3 = new Student("Mariya", "Shevchuk", "mariya.shevchuk@chnu.edu.ua", LocalDate.of(2024, 1, 15));

        logger.log(Level.INFO, "Adding students...");
        studentRepo.add(student1);
        studentRepo.add(student2);
        studentRepo.add(student3);

        logger.log(Level.INFO, "Total students: {0}", studentRepo.size());

        logger.log(Level.INFO, "\nSearching for student...");
        Optional<Student> foundStudent = studentRepo.findByIdentity("alice.rotar@chnu.edu.ua");
        if (foundStudent.isPresent()) {
            Student s = foundStudent.get();
            logger.log(Level.INFO, "Found: {0} {1}", new Object[]{s.firstName(), s.lastName()});
        }


        logger.log(Level.INFO, "\nTrying to add duplicate...");
        Student duplicateStudent = new Student("Alice", "Rotar", "alice.rotar@chnu.edu.ua", LocalDate.of(2024, 2, 1));
        boolean added = studentRepo.add(duplicateStudent);
        logger.log(Level.INFO, "Duplicate add result: {0}", added);


        logger.log(Level.INFO, "\nAll students:");
        List<Student> allStudents = studentRepo.getAll();
        allStudents.forEach(s ->
                logger.log(Level.INFO, "- {0}", s.getFullName())
        );

        logger.log(Level.INFO, "\nRemoving student...");
        studentRepo.removeByIdentity("mariya.shevchuk@chnu.edu.ua");
        logger.log(Level.INFO, "Total students after removal: {0}", studentRepo.size());
    }

    private static void demonstrateCourseRepository() {


        GenericRepository<Course> courseRepo = new GenericRepository<>(
                Course::getFullName,
                "Course"
        );

        Course course1 = new Course("Java Programming", "Learning Java", 5, LocalDate.of(2025, 3, 1));
        Course course2 = new Course("Data Structures", "Advanced algorithms", 4, LocalDate.of(2025, 4, 15));
        Course course3 = new Course("Databases", "SQL and NoSQL", 3, LocalDate.of(2025, 5, 10));

        courseRepo.add(course1);
        courseRepo.add(course2);
        courseRepo.add(course3);

        logger.log(Level.INFO, "Total courses: {0}", courseRepo.size());

        Optional<Course> foundCourse = courseRepo.findByIdentity(course1.getFullName());
        if (foundCourse.isPresent()) {
            Course c = foundCourse.get();
            logger.log(Level.INFO, "Found course: {0} ({1} credits)",
                    new Object[]{c.title(), c.credits()});
        }

        Course duplicateCourse = new Course("Java Programming", "Learning Java", 5, LocalDate.of(2025, 3, 1));
        boolean added = courseRepo.add(duplicateCourse);
        logger.log(Level.INFO, "Duplicate course add result: {0}", added);

        boolean contains = courseRepo.containsIdentity(course2.getFullName());
        logger.log(Level.INFO, "Contains Data Structures course: {0}", contains);
    }

    private static void demonstrateInstructorRepository() {


        GenericRepository<Instructor> instructorRepo = new GenericRepository<>(
                Instructor::getFullName,
                "Instructor"
        );

        Instructor instructor1 = new Instructor("Haluna", "Melnuk", 15);
        Instructor instructor2 = new Instructor("Vasyl", "Kosovan", 20);
        Instructor instructor3 = new Instructor("Mukola", "Filipchuk", 10);

        instructorRepo.add(instructor1);
        instructorRepo.add(instructor2);
        instructorRepo.add(instructor3);

        logger.log(Level.INFO, "Total instructors: {0}", instructorRepo.size());

        List<Instructor> allInstructors = instructorRepo.getAll();
        logger.log(Level.INFO, "All instructors:");
        allInstructors.forEach(i ->
                logger.log(Level.INFO, "- {0} (Expertise: {1} years)",
                        new Object[]{i.getFullName(), i.expertise()})
        );

        instructorRepo.remove(instructor3);
        logger.log(Level.INFO, "Total instructors after removal: {0}", instructorRepo.size());

        instructorRepo.clear();
        logger.log(Level.INFO, "Repository cleared. Empty: {0}", instructorRepo.isEmpty());
    }

    private static void demonstrateModuleRepository() {

        GenericRepository<myModule> moduleRepo = new GenericRepository<>(
                myModule::getFullName,
                "Module"
        );

        myModule module1 = new myModule("Introduction", "Basic concepts of programming");
        myModule module2 = new myModule("Advanced Topics", "Deep dive into algorithms");
        myModule module3 = new myModule("Final Project", "Capstone project work");

        moduleRepo.add(module1);
        moduleRepo.add(module2);
        moduleRepo.add(module3);

        logger.log(Level.INFO, "Total modules: {0}", moduleRepo.size());

        Optional<myModule> notFound = moduleRepo.findByIdentity("Test");
        logger.log(Level.INFO, "Search for non-existent module: {0}",
                notFound.isPresent() ? "found" : "not found");

        boolean nullAdded = moduleRepo.add(null);
        logger.log(Level.INFO, "Null add result: {0}", nullAdded);

        boolean nullRemoved = moduleRepo.removeByIdentity(null);
        logger.log(Level.INFO, "Null identity removal result: {0}", nullRemoved);

        logger.log(Level.INFO, "Final module count: {0}", moduleRepo.size());
    }
}