package dev.mathalama.facade;

import dev.mathalama.adapter.EmailNotificationAdapter;
import dev.mathalama.adapter.LegacyEmailService;
import dev.mathalama.adapter.NotificationSender;
import dev.mathalama.model.Course;
import dev.mathalama.model.Student;
import dev.mathalama.model.Lesson;
import dev.mathalama.strategy.GradingStrategy;

import java.util.HashMap;
import java.util.Map;

public class ElearningFacade {

    private final Map<String, Course> courses = new HashMap<>();
    private final NotificationSender notificationSender;

    private ElearningFacade(NotificationSender notificationSender) {
        this.notificationSender = notificationSender;
    }

    public static ElearningFacade createDefault() {
        LegacyEmailService legacy = new LegacyEmailService();
        NotificationSender adapter = new EmailNotificationAdapter(legacy);
        return new ElearningFacade(adapter);
    }

    public void registerCourse(Course course) {
        courses.put(course.getId(), course);
    }

    public void enrollStudent(String courseId, Student student) {
        Course course = getCourseOrThrow(courseId);
        course.enroll(student);
    }

    public void subscribeToCourse(String courseId, Student student) {
        Course course = getCourseOrThrow(courseId);
        course.addObserver(student);
    }

    public void addLessonToCourse(String courseId, Lesson lesson) {
        Course course = getCourseOrThrow(courseId);
        course.addLesson(lesson);
    }

    // Strategy
    public double gradeStudent(String courseId,
                               String studentName,
                               double achieved,
                               double total,
                               GradingStrategy strategy) {
        Course course = getCourseOrThrow(courseId);
        double result = strategy.calculate(achieved, total);
        System.out.println("Grade for student " + studentName
                + " in course '" + course.getTitle() + "': " + result);
        return result;
    }

    public void sendCourseAnnouncement(String courseId, String message) {
        Course course = getCourseOrThrow(courseId);
        course.announce(message); // для Observer

        for (Student s : course.getEnrolledStudents()) {
            notificationSender.send(s.getEmail(), message);
        }
    }

    private Course getCourseOrThrow(String courseId) {
        Course course = courses.get(courseId);
        if (course == null) {
            throw new IllegalArgumentException("Course not found: " + courseId);
        }
        return course;
    }
}
