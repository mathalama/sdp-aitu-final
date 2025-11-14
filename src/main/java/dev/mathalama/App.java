package dev.mathalama;

import dev.mathalama.factory.*;
import dev.mathalama.facade.*;
import dev.mathalama.model.*;
import dev.mathalama.strategy.*;

public class App {

    public static void main(String[] args) {
        Instructor MukhidenovDiyar = new Instructor("1", "Mukhidenov Diyar");
        Student aikyn = new Student("2", "Aikyn Sagyntai", "aikyn@gmail.com");
        Student berdibek = new Student("3", "Amir Berdibek", "berdibek@gmail.com");

        // Create Course
        Course OOP = new Course.Builder()
                .id("1")
                .title("Object-Oriented Programming")
                .description("This course teaches you how to design and implement object-oriented software.")
                .instructor(MukhidenovDiyar)
                .maxStudents(20)
                .build();

        LessonFactory video = new VideoLessonFactory();

        // Create Lessons
        Lesson inheritance = video.createLesson(
                "1",
                "Inheritance Java",
                "https://youtu.be/Zs342ePFvRI?si=iQ8Bkr__2u3lZrAJ");

        Lesson polymorphism = video.createLesson(
                "2",
                "Polymorphism",
                "https://youtu.be/2hkngtWLGvE?si=1ME6l_HfmwCh5Rnv");

        Lesson abstraction = video.createLesson(
                "2",
                "Abstraction",
                "https://youtu.be/Lvnb83qt57g?si=0_5x0Jyy_9ShCS3R");

        Lesson encapsulation = video.createLesson(
                "2",
                "Encapsulation",
                "https://youtu.be/eboNNUADeIc?si=EqiyoDXHGL4N9z2f");



        ElearningFacade facade = ElearningFacade.createDefault();
        facade.registerCourse(OOP);

        facade.enrollStudent(OOP.getId(), aikyn);
        facade.enrollStudent(OOP.getId(), berdibek);

        facade.subscribeToCourse(OOP.getId(), aikyn);
        facade.subscribeToCourse(OOP.getId(), berdibek);

        facade.addLessonToCourse(OOP.getId(), inheritance);
        facade.addLessonToCourse(OOP.getId(), polymorphism);
        facade.addLessonToCourse(OOP.getId(), abstraction);
        facade.addLessonToCourse(OOP.getId(), encapsulation);

        GradingStrategy percentage = new PercentageGradingStrategy();
        GradingStrategy points = new PointsGradingStrategy(100);

        double gradeAikyn = facade.gradeStudent(OOP.getId(), aikyn.getName(), 40, 40, percentage);
        double gradeBerdibek = facade.gradeStudent(OOP.getId(), berdibek.getName(), 100, 100, points);

        System.out.println("Final grade for " + aikyn.getName() + ": " + gradeAikyn);
        System.out.println("Final grade for " + berdibek.getName() + ": " + gradeBerdibek);

        facade.sendCourseAnnouncement(OOP.getId(),
                "New quiz available tomorrow at 14:00");




    }
}
