import java.util.ArrayList;

class Course {
    public String name;
    public String instructor;
    public int credits;

    Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public String getName() {
        return name;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getCredits() {
        return credits;
    }

    public String toString() {
        return name + " (" + credits + " credits) - " + instructor;
    }
}

abstract class PlanItem {
    protected String title;
    protected int duration;
    protected int daysLeft;
    protected boolean completed;

    PlanItem(String title, int duration, int daysLeft) {
        this.title = title;
        this.duration = duration;
        this.daysLeft = daysLeft;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public int getDaysLeft() {
        return daysLeft;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
        System.out.println("Task \"" + title + "\" marked as completed!");
    }

    public abstract boolean isUrgent();
    public abstract String getDetails();
}

class Assignment extends PlanItem {
    private Course course;

    public Assignment(String title, Course course, int hours, int daysLeft) {
        super(title, hours, daysLeft);
        this.course = course;
    }

    public Course getCourse() {
        return course;
    }

    public boolean isUrgent() {
        return !completed && daysLeft <= 2;
    }

    public String getDetails() {
        return "Assignment: " + title +
                ", Course: " + course.getName() +
                ", Instructor: " + course.getInstructor() +
                ", Credits: " + course.getCredits() +
                ", Days Left: " + daysLeft +
                ", Completed: " + completed;
    }
}

class ExamPreparation extends PlanItem {
    private Course course;
    private String examType;

    public ExamPreparation(String title, Course course, String examType, int hours, int daysLeft) {
        super(title, hours, daysLeft);
        this.course = course;
        this.examType = examType;
    }

    public boolean isUrgent() {
        if (examType.equals("Final") && daysLeft <= 5) {
            return true;
        }
        return !completed && daysLeft <= 3;
    }

    public String getDetails() {
        return "Exam Preparation: " + examType + " for " + course.getName() +
                ", Hours needed: " + duration +
                ", Days left: " + daysLeft +
                ", Completed: " + completed +
                (isUrgent() ? " [URGENT!]" : "");
    }
}

class ClubEvent extends PlanItem {
    private String clubName;
    private String location;

    public ClubEvent(String title, String clubName, String location, int hours, int daysLeft) {
        super(title, hours, daysLeft);
        this.clubName = clubName;
        this.location = location;
    }

    public boolean isUrgent() {
        return !completed && daysLeft <= 1;
    }

    public String getDetails() {
        return "Club Event: " + title +
                ", Club: " + clubName +
                ", Location: " + location +
                ", Duration: " + duration + " hours" +
                ", Days left: " + daysLeft +
                ", Completed: " + completed;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("========== CAMPUS LIFE PLANNER 2.0 ==========");
        System.out.println();

        Course programming = new Course("Programming Language", "Azhar Kazakbaeva", 6);
        Course calculus = new Course("Calculus", "Hussein Chebsi", 6);


        Course discreteMath = new Course("Discrete Math", "Lilia Kadimovna", 6);
        Course publicSpeaking = new Course("Public Speaking", "Ainuru Zholchieva", 1);

        System.out.println("--- COURSES ---");
        System.out.println(programming);
        System.out.println(calculus);
        System.out.println(discreteMath);
        System.out.println(publicSpeaking);
        System.out.println();

        Assignment pl = new Assignment("LabWork №1: CampusLife planner 2.0", programming, 6, 4);
        Assignment math = new Assignment("H/W: Integrals", calculus, 1, 1);
        Assignment dis = new Assignment("Shortest Path in graphs", discreteMath, 1, 2);
        Assignment pss = new Assignment("Art of ps book", publicSpeaking, 1, 1);
        System.out.println();

        ExamPreparation midterm = new ExamPreparation("Midterm Preparation", calculus, "Midterm", 8, 7);
        ExamPreparation finalExam = new ExamPreparation("Final Exam Review", programming, "Final", 12, 5);

        ClubEvent hackathon = new ClubEvent("Coding Hackathon", "Programming Club", "CS Lab 101", 4, 2);
        ClubEvent debate = new ClubEvent("Debate Competition", "Debate Club", "Auditorium", 3, 1);

        ArrayList<PlanItem> planner = new ArrayList<>();
        planner.add(pl);
        planner.add(math);
        planner.add(dis);
        planner.add(pss);
        planner.add(midterm);
        planner.add(finalExam);
        planner.add(hackathon);
        planner.add(debate);
        System.out.println();

        System.out.println("--- ALL PLAN ITEMS ---");
        for (PlanItem item : planner) {
            System.out.println(item.getDetails());
        }
        System.out.println();

        System.out.println();
        System.out.println("--- MARKING COMPLETED ---");
        math.markCompleted();
        hackathon.markCompleted();
        System.out.println();

        System.out.println();
        System.out.println("--- UPDATED ITEMS ---");
        for (PlanItem item : planner) {
            System.out.println(item.getDetails());
        }
        System.out.println();

        System.out.println();
        System.out.println("--- URGENT ITEMS ---");
        for (PlanItem item : planner) {
            if (item.isUrgent()) {
                System.out.println("!! " + item.getDetails());
            }
        }
        System.out.println();

        System.out.println();
        System.out.println("--- SUMMARY STATISTICS ---");
        int totalHours = 0;
        int urgentCount = 0;
        PlanItem mostUrgent = null;
        int minDaysLeft = Integer.MAX_VALUE;

        for (PlanItem item : planner) {
            if (!item.isCompleted()) {
                totalHours += item.getDuration();
                if (item.isUrgent()) {
                    urgentCount++;
                }
                if (item.getDaysLeft() < minDaysLeft) {
                    minDaysLeft = item.getDaysLeft();
                    mostUrgent = item;
                }
            }
        }

        System.out.println("Total remaining study time: " + totalHours + " hours");
        System.out.println("Urgent items count: " + urgentCount);

        if (mostUrgent != null) {
            System.out.println("Most urgent item: " + mostUrgent.getTitle() +
                    " (" + mostUrgent.getDaysLeft() + " days left)");
        }
        System.out.println();
        System.out.println("========== END ==========");
    }
}
