package com.ultraview;

import java.util.*;

public class StudentManagement {

    private static final List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = InputHelper.getInt("Enter choice: ", 1, 5);

            switch (choice) {
                case 1:
                    createStudents();
                    break;
                case 2:
                    findAndSort();
                    break;
                case 3:
                    updateOrDelete();
                    break;
                case 4:
                    report();
                    break;
                case 5:
                    System.out.println("Exiting program.");
                    return;
            }
        }
    }

    private static void showMenu() {
        System.out.println("\nWELCOME TO STUDENT MANAGEMENT");
        System.out.println("1. Create");
        System.out.println("2. Find and Sort");
        System.out.println("3. Update/Delete");
        System.out.println("4. Report");
        System.out.println("5. Exit");
    }

    //create
    private static void createStudents() {
        while (true) {
            String id = InputHelper.getNonEmpty("Enter ID: ");
            String name = InputHelper.getNonEmpty("Enter Student Name: ");
            String semester = InputHelper.getNonEmpty("Enter Semester: ");
            String course = InputHelper.getCourse("Enter Course (Java, .Net, C/C++): ");

            students.add(new Student(id, name, semester, course));
            System.out.println("Student added.");

            if (students.size() >= 3) {
                if (!InputHelper.getYesNo("Do you want to continue (Y/N)? ")) {
                    break;
                }
            }
        }
    }

    //findAndSort
    private static void findAndSort() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        String keyword = InputHelper.getNonEmpty("Enter name to search: ").toLowerCase();
        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getStudentName().toLowerCase().contains(keyword)) {
                result.add(s);
            }
        }

        Collections.sort(result, Comparator.comparing(Student::getStudentName, String.CASE_INSENSITIVE_ORDER));

        System.out.printf("%-20s %-10s %-10s%n", "Student Name", "Semester", "Course");
        for (Student s : result) {
            System.out.printf("%-20s %-10s %-10s%n",
                    s.getStudentName(), s.getSemester(), s.getCourseName());
        }
    }

    //updateOrDelete
    private static void updateOrDelete() {
        String id = InputHelper.getNonEmpty("Enter student ID: ");

        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                System.out.print("Update (U) or Delete (D)? ");
                String choice = new Scanner(System.in).nextLine().toUpperCase();

                if (choice.equals("U")) {
                    s.setStudentName(InputHelper.getNonEmpty("New name: "));
                    s.setSemester(InputHelper.getNonEmpty("New semester: "));
                    s.setCourseName(InputHelper.getCourse("New course: "));
                } else if (choice.equals("D")) {
                    students.remove(s);
                }
                return;
            }
        }
        System.out.println("Student not found.");
    }

    //report
    private static void report() {
        Map<String, Integer> map = new LinkedHashMap<>();

        for (Student s : students) {
            String key = s.getStudentName() + "|" + s.getCourseName();
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        System.out.printf("%-20s %-10s %-5s%n", "Student Name", "Course", "Total");
        for (String key : map.keySet()) {
            String[] p = key.split("\\|");
            System.out.printf("%-20s %-10s %-5d%n", p[0], p[1], map.get(key));
        }
    }
}
